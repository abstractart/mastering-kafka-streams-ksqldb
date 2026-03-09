package com.example.chapter3;

public class Tweet {
    public long CreatedAt;
    public long Id;
    public String Text;
    public String Source;
    public User User;

    @Override
    public String toString() {
        return "Tweet{Id=" + Id + ", Text='" + Text + "', User=" + User + "}";
    }
}
