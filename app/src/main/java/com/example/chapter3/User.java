package com.example.chapter3;

public class User {
    public String Id;
    public String Name;
    public String Description;
    public String ScreenName;
    public String URL;
    public String FollowersCount;
    public String FriendsCount;

    @Override
    public String toString() {
        return "User{Id='" + Id + "', ScreenName='" + ScreenName + "', Name='" + Name + "'}";
    }
}
