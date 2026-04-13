package com.example.uservalidation;

import java.util.ArrayList;
import java.util.List;

// Repository class responsible for storing and managing User objects.

public class UserRepository {

    // Internal list that stores users
    private final List<User> users = new ArrayList<>();

    /**
     * Adds a user to the repository after validating its data.

     * - @param user the user to be added
     * - @throws InvalidUserDataException if the user data is invalid
     */
    public void addUser(User user) throws InvalidUserDataException {

        // Check if the user object is null
        if (user == null) {
            throw new InvalidUserDataException("User cannot be null");
        }

        // List used to collect validation error messages
        List<String> errors = new ArrayList<>();

        // Validate username
        if (user.getUsername() == null || user.getUsername().length() < 3) {
            errors.add("Username must be at least 3 characters long");
        }

        // Validate age
        if (user.getAge() < 0) {
            errors.add("Invalid age: " + user.getAge() + ". Age cannot be negative");
        }

        // If there are validation errors, throw a single exception with all messages
        if (!errors.isEmpty()) {
            throw new InvalidUserDataException(String.join(", ", errors));
        }

        // Add the valid user to the repository
        users.add(user);
    }

    /**
     * Returns a copy of the users list.
     * - This prevents external modification of the internal list.
     */

    public List<User> getUsers() {
        return new ArrayList<>(users);
    }
}