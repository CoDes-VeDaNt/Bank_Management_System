package com.securebank.config;

import java.io.File;

public final class AppConfig {
    public static final String APP_NAME = "SecureBank";
    public static final String VERSION = "3.0.0";
    public static final String DB_DIRECTORY =
            System.getProperty("user.home") + File.separator + ".securebank";
    public static final String DB_FILE =
            DB_DIRECTORY + File.separator + "securebank.db";
    public static final String DB_URL = "jdbc:sqlite:" + DB_FILE;

    private AppConfig() {
    }
}
