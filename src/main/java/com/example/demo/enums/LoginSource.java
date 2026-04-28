package com.example.demo.enums;

public enum LoginSource {
    APP("app"),
    PC("pc"),
    MINI_PROGRAM("mini");

    private final String code;

    LoginSource(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static LoginSource fromCode(String code) {
        for (LoginSource source : values()) {
            if (source.code.equalsIgnoreCase(code)) {
                return source;
            }
        }
        throw new IllegalArgumentException("Unsupported login source: " + code);
    }
}
