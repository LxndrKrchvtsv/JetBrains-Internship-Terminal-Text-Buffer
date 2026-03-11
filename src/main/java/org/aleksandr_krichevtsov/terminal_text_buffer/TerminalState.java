package org.aleksandr_krichevtsov.terminal_text_buffer;

public class TerminalState {
	private final int width;
	private final int height;

	private int x = 0;
	private int y = 0;

	private int currentStyle = CellStyle.pack(
			TerminalColor.DEFAULT,
			TerminalColor.DEFAULT,
			false,
			false,
			false
	);

	public TerminalState(int width, int height) {
		this.width = Math.max(1, width);
		this.height = Math.max(1, height);
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public int getCurrentStyle() {
		return currentStyle;
	}

	public void setCurrentStyle(int style) {
		this.currentStyle = style;
	}

	public void moveLeft(int n) {
		x = Math.max(0, x - n);
	}

	public void moveRight(int n) {
		x = Math.min(width - 1, x + n);
	}

	public void moveUp(int n) {
		y = Math.max(0, y - n);
	}

	public void moveDown(int n) {
		y = Math.min(height - 1, y + n);
	}

	public void setCursor(int targetX, int targetY) {
		this.x = Math.max(0, Math.min(width - 1, targetX));
		this.y = Math.max(0, Math.min(height - 1, targetY));
	}
}
