package com.example.imtiaz_2520903.model;

public class ClubMemberDashboard extends User {

    private String MemberName;
    private String WelcomeMessage;

    public ClubMemberDashboard(
            String userName,
            String userEmail,
            String userId,
            String password,
            String memberName,
            String welcomeMessage) {

        super(userName, userEmail, userId, password);

        MemberName = memberName;
        WelcomeMessage = welcomeMessage;
    }

    public String getMemberName() {
        return MemberName;
    }

    public void setMemberName(String memberName) {
        MemberName = memberName;
    }

    public String getWelcomeMessage() {
        return WelcomeMessage;
    }

    public void setWelcomeMessage(String welcomeMessage) {
        WelcomeMessage = welcomeMessage;
    }

    @Override
    public String toString() {
        return "ClubMemberDashboard{" +
                "MemberName='" + MemberName + '\'' +
                ", WelcomeMessage='" + WelcomeMessage + '\'' +
                '}';
    }
}
