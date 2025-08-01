package com.notepad.util;

import java.io.*;

public class FileHandler {
        private EncryptionStrategy encryptionStrategy;

        public FileHandler(EncryptionStrategy encryptionStrategy){
            this.encryptionStrategy = encryptionStrategy;
        }
    
    public void saveFile(File file, String content, boolean shouldEncrypt){
        try{
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            String text = shouldEncrypt ? encryptionStrategy.encrypt(content) : content;
            fileOutputStream.write(text.getBytes());
            fileOutputStream.close();
        }catch(FileNotFoundException e){
            e.printStackTrace();
        }catch(IOException e){
            e.printStackTrace();
        }
    }

    public String openFile(File file, boolean isEncrypted){
        StringBuffer text = new StringBuffer();
        try{
            FileInputStream fileInputStream = new FileInputStream(file);
            int character;
            while((character = fileInputStream.read()) != -1){
                text.append((char) character);
            }
            fileInputStream.close();
            return isEncrypted ? encryptionStrategy.decrpyt(text.toString()) : text.toString();
        }catch(FileNotFoundException e){
            e.printStackTrace();
        }catch(IOException e){
            e.printStackTrace();
        }
        return text.toString();
    }
}
