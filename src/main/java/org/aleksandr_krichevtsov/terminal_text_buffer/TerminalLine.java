package org.aleksandr_krichevtsov.terminal_text_buffer;

import java.lang.reflect.Array;
import java.util.Arrays;

public class TerminalLine {
	public static final int DEFAULT_STYLE = 0;
	public static final char DEFAULT_CHAR_VALUE = ' ';

	private final char[] chars;
	private final int[] styles;

	public TerminalLine(int width) {
		this.chars = new char[width];
		this.styles = new int[width];

		clear();
	}

	public char[] getChars() {
		return chars;
	}

	public int[] getStyles() {
		return styles;
	}

	public String getText() {
		return new String(chars);
	}

	public void clear() {
		Arrays.fill(styles, DEFAULT_STYLE);
		Arrays.fill(chars, DEFAULT_CHAR_VALUE);
	}

	public void clear(int style) {
		Arrays.fill(styles, style);
		Arrays.fill(chars, DEFAULT_CHAR_VALUE);
	}

	public void set(int index, char character, int style) {
		chars[index] = character;
		styles[index] = style;
	}

	public long insert(int index, char character, int style) {
		char droppedCharacter = chars[chars.length - 1];
		int droppedStyle = styles[styles.length - 1];

		int lengthToCopy = chars.length - 1 - index;

		if (lengthToCopy > 0) {
			System.arraycopy(chars, index, chars, index + 1, lengthToCopy);
			System.arraycopy(styles, index, styles, index + 1, lengthToCopy);
		}

		chars[index] = character;
		styles[index] = style;

		return ((long) droppedStyle << 32) | (droppedCharacter & 0xFFFFL);
	}

	private char charAt(int index) {
		return chars[index];
	}

	private int styleAt(int index) {
		return styles[index];
	}

	public void fill(char character, int style) {
		Arrays.fill(chars, character);
		Arrays.fill(styles, style);
	}
}
