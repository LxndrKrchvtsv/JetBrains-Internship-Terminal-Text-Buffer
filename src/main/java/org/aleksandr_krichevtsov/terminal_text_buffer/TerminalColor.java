package org.aleksandr_krichevtsov.terminal_text_buffer;

public enum TerminalColor {
	DEFAULT(0),
	BLACK(1),
	RED(2),
	GREEN(3),
	YELLOW(4),
	BLUE(5),
	MAGENTA(6),
	CYAN(7),
	WHITE(8),
	BRIGHT_BLACK(9),
	BRIGHT_RED(10),
	BRIGHT_GREEN(11),
	BRIGHT_YELLOW(12),
	BRIGHT_BLUE(13),
	BRIGHT_MAGENTA(14),
	BRIGHT_CYAN(15),
	BRIGHT_WHITE(16);

	private final int code;

	private static final TerminalColor[] VALUES = values();

	TerminalColor(int code) {
		this.code = code;
	}

	public int getCode() {
		return code;
	}

	public static TerminalColor fromCode(int code) {
		if (code >= 0 && code < VALUES.length) {
			return VALUES[code];
		}

		return DEFAULT;
	}
}
