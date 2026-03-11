package org.aleksandr_krichevtsov.terminal_text_buffer;

import java.util.ArrayDeque;
import java.util.Deque;

public class TerminalBuffer {
	private final int width;
	private final int height;
	private final int maxScrollBack;

	private final TerminalState state;
	private final Deque<TerminalLine> screenLines;
	private final Deque<TerminalLine> scrollbackLines;


	public TerminalBuffer(int width, int height, int maxScrollBack) {
		this.width = width;
		this.height = height;
		this.maxScrollBack = maxScrollBack;

		this.state = new TerminalState(width, height);

		this.screenLines = new ArrayDeque<>(height);
		this.scrollbackLines = new ArrayDeque<>(maxScrollBack);

		for (int i = 0; i < height; i++) {
			screenLines.addLast(new TerminalLine(width));
		}
	}

	private TerminalLine getScreenLine(int y) {
		if (y >=0 && y < height) {
			int currentIndex = 0;
			for (TerminalLine line : screenLines) {
				if (currentIndex == y) {
					return line;
				}
				currentIndex++;
			}
		} else if (y < 0 && y >= -scrollbackLines.size()) {
			int targetIndex = scrollbackLines.size() + y;
			int currentIndex = 0;
			for (TerminalLine line : scrollbackLines) {
				if (currentIndex == targetIndex) {
					return line;
				}
				currentIndex++;
			}
		}

		throw new IndexOutOfBoundsException("Y is out of screen bounds: " + y);
	}

	public String getEntireScreenContentAsString() {
		StringBuilder sb = new StringBuilder();
		for (TerminalLine line : screenLines) {
			sb.append(line.getText()).append('\n');
		}

		return sb.toString();
	}

	public void setCurrentAttributes(TerminalColor fg,  TerminalColor bg, boolean bold, boolean italic, boolean underline) {
		int packedStyle = CellStyle.pack(fg, bg, bold, italic, underline);

		state.setCurrentStyle(packedStyle);
	}

	public void moveCursorRight(int n) {
		state.moveRight(n);
	}

	public void moveCursorLeft(int n) {
		state.moveLeft(n);
	}

	public void moveCursorUp(int n) {
		state.moveUp(n);
	}

	public void moveCursorDown(int n) {
		state.moveDown(n);
	}

	public void setCursor(int x, int y) {
		state.setCursor(x, y);
	}

	public void scrollUp() {
		TerminalLine topScrolledLine = screenLines.removeFirst();

		if (maxScrollBack > 0) {
			if (scrollbackLines.size() == maxScrollBack) {
				scrollbackLines.removeFirst();
			}

			scrollbackLines.addLast(topScrolledLine);
		}

		TerminalLine newLine = new TerminalLine(width);
		newLine.clear(state.getCurrentStyle());
		screenLines.addLast(newLine);
	}

	private void writeChar(char c) {
		int currentX = state.getX();
		int currentY = state.getY();

		TerminalLine currentLine = getScreenLine(currentY);
		currentLine.set(currentX, c, state.getCurrentStyle());

		currentX++;

		if (currentX >= width) {
			currentX = 0;
			currentY++;

			if (currentY >= height) {
				scrollUp();
				currentY = height - 1;
			}
		}

		state.setCursor(currentX, currentY);
	}

	public void write(String text) {
		for  (char c : text.toCharArray()) {
			writeChar(c);
		}
	}

	public void fillCurrentLine(char c) {
		TerminalLine currentLine = getScreenLine(state.getY());

		currentLine.fill(c, state.getCurrentStyle());
	}

	public void insertEmptyLineAtBottom() {
		scrollUp();
	}

	public void clearScreen() {
		for (TerminalLine line : screenLines) {
			line.clear();
		}
	}

	public void clearScreenAndScrollback() {
		clearScreen();
		scrollbackLines.clear();
	}

	public char getCharacterAt(int x, int y) {
		return getScreenLine(y).charAt(x);
	}

	public int getAttributesAt(int x, int y) {
		return getScreenLine(y).styleAt(x);
	}

	public String getLineAsString(int y) {
		return getScreenLine(y).getText();
	}

	public String getEntireScreenAndScrollbackContentAsString() {
		StringBuilder sb = new StringBuilder();

		for (TerminalLine line : scrollbackLines) {
			sb.append(line.getText()).append("\n");
		}

		for (TerminalLine line : screenLines) {
			sb.append(line.getText()).append("\n");
		}

		return sb.toString();
	}

	public void insert(String text) {
		for (char c : text.toCharArray()) {
			insertChar(c);
		}
	}

	private void insertChar(char c) {
		int currentX = state.getX();
		int currentY = state.getY();
		int style = state.getCurrentStyle();

		TerminalLine currentLine = getScreenLine(currentY);
		long droppedData = currentLine.insert(currentX, c, style);

		int cascadeY = currentY + 1;

		while ((char) (droppedData & 0xFFFFL) != ' ') {

			if (cascadeY >= height) {
				scrollUp();
				cascadeY = height - 1;
			}

			TerminalLine nextLine = getScreenLine(cascadeY);

			char droppedChar = (char) (droppedData & 0xFFFFL);
			int droppedStyle = (int) (droppedData >> 32);

			droppedData = nextLine.insert(0, droppedChar, droppedStyle);

			cascadeY++;
		}

		currentX++;

		if (currentX >= width) {
			currentX = 0;
			currentY++;
			if (currentY >= height) {
				scrollUp();
				currentY = height - 1;
			}
		}
		state.setCursor(currentX, currentY);
	}
}
