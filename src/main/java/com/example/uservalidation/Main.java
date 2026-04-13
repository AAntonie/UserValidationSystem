package com.example.uservalidation;

/**
 * Entry point of the application.
 * Demonstrates how UserRepository handles both valid and invalid users.
 */
public class Main {

    public static void main(String[] args) {

        // Create a repository instance to store users
        UserRepository repository = new UserRepository();

        // 1. Valid User
        try {
            repository.addUser(new User("testuser", 25));
        } catch (InvalidUserDataException e) {
            // Handle validation error and display message
            System.out.println("Invalid user data: " + e.getMessage());
        }

        // 2. Valid AdminUser
        try {
            repository.addUser(new AdminUser("admin", 30, "full_access"));
        } catch (InvalidUserDataException e) {
            System.out.println("Invalid user data: " + e.getMessage());
        }

        // 3. Invalid user (username too short)
        try {
            repository.addUser(new User("ab", 22));
        } catch (InvalidUserDataException e) {
            System.out.println("Invalid user data: " + e.getMessage());
        }

        // 4. Invalid user (negative age)
        try {
            repository.addUser(new User("baduser", -5));
        } catch (InvalidUserDataException e) {
            System.out.println("Invalid user data: " + e.getMessage());
        }

        // 5. Invalid user (null user)
        try {
            repository.addUser(null);
        } catch (InvalidUserDataException e) {
            System.out.println("Invalid user data: " + e.getMessage());
        }

        // 6. Invalid user (username is null)
        try {
            repository.addUser(new User(null, 20));
        } catch (InvalidUserDataException e) {
            System.out.println("Invalid user data: " + e.getMessage());
        }

        // 7. Invalid user (username is null and negative age)
        try {
            repository.addUser(new User(null, -2));
        } catch (InvalidUserDataException e) {
            System.out.println("Invalid user data: " + e.getMessage());
        }

        // Print all valid users
        System.out.println("\n=== VALID USERS ===");

        // Iterate through the list of users and display their details
        for (User user : repository.getUsers()) {

            // Check if the user is an AdminUser
            if (user instanceof AdminUser admin) {

                // Print admin-specific details
                System.out.printf("ADMIN -> %s | age: %d | permission: %s%n", admin.getUsername(), admin.getAge(), admin.getPermissionLevel());
            } else {

                // Print regular user details
                System.out.printf("USER  -> %s | age: %d%n", user.getUsername(), user.getAge());
            }
        }
    }
}