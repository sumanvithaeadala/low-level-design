package org.CreationalPatterns.SingletonPattern.Problem;

public class WithoutSingletonPattern {

    public static void main(String[] args) {
        AppSettings appSettings1 = new AppSettings();
        AppSettings appSettings2 = new AppSettings();

        System.out.println("AppSettings 1 Database URL: " + appSettings1.getDatabaseurl());
        System.out.println("AppSettings 2 Database URL: " + appSettings2.getDatabaseurl());

        appSettings2.setApiKey("new-api-key-12345");

        System.out.println("AppSettings 1 API Key: " + appSettings1.getApiKey());
        System.out.println("AppSettings 2 API Key: " + appSettings2.getApiKey());
    }
}
