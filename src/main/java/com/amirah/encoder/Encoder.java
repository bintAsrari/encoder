package com.amirah.encoder;

public interface Encoder {

    String encode(String plainText);

    String decode(String encodedText);
}