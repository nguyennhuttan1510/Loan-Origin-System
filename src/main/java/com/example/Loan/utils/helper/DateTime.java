package com.example.Loan.utils.helper;

import java.time.Instant;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;

public class DateTime {
    private DateTime() {
        /* This utility class should not be instantiated */
    }

    public static int calculateAge(String dateOfBirthISO) {
        LocalDate dateOfBirth = convertToDate(dateOfBirthISO);
        LocalDate now = LocalDate.now();
        return Period.between(dateOfBirth, now).getYears();
    }

    public static int calculateAge(LocalDate dateOfBirth) {
        LocalDate now = LocalDate.now();
        return Period.between(dateOfBirth, now).getYears();
    }

    public static LocalDate convertToDate(String timestamp) {
        return Instant.parse(timestamp)
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
    }
}
