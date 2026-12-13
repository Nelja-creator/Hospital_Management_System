package com.mycompany.hospital_management_system;

import at.favre.lib.crypto.bcrypt.BCrypt;
import java.util.Scanner;

/** Prints a BCrypt hash for a password, used when creating the first admin user. */
public class HashPassword {

    public static void main(String[] args) {
        System.out.print("Enter the password to hash: ");
        String password = new Scanner(System.in).nextLine();
        System.out.println(BCrypt.withDefaults().hashToString(12, password.toCharArray()));
    }
}