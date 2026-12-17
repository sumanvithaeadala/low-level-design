package org.CreationalPatterns.SingletonPattern.Solution;

import org.CreationalPatterns.SingletonPattern.Solution.AppSettings;

public class SingletonPattern {

    public static void main(String[] args) {
        AppSettings appSettings1 = AppSettings.getInstance();
        AppSettings appSettings2 = AppSettings.getInstance();

        System.out.println("AppSettings 1 Database URL: " + appSettings1.getDatabaseurl());
        System.out.println("AppSettings 2 Database URL: " + appSettings2.getDatabaseurl());

        appSettings1.setApiKey("new-api-key-12345");
        System.out.println("AppSettings 1 API Key: " + appSettings1.getApiKey());
        System.out.println("AppSettings 2 API Key: " + appSettings2.getApiKey());

    }
}
