/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uniaomadeirasrefatorado.security;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class SenhaUtil {

    private static final int ITERACOES = 120000;
    private static final int TAMANHO_CHAVE = 256;

    private static final SecureRandom RANDOM = new SecureRandom();

    private SenhaUtil() {
    }

    public static String gerarHash(String senha) {

        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);

        byte[] hash = calcularHash(senha, salt);

        return ITERACOES + ":"
                + Base64.getEncoder().encodeToString(salt) + ":"
                + Base64.getEncoder().encodeToString(hash);
    }

    public static boolean verificarSenha(String senha, String senhaArmazenada) {

        try {
            String[] partes = senhaArmazenada.split(":");

            int iteracoes = Integer.parseInt(partes[0]);

            byte[] salt = Base64.getDecoder().decode(partes[1]);
            byte[] hashArmazenado = Base64.getDecoder().decode(partes[2]);

            byte[] hashInformado = calcularHash(senha, salt, iteracoes);

            return MessageDigest.isEqual(hashArmazenado, hashInformado);

        } catch (RuntimeException e) {
            return false;
        }
    }

    private static byte[] calcularHash(String senha, byte[] salt) {
        return calcularHash(senha, salt, ITERACOES);
    }

    private static byte[] calcularHash(String senha, byte[] salt, int iteracoes) {

        PBEKeySpec spec = new PBEKeySpec(
                senha.toCharArray(),
                salt,
                iteracoes,
                TAMANHO_CHAVE
        );

        try {
            SecretKeyFactory factory = SecretKeyFactory.getInstance(
                    "PBKDF2WithHmacSHA256"
            );

            return factory.generateSecret(spec).getEncoded();

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Não foi possível proteger a senha.", e
            );

        } finally {
            spec.clearPassword();
        }
    }
}
