package com.company.sgtcbceao.utils;

import java.security.SecureRandom;
import java.util.Base64;

public final class ApiKeyGenerator {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final int NB_OCTETS = 32;

    private ApiKeyGenerator() {
        // Classe utilitaire, non instanciable
    }

    public static String generer() {
        byte[] bytes = new byte[NB_OCTETS];
        SECURE_RANDOM.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}
