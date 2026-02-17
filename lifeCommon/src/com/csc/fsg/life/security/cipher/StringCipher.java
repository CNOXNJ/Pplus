package com.csc.fsg.life.security.cipher;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.KeyGenerator;

// KEY SPECIFICATIONS
import java.security.spec.KeySpec;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEParameterSpec;

// EXCEPTIONS
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.security.InvalidKeyException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import java.io.UnsupportedEncodingException;
import java.io.IOException;

/**
 * -----------------------------------------------------------------------------
 * The following example implements a class for encrypting and decrypting
 * strings using several Cipher algorithms. The class is created with a key and
 * can be used repeatedly to encrypt and decrypt strings using that key.
 * Some of the more popular algorithms are:
 *      Blowfish
 *      DES
 *      DESede
 *      PBEWithMD5AndDES
 *      PBEWithMD5AndTripleDES
 *      TripleDES
 * 
 * @version 1.0
 * @author  Jeffrey M. Hunter  (jhunter@idevelopment.info)
 * @author  http://www.idevelopment.info
 * -----------------------------------------------------------------------------
 */

public class StringCipher {

    private Cipher encrypter;
    private Cipher decrypter;

    /**
     * Constructor used to create this object.  Responsible for setting
     * and initializing this object's encrypter and decrypter Chipher instances
     * given a Secret Key and algorithm.
     * @param key        Secret Key used to initialize both the encrypter and
     *                   decrypter instances.
     * @param algorithm  Which algorithm to use for creating the encrypter and
     *                   decrypter instances.
     */
    public StringCipher(SecretKey key, String algorithm) {
        try {
            encrypter = Cipher.getInstance(algorithm);
            decrypter = Cipher.getInstance(algorithm);
            encrypter.init(Cipher.ENCRYPT_MODE, key);
            decrypter.init(Cipher.DECRYPT_MODE, key);
        } 
        catch (Exception e) {
            System.out.println("EXCEPTION: " + e.getMessage());
        }
    }

    /**
     * Takes a single String as an argument and returns an Encrypted version
     * of that String.
     * @param inString String to be encrypted
     * @return String Encrypted version of the provided String
     */
    public String encrypt(String inString) {
        String encryptedString = "";
        try {
            // Encode the string into bytes using utf-8
            byte[] utf8 = inString.getBytes("UTF8");
            // Encrypt
            byte[] enc = encrypter.doFinal(utf8);
            // Encode bytes to base64 to get a string
            encryptedString =  new sun.misc.BASE64Encoder().encode(enc);
        } 
        catch (Exception e) {
            System.out.println("EXCEPTION: " + e.getMessage());
        }
        
        return encryptedString;
    }

    /**
     * Takes a encrypted String as an argument, decrypts and returns the 
     * decrypted String.
     * @param inEncryptedString Encrypted String to be decrypted
     * @return String Decrypted version of the provided String
     */
    public String decrypt(String inEncryptedString) {
        String decryptedString = "";
        try {
            // Decode base64 to get bytes
            byte[] dec = new sun.misc.BASE64Decoder().decodeBuffer(inEncryptedString);
            // Decrypt
            byte[] utf8 = decrypter.doFinal(dec);
            // Decode using utf-8
            decryptedString = new String(utf8, "UTF8");
        }
        catch (Exception e) {
            System.out.println("EXCEPTION: " + e.getMessage());
        }

        return decryptedString;
    }
}
