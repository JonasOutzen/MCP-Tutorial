package app;

import org.junit.jupiter.api.Test;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

class McpServerAppTest {

    @Test
    void addNumbers_returnsSum() {
        assertEquals("Result: 5", McpServerApp.addNumbers(2, 3));
    }

    @Test
    void addNumbers_handlesNegatives() {
        assertEquals("Result: -1", McpServerApp.addNumbers(2, -3));
    }

    @Test
    void addNumbers_handlesZero() {
        assertEquals("Result: 0", McpServerApp.addNumbers(0, 0));
    }

    @Test
    void getProfile_containsName() {
        String profile = McpServerApp.getProfile();
        assertTrue(profile.contains("Jonas Outzen"));
    }

    @Test
    void getProfile_containsStudy() {
        String profile = McpServerApp.getProfile();
        assertTrue(profile.contains("Datamatiker"));
    }

    @Test
    void getCurrentTime_returnsValidIso8601() {
        String time = McpServerApp.getCurrentTime();
        assertNotNull(time);
        assertDoesNotThrow(() -> ZonedDateTime.parse(time, DateTimeFormatter.ISO_ZONED_DATE_TIME));
    }
}
