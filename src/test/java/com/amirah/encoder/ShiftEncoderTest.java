package com.amirah.encoder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShiftEncoderTest {

    private Encoder createEncoder() {
        // Using a valid offset character from reference table
        return new ShiftEncoder('F');
    }
    //There's 6 test scenarios i can think of :)
    @Test
    void shouldEncodeAndDecodeSuccessfully() {
        Encoder encoder = createEncoder();

        String original = "HELLO WORLD";

        String encoded = encoder.encode(original);
        String decoded = encoder.decode(encoded);

        assertEquals(original, decoded);
        assertNotEquals(original, encoded); // ensure encoding actually changes output
    }

    @Test
    void shouldHandleNumbers() {
        Encoder encoder = createEncoder();

        String original = "JAVA2025";

        String encoded = encoder.encode(original);
        String decoded = encoder.decode(encoded);

        assertEquals(original, decoded);
    }

    @Test
    void shouldHandleSymbols() {
        Encoder encoder = createEncoder();

        String original = "TEST+123";

        String encoded = encoder.encode(original);
        String decoded = encoder.decode(encoded);

        assertEquals(original, decoded);
    }

    @Test
    void shouldHandleMixedCaseAfterUpperCaseConversion() {
        Encoder encoder = createEncoder();

        String original = "java test".toUpperCase();

        String encoded = encoder.encode(original);
        String decoded = encoder.decode(encoded);

        assertEquals(original, decoded);
    }


    @Test
    void shouldThrowExceptionForUnsupportedCharacter() {
        Encoder encoder = createEncoder();

        // Character NOT in reference table (example: '#')
        assertThrows(
                IllegalArgumentException.class,
                () -> encoder.encode("HELLO#WORLD")
        );
    }

    @Test
    void encodedStringShouldContainOffsetCharacterAsFirstChar() {
        Encoder encoder = createEncoder();

        String encoded = encoder.encode("HELLO");

        // First character of encoded string must be the offset character
        assertEquals('F', encoded.charAt(0));
    }

}