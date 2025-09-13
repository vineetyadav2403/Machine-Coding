package entity;

import constants.UserType;

public class User {

    private String userId;
    private String userName;
    private UserType userType;
    private String passkey;

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", userName='" + userName + '\'' +
                ", userType=" + userType +
                '}';
    }

    public User() {
    }

    public User(String userId, String userName, UserType userType, String passkey) {
        this.userId = userId;
        this.userName = userName;
        this.userType = userType;
        this.passkey = passkey;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public UserType getUserType() {
        return userType;
    }

    public void setUserType(UserType userType) {
        this.userType = userType;
    }

    public String getPasskey() {
        return passkey;
    }

    public void setPasskey(String passkey) {
        this.passkey = passkey;
    }
}
