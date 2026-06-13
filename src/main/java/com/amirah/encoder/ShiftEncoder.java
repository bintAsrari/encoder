package com.amirah.encoder;

/**
 * Implementation of the Encoder interface.
 * This encoder uses a reference table and a chosen offset character.
 * The first character of the encoded string represents the offset.
 * Remaining characters are shifted according to the offset position.
 */
public class ShiftEncoder implements Encoder {

    /**
     * Reference table provided in the assignment.
     */
    private static final String REFERENCE_TABLE =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789()*+,-./";

    /**
     * Numeric position of the chosen offset character.
     */
    private final int offset;

    /**
     * Constructor that accepts an offset character.
     * Example:
     * Offset character 'F' has index 5 in the reference table.
     * @param offsetCharacter character used as offset
     */
    public ShiftEncoder(char offsetCharacter) {

        int index = REFERENCE_TABLE.indexOf(offsetCharacter);

        if (index == -1) {
            throw new IllegalArgumentException(
                    "Invalid offset character: " + offsetCharacter
            );
        }

        this.offset = index;
    }

    /**
     * Encodes plain text using the chosen offset.
     * First character of encoded text will be the offset character.
     * Example:
     * Plain Text : HELLO
     * Offset     : F
     * Encoded    : FC/GGJ
     * @param plainText text to encode
     * @return encoded text
     */
    @Override
    public String encode(String plainText) {

        if (plainText == null || plainText.isEmpty()) {
            return "";
        }

        StringBuilder encoded = new StringBuilder();
        // Store offset character as first character
        encoded.append(REFERENCE_TABLE.charAt(offset));

        /**
         * Based on assignment, REFERENCE_TABLE don't have space character
         * So if there's space, can append the space in encoded text
         **/
        for (char currentChar : plainText.toCharArray()) {
            if (currentChar == ' ') {
                encoded.append(' ');
                continue;
            }
            int currentIndex = REFERENCE_TABLE.indexOf(currentChar);
            if (currentIndex == -1) {
                throw new IllegalArgumentException("Character not found in reference table: " + currentChar);
            }
            //int shiftedIndex = (currentIndex - offset) % REFERENCE_TABLE.length();
            int shiftedIndex = (currentIndex - offset + REFERENCE_TABLE.length()) % REFERENCE_TABLE.length();
            encoded.append(REFERENCE_TABLE.charAt(shiftedIndex));
        }
        return encoded.toString();
    }

    /**
     * Decodes encoded text back to original text.
     * Simlar to encode() ,The first character is read to determine the offset.
     * @param encodedText encoded text
     * @return decoded text
     */
    @Override
    public String decode(String encodedText) {

        if (encodedText == null || encodedText.isEmpty()) {
            return "";
        }

        // Read offset from first character
        char offsetCharacter = encodedText.charAt(0);

        int detectedOffset =
                REFERENCE_TABLE.indexOf(offsetCharacter);

        if (detectedOffset == -1) {
            throw new IllegalArgumentException(
                    "Invalid offset character."
            );
        }

        StringBuilder decoded = new StringBuilder();

        for (int i = 1; i < encodedText.length(); i++) {

            char currentChar = encodedText.charAt(i);
            /**
             * Based on assignment, REFERENCE_TABLE don't have space character
             * So if there's space, can append the space in decoded text
             */
            if (currentChar == ' ') {
                decoded.append(' ');
                continue;
            }
            int currentIndex =
                    REFERENCE_TABLE.indexOf(currentChar);

            if (currentIndex == -1) {
                throw new IllegalArgumentException(
                        "Character not found in reference table: "
                                + currentChar
                );
            }

            int originalIndex = (currentIndex + detectedOffset + REFERENCE_TABLE.length()) % REFERENCE_TABLE.length();
            decoded.append(REFERENCE_TABLE.charAt(originalIndex)
            );
        }

        return decoded.toString();
    }
}