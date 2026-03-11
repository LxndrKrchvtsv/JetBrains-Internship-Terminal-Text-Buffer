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
		int currentIndex = 0;
		for (TerminalLine line : screenLines) {
			if (currentIndex == y) {
				return line;
			}
			currentIndex++;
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
}
