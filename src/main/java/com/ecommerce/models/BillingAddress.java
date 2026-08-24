package com.ecommerce.models;

public record BillingAddress(
        String country,
        String postalCode,
        String houseNumber,
        String street,
        String city,
        String state
) {
}

