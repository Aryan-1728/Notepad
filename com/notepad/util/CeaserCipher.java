package com.notepad.util;

public class CeaserCipher implements EncryptionStrategy{
    private final int shift;

    public CeaserCipher(int shift){
        this.shift = shift;
    }

    @Override
    public String encrypt(String plainText){
        StringBuffer encryptedText = new StringBuffer();
        for(char c: plainText.toCharArray()){
            char shifted = (char)(c + shift);
            encryptedText.append(shifted);
        }
        return encryptedText.toString();
    }

    @Override
    public String decrpyt(String cipherText){
        StringBuffer decryptedText = new StringBuffer();
        for(char c: cipherText.toCharArray()){
            char shifted = (char)(c-shift);
            decryptedText.append(shifted);
        }
        return decryptedText.toString();
    }
}
