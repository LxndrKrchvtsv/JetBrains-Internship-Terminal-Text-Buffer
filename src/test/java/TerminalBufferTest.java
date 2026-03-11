import org.aleksandr_krichevtsov.terminal_text_buffer.TerminalBuffer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TerminalBufferTest {

	@Test
	void shouldInitializeEmptyBuffer() {
		int width = 5;
		int height = 3;

		TerminalBuffer buffer = new TerminalBuffer(width, height, 100);

		String expectedScreen =
				"     \n" +
				"     \n" +
				"     \n";

		assertEquals(expectedScreen, buffer.getEntireScreenContentAsString());
	}

	@Test
	void shouldWriteAndWrapTextToNextLine() {
		TerminalBuffer buffer = new TerminalBuffer(3, 2, 10);

		buffer.write("ABCD");

		String expectedScreen =
				"ABC\n" +
				"D  \n";

		assertEquals(expectedScreen, buffer.getEntireScreenContentAsString());
	}

	@Test
	void shouldScrollUpWhenWritingBeyondHeight() {
		TerminalBuffer buffer = new TerminalBuffer(3, 2, 10);

		buffer.write("111");
		buffer.write("222");
		buffer.write("3");

		String expectedScreen =
				"222\n" +
				"3  \n";

		assertEquals(expectedScreen, buffer.getEntireScreenContentAsString());
	}
}
