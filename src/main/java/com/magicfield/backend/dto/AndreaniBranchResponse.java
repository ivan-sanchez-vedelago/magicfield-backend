package com.magicfield.backend.dto;

public record AndreaniBranchResponse(
        long id,
        String code,
        String name,
        String street,
        String streetNumber,
        String city,
        String province,
        String postalCode,
        String openingHours
) {
}
