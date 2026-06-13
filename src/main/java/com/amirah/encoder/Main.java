package com.amirah.encoder;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        try {

            System.out.println("Reference Table:");
            System.out.println("ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789()*+,-./");
            System.out.print("\nEnter offset character: ");
            String offsetInput = scanner.nextLine().trim().toUpperCase();
            if (offsetInput.length() != 1) {
                throw new IllegalArgumentException("Please enter exactly one offset character.");
            }

            char offsetCharacter = offsetInput.charAt(0);
            System.out.print("Enter text to encode: ");
            String plainText = scanner.nextLine().toUpperCase();
            Encoder encoder = new ShiftEncoder(offsetCharacter);
            String encoded = encoder.encode(plainText);
            String decoded = encoder.decode(encoded);

            System.out.println("\nResults");
            System.out.println("Original : " + plainText);
            System.out.println("Encoded  : " + encoded);
            System.out.println("Decoded  : " + decoded);

        } catch (IllegalArgumentException e) {

            System.out.println("\nError: " + e.getMessage());

        } finally {

            scanner.close();
        }
    }
}