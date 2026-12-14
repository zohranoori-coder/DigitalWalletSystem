
package edu.auw.wallet;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class FileHandler {

    private static final String FILE_NAME = "wallet_data.dat";

    // Save wallet system data
    public static void saveData(WalletSystem system) {

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream(FILE_NAME))) {

            output.writeObject(system);

            System.out.println("Data saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load wallet system data
    public static WalletSystem loadData() {

        try (ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream(FILE_NAME))) {

            WalletSystem system =
                (WalletSystem) input.readObject();

            System.out.println("Data loaded successfully!");

            return system;

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("No saved data found. Starting a new system.");

            return new WalletSystem();
        }
    }
}

