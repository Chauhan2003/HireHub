package com.hirehub.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public final class DateTimeUtil {

    private static final DateTimeFormatter DD_MM_YYYY = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static String formatDateToDDMMYYYY(LocalDate date) {
        if (date == null) {
            return null;
        }
        return date.format(DD_MM_YYYY);
    }

    public static String formatDateToDDMMYYYY(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }

        return dateTime.format(DD_MM_YYYY);
    }

    public static LocalDate parseDateFromDDMMYYYY(String date) {
        if (date == null || date.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(date.trim(), DD_MM_YYYY);
        } catch (DateTimeParseException ex) {
            return null;
        }
    }
}
