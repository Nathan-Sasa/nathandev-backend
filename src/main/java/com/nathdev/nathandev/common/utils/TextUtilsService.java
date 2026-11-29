package com.nathdev.nathandev.common.utils;

import org.springframework.stereotype.Service;

import java.text.Normalizer;

@Service
public class TextUtilsService {

    public String generateSlug(String value) {
        String normalized = Normalizer.normalize(value, Normalizer.Form.NFD);

        return normalized
                .replaceAll("\\p{M}", "")
                .toLowerCase()
                .trim()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
    }
}
