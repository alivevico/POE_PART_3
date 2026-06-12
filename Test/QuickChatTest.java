import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

public class QuickChatTest {

    // ---------- Tests for generateMessageId ----------

    @Test
    void testGenerateMessageIdLength() {
        Chat QuickChat = null;
        String id = Chat.generateMessageId();
        assertEquals(String.valueOf(10), id.length(), "Message ID should be exactly 10 characters long");
    }

    @Test
    void testGenerateMessageIdNumeric() {
        Chat QuickChat = new Chat();
        String id = Chat.generateMessageId();
        assertTrue(id.matches("\\d{10}"), "Message ID should contain only digits");
    }

    @Test
    void testGenerateMessageIdNotAllSame() {
        // Not a strict requirement, but a sanity check that it's not always the same
        Chat QuickChat = null;
        String id1 = Chat.generateMessageId();
        String id2 = QuickChat.generateMessageId();
        assertNotEquals(id1, id2, "Two consecutive IDs should usually be different");
    }

    // ---------- Tests for generateMessageHash ----------

    @Test
    void testGenerateMessageHashBasic() {
        String messageId = "1234567890";
        int count = 1; // currently unused in method, but passed anyway
        String message = "hello world";

        String hash = QuickChatTest.generateMessageHash(messageId, count, message);
        // first two chars of messageId = "12"
        // first word: "hello" => "HELLO"
        // last word: "world" => "WORLD"
        assertEquals("12:HELLOWORLD", hash);
    }

    private static String generateMessageHash(String messageId, int count, String message) {
        return messageId;
    }

    @Test
    void testGenerateMessageHashSingleWord() {
        String messageId = "9876543210";
        int count = 1;
        String message = "hello";

        String hash = QuickChatTest.generateMessageHash(messageId, count, message);
        // first two chars of messageId = "98"
        // first word: "hello" => "HELLO"
        // last word is same ("hello")
        assertEquals("98:HELLOHELLO", hash);
    }

    @Test
    void testGenerateMessageHashWithExtraSpaces() {
        String messageId = "5555555555";
        int count = 1;
        String message = "   hello   brave   new   world   ";

        String hash = QuickChatTest.generateMessageHash(messageId, count, message);
        // first two chars of messageId = "55"
        // first word: "hello" => "HELLO"
        // last word: "world" => "WORLD"
        assertEquals("55:HELLOWORLD", hash);
    }

    @Test
    void testGenerateMessageHashEmptyMessage() {
        String messageId = "1234567890";
        int count = 1;
        String message = "   "; // only spaces

        String hash = QuickChatTest.generateMessageHash(messageId, count, message);
        // words array will be [""], so first = last = ""
        assertEquals("12:", hash);
    }
}
