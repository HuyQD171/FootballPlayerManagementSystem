package ui;

import java.util.List;
import java.util.Scanner;
import model.Player;
import service.PlayerService;
import util.InputUtil;

public class PlayerView {

    private final Scanner sc;
    private final PlayerService playerService;

    public PlayerView(Scanner sc, PlayerService playerService) {
        this.sc = sc;
        this.playerService = playerService;
    }

    public void show() {
        int choice;

        do {
            System.out.println("\n===== PLAYER MANAGEMENT =====");
            System.out.println("1. Add Player");
            System.out.println("2. Update Player");
            System.out.println("3. Search Player By ID");
            System.out.println("4. Change Player Status");
            System.out.println("5. Display Players");
            System.out.println("0. Back");

            choice = InputUtil.readIntInRange(sc, "Choose: ", 0, 5);

            switch (choice) {
                case 1:
                    addPlayer();
                    break;
                case 2:
                    updatePlayer();
                    break;
                case 3:
                    searchPlayerById();
                    break;
                case 4:
                    changePlayerStatus();
                    break;
                case 5:
                    displayPlayers();
                    break;
                case 0:
                    break;
            }
        } while (choice != 0);
    }

    private void addPlayer() {
        String playerId = InputUtil.readRequiredString(sc, "Enter Player ID: ");
        String playerType = InputUtil.readOption(sc,
                "Enter Player Type (Regular/Star): ", "Regular", "Star");
        String fullName = InputUtil.readRequiredString(sc, "Enter Full Name: ");
        int age = InputUtil.readIntMin(sc, "Enter Age: ", 1);
        String nationality = InputUtil.readRequiredString(sc, "Enter Nationality: ");
        String position = InputUtil.readPosition(sc, "Enter Position (GK/DF/MF/ST/FW): ");
        int shirtNumber = readAvailableShirtNumber(null);
        double baseSalary = InputUtil.readDoubleMin(sc, "Enter Base Salary: ", 0);

        System.out.println(playerService.addPlayer(playerId, playerType, fullName,
                age, nationality, position, shirtNumber, baseSalary));
    }

    private void updatePlayer() {
        String playerId = InputUtil.readRequiredString(sc, "Enter Player ID to update: ");
        Player player = playerService.findById(playerId);
        if (player == null) {
            System.out.println("Player not found.");
            return;
        }

        String fullName = InputUtil.readRequiredString(sc, "Enter New Full Name: ");
        int age = InputUtil.readIntMin(sc, "Enter New Age: ", 1);
        String nationality = InputUtil.readRequiredString(sc, "Enter New Nationality: ");
        String position = InputUtil.readPosition(sc, "Enter New Position (GK/DF/MF/ST/FW): ");
        int shirtNumber = readAvailableShirtNumber(playerId);
        double baseSalary = InputUtil.readDoubleMin(sc, "Enter New Base Salary: ", 0);
        String status = InputUtil.readOption(sc,
                "Enter New Status (Active/Inactive/Injured): ",
                "Active", "Inactive", "Injured");

        System.out.println(playerService.updatePlayer(playerId, fullName, age,
                nationality, position, shirtNumber, baseSalary, status));
    }

    private void searchPlayerById() {
        String playerId = InputUtil.readRequiredString(sc, "Enter Player ID: ");
        Player player = playerService.findById(playerId);

        if (player == null) {
            System.out.println("Player not found.");
            return;
        }

        displayPlayerHeader();
        displayPlayerRow(player);
    }

    private void changePlayerStatus() {
        String playerId = InputUtil.readRequiredString(sc,
                "Enter Player ID to change status: ");
        String status = InputUtil.readOption(sc,
                "Enter New Status (Active/Inactive/Injured): ",
                "Active", "Inactive", "Injured");
        System.out.println(playerService.changePlayerStatus(playerId, status));
    }

    private void displayPlayers() {
        List<Player> players = playerService.getPlayers();
        if (players.isEmpty()) {
            System.out.println("No players found.");
            return;
        }

        System.out.println("\n===== PLAYER LIST =====");
        displayPlayerHeader();
        for (Player player : players) {
            displayPlayerRow(player);
        }
    }

    private int readAvailableShirtNumber(String ignoredPlayerId) {
        while (true) {
            int shirtNumber = InputUtil.readIntInRange(sc,
                    "Enter Shirt Number (1-99): ", 1, 99);
            if (!playerService.isShirtNumberExists(shirtNumber, ignoredPlayerId)) {
                return shirtNumber;
            }
            System.out.println("Shirt number already exists.");
        }
    }

    private void displayPlayerHeader() {
        System.out.printf("%-8s | %-20s | %-5s | %-15s | %-8s | %-9s | %-12s | %-10s | %-7s%n",
                "ID", "Name", "Age", "Nationality", "Position", "Shirt No", "Salary", "Status", "Type");
    }

    private void displayPlayerRow(Player player) {
        System.out.printf("%-8s | %-20s | %-5d | %-15s | %-8s | %-9d | %-12.2f | %-10s | %-7s%n",
                player.getPlayerId(),
                player.getFullName(),
                player.getAge(),
                player.getNationality(),
                player.getPosition(),
                player.getShirtNumber(),
                player.getBaseSalary(),
                player.getStatus(),
                player.getPlayerType());
    }
}
