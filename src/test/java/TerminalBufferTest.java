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

	@Test
	void shouldFillCurrentLine() {
		TerminalBuffer buffer = new TerminalBuffer(4, 2, 10);
		buffer.write("12");

		buffer.fillCurrentLine('*');

		String expectedScreen =
				"****\n" +
				"    \n";
		assertEquals(expectedScreen, buffer.getEntireScreenContentAsString());
	}

	@Test
	void shouldClearScreen() {
		TerminalBuffer buffer = new TerminalBuffer(3, 2, 10);
		buffer.write("ABCDEF");

		buffer.clearScreen();

		String expectedScreen =
				"   \n" +
				"   \n";
		assertEquals(expectedScreen, buffer.getEntireScreenContentAsString());
	}

	@Test
	void shouldInsertEmptyLineAtBottom() {
		TerminalBuffer buffer = new TerminalBuffer(3, 2, 10);
		buffer.write("111");

		buffer.fillCurrentLine('2');

		buffer.insertEmptyLineAtBottom();

		String expectedScreen =
				"222\n" +
						"   \n";
		assertEquals(expectedScreen, buffer.getEntireScreenContentAsString());
	}

	@Test
	void shouldClearScreenAndScrollback() {
		TerminalBuffer buffer = new TerminalBuffer(3, 2, 10);
		buffer.write("111");
		buffer.write("222");
		buffer.write("333");

		buffer.clearScreenAndScrollback();

		String expectedScreen =
				"   \n" +
				"   \n";

		assertEquals(expectedScreen, buffer.getEntireScreenContentAsString());
		assertEquals(expectedScreen, buffer.getEntireScreenAndScrollbackContentAsString());
	}


	@Test
	void shouldAccessContentFromScreenAndScrollback() {
		TerminalBuffer buffer = new TerminalBuffer(3, 2, 10);

		buffer.write("AAA");
		buffer.write("BBB");
		buffer.write("C");

		assertEquals("AAA", buffer.getLineAsString(-1), "Scrollback line mismatch");
		assertEquals("BBB", buffer.getLineAsString(0), "Screen line 0 mismatch");
		assertEquals("C  ", buffer.getLineAsString(1), "Screen line 1 mismatch");

		assertEquals('A', buffer.getCharacterAt(0, -1));
		assertEquals('B', buffer.getCharacterAt(2, 0));
		assertEquals('C', buffer.getCharacterAt(0, 1));

		String expectedTotal =
				"AAA\n" +
						"BBB\n" +
						"C  \n";
		assertEquals(expectedTotal, buffer.getEntireScreenAndScrollbackContentAsString());
	}

	@Test
	void shouldInsertTextAndShiftExistingCharacters() {
		TerminalBuffer buffer = new TerminalBuffer(5, 2, 10);
		buffer.write("12345");
		buffer.write("67");

		buffer.setCursor(2, 0);
		buffer.insert("AB");

		String expectedScreen =
				"12AB3\n" +
						"4567 \n";

		assertEquals(expectedScreen, buffer.getEntireScreenContentAsString());
	}

	@Test
	void shouldInsertTextAndCauseScroll() {
		TerminalBuffer buffer = new TerminalBuffer(3, 2, 10);
		buffer.write("111");
		buffer.fillCurrentLine('2');

		buffer.setCursor(0, 0);
		buffer.insert("X");

		String expectedScreen =
				"122\n" +
						"2  \n";
		assertEquals(expectedScreen, buffer.getEntireScreenContentAsString());

		String expectedTotal =
				"X11\n" +
						"122\n" +
						"2  \n";
		assertEquals(expectedTotal, buffer.getEntireScreenAndScrollbackContentAsString());
	}
}
