package com.example.auth_service;


import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.util.Base64;

public class RsaKeyGenerator {

    public static void main(String[] args) throws Exception {

        // 1. Create an RSA key pair generator
        KeyPairGenerator generator =
                KeyPairGenerator.getInstance("RSA");

        // 2. Set the key size to 2048 bits
        generator.initialize(2048);

        // 3. Generate the public and private keys
        KeyPair keyPair = generator.generateKeyPair();

        // 4. Get the private and public keys
        byte[] privateKey = keyPair.getPrivate().getEncoded();
        byte[] publicKey = keyPair.getPublic().getEncoded();

        // 5. Convert keys into Base64 PEM format
        String privatePem = convertToPem(
                "PRIVATE KEY", privateKey);

        String publicPem = convertToPem(
                "PUBLIC KEY", publicKey);

        // 6. Create the keys directory
        Path directory = Path.of("auth-service/src/main/resources/keys");
        Files.createDirectories(directory);

        // 7. Write keys into files
        Files.writeString(
                directory.resolve("private.pem"), privatePem);

        Files.writeString(
                directory.resolve("public.pem"), publicPem);

        System.out.println("RSA keys generated successfully!");
    }

    private static String convertToPem(
            String type, byte[] keyBytes) {

        String encoded = Base64.getMimeEncoder(
                64, "\n".getBytes()
        ).encodeToString(keyBytes);

        return "-----BEGIN " + type + "-----\n"
                + encoded
                + "\n-----END " + type + "-----";
    }
}

