package org.CreationalPatterns.SingletonPattern.Problem;

public class AppSettings {

    private String databaseurl;
    private String apiKey;

    public AppSettings() {
        databaseurl = "jdbc:mysql://localhost:3306/mydb";;
        apiKey = "1234567890abcdef";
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
