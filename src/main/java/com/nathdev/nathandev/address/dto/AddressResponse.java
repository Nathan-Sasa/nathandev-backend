package com.nathdev.nathandev.address.dto;

public record AddressResponse(
        String number,
        String street,
        String commune,
        String town,
        String country
) {
}
