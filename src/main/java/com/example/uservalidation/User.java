package com.example.uservalidation;

public class User {

    // Username of the user
    private final String username;

    // Age of the user
    private final int age;


    //Constructs a User object with a username and age.

    public User(String username, int age) {
        this.username = username;
        this.age = age;
    }

    //Returns the username of the user.
    public String getUsername() {
        return username;
    }

    //Returns the age of the user.
    public int getAge() {
        return age;
    }
}