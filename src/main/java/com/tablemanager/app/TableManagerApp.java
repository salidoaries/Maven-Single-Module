package com.tablemanager.app;

import com.tablemanager.service.TableService;
import com.tablemanager.utility.FileUtility;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class TableManagerApp {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        File file = null;

        try {
            // Determine file from argument or prompt
            if (args.length > 0) {
                String fileName = args[0].endsWith(".txt") ? args[0] : args[0] + ".txt";
                file = getFile(fileName, scan);
            } else {
                file = promptForFile(scan);
            }

            TableService manager = new TableService(file);

            // Load or create table
            if (FileUtils.sizeOf(file) > 0) {
                manager.loadTable();
                System.out.println("\nLoaded table from: " + file.getName());
                manager.printTable();
            } else {
                int[] dims = askTableDimensions(scan);
                manager.generateNewTable(dims[0], dims[1]);
                System.out.println("\nNew table created successfully:");
                manager.printTable();
            }

            runMenu(manager, scan);

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("\nExiting program. Goodbye!");
            scan.close();
        }
    }

    // --- Get file from argument or prompt ---
    private static File getFile(String fileName, Scanner scan) {
        try {
            return FileUtility.fileExists(fileName)
                    ? FileUtility.validateFile(fileName)
                    : FileUtility.createFile(fileName);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
            return promptForFile(scan);
        }
    }

    // --- Prompt user to create or validate file ---
    private static File promptForFile(Scanner scan) {
        while (true) {
            System.out.print("Enter file name (without extension for new, or full name for existing): ");
            String input = scan.nextLine().trim();
            String fileName = input.endsWith(".txt") ? input : input + ".txt";

            try {
                return FileUtility.fileExists(fileName)
                        ? FileUtility.validateFile(fileName)
                        : FileUtility.createFile(fileName);
            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // --- Ask user for table dimensions (rows x cols) ---
    private static int[] askTableDimensions(Scanner scan) {
        while (true) {
            System.out.print("Enter table dimension (e.g., 3x3): ");
            String input = scan.nextLine().trim();
            String[] parts = input.split("x");

            if (parts.length != 2) {
                System.out.println("Invalid format. Use [rows]x[cols].");
                continue;
            }

            try {
                int rows = Integer.parseInt(parts[0].trim());
                int cols = Integer.parseInt(parts[1].trim());
                if (rows <= 0 || cols <= 0) {
                    System.out.println("Rows and columns must be positive.");
                    continue;
                }
                return new int[]{rows, cols};
            } catch (NumberFormatException e) {
                System.out.println("Invalid numbers. Enter digits only.");
            }
        }
    }

    // --- Menu Loop ---
    private static void runMenu(TableService manager, Scanner scan) {
        boolean running = true;

        while (running) {
            System.out.println("\nMenu:");
            System.out.println("[search]  - Search");
            System.out.println("[edit]    - Edit");
            System.out.println("[add_row] - Add Row");
            System.out.println("[sort]    - Sort");
            System.out.println("[print]   - Print");
            System.out.println("[reset]   - Reset");
            System.out.println("[x]       - Exit");
            System.out.print("\nChoose an option: ");

            String choice = scan.nextLine().trim().toLowerCase();

            switch (choice) {
                case "search" -> manager.search();
                case "edit" -> manager.edit();
                case "add_row" -> manager.addRow();
                case "sort" -> manager.sortRow();
                case "print" -> manager.printTable();
                case "reset" -> {
                    int[] dims = askTableDimensions(scan);
                    manager.generateNewTable(dims[0], dims[1]);
                    manager.printTable();
                }
                case "x" -> running = false;
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }
}
