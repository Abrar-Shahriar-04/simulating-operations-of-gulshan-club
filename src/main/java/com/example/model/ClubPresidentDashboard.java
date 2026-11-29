package com.example.imtiaz_2520903.model;

import java.io.Serializable;

public class ClubPresidentDashboard extends User {

    private String PresidentName;
    private String WelcomeMessage;

    public ClubPresidentDashboard(
            String userName,
            String userEmail,
            String userId,
            String password,
            String presidentName,
            String welcomeMessage) {

        super(userName, userEmail, userId, password);

        PresidentName = presidentName;
        WelcomeMessage = welcomeMessage;
    }

    public String getPresidentName() {
        return PresidentName;
    }

    public void setPresidentName(String presidentName) {
        PresidentName = presidentName;
    }

    public String getWelcomeMessage() {
        return WelcomeMessage;
    }

    public void setWelcomeMessage(String welcomeMessage) {
        WelcomeMessage = welcomeMessage;
    }

    @Override
    public String toString() {
        return "ClubPresidentDashboard{" +
                "PresidentName='" + PresidentName + '\'' +
                ", WelcomeMessage='" + WelcomeMessage + '\'' +
                '}';
    }
}

