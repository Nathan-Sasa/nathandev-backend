package com.nathdev.nathandev.common.enums;

public enum Language {
    FR,
    EN;

    public static Language fromHeader(String header) {
        if (header == null || header.isBlank()) {
            return FR;
        }

        String normalized = header.trim().toLowerCase();

        if (normalized.startsWith("en")) {
            return EN;
        }

        return FR;
    }
}
