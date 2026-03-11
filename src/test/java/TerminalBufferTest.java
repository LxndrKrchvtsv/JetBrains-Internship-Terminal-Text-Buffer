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
}
