package com.example.uservalidation;

/**
 * Represents a specialized type of User with administrative privileges.
 * Inherits common properties from the User class and adds a permission level.
 */
public class AdminUser extends User {

    // Defines the level of permissions assigned to the admin user
    private final String permissionLevel;

    //Constructs an AdminUser with username, age, and permission level.

    public AdminUser(String username, int age, String permissionLevel) {
        super(username, age); // Calls the constructor of the parent (User) class
        this.permissionLevel = permissionLevel;
    }


    //Returns the permission level of the admin user.

    public String getPermissionLevel() {
        return permissionLevel;
    }
}