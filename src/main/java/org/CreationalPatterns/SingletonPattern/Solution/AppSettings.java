package org.CreationalPatterns.SingletonPattern.Solution;

public class AppSettings {

    private static AppSettings instance;
    private String databaseurl;
    private String apiKey;

    // made constructor private to avoid object creation from outside the class
    private AppSettings() {
        databaseurl = "jdbc:mysql://localhost:3306/mydb";;
        apiKey = "1234567890abcdef";
    }

 // public static method to provide access to the single instance of the class
    public static AppSettings getInstance() {
        if (instance == null) {
            System.out.println("Creating new instance of AppSettings");
            instance = new AppSettings();
        }
        return instance;
    }

    public String getDatabaseurl() {
        return databaseurl;
    }

    public void setDatabaseurl(String databaseurl) {
        this.databaseurl = databaseurl;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }
}
