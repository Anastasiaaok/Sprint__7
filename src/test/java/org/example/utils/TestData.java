package org.example.utils;

import java.util.UUID;

public class TestData {

    public static String randomLogin() {
        return "login_" + UUID.randomUUID();
    }

    public static String randomPassword() {
        return "pass_" + UUID.randomUUID();
    }

    public static String randomFirstName() {
        return "name_" + UUID.randomUUID();
    }
}