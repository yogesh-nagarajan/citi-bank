package com.citibank.aem.core.utils;

public class PaymentUtils {

    public static boolean isUS(String referer) {
        return referer != null && referer.contains("/us/");
    }

    public static boolean isFR(String referer) {
        return referer != null && referer.contains("/fr/");
    }
}