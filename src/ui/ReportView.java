package ui;

import java.util.List;
import java.util.Scanner;
import model.Player;
import model.StarPlayer;
import service.PlayerService;
import service.ReportService;
import util.InputUtil;

public class ReportView {

    private final Scanner sc;
    private final PlayerService playerService;
    private final ReportService reportService;

    public ReportView(Scanner sc, PlayerService playerService,
            ReportService reportService) {
        this.sc = sc;
        this.playerService = playerService;
        this.reportService = reportService;
    }

    public void show() {
        int choice;

        do {
            System.out.println("\n===== REPORT MANAGEMENT =====");
            System.out.println("1. Generate Salary Report");
            System.out.println("2. Generate Top Scorer Report");
            System.out.println("3. Manage Bonus Multiplier (Star Player)");
            System.out.println("0. Back");

            choice = InputUtil.readIntInRange(sc, "Choose: ", 0, 3);

            switch (choice) {
                case 1:
                    generateSalaryReport();
                    break;
                case 2:
                    generateTopScorerReport();
                    break;
                case 3:
                    manageBonusMultiplier();
                    break;
                case 0:
                    break;
            }
        } while (choice != 0);
    }

    private void generateSalaryReport() {
        int month = InputUtil.readIntInRange(sc,
                "Enter month (1-12): ", 1, 12);

        int year = InputUtil.readIntMin(sc,
                "Enter year: ", 2000);

        List<ReportService.SalaryReportRow> rows
                = reportService.generateSalaryReport(
                        playerService.getPlayers(),
                        month,
                        year);

        System.out.println("\n=++= PLAYER SALARY REPORT =++=");

        if (rows.isEmpty()) {
            System.out.println("No players available.");
            return;
        }

        System.out.println("-----------------------------------------------------------------------------------------------");
        System.out.printf("%-10s | %-25s | %-10s | %-18s | %-12s | %-15s%n",
                "Player ID", "Name", "Type", "Performance Points", "Bonus", "Monthly Salary");
        System.out.println("-----------------------------------------------------------------------------------------------");

        for (ReportService.SalaryReportRow row : rows) {
            Player player = row.getPlayer();

            System.out.printf("%-10s | %-25s | %-10s | %-18d | %-12.2f | %-15.2f%n",
                    player.getPlayerId(),
                    player.getFullName(),
                    player.getPlayerType(),
                    row.getTotalPoints(),
                    row.getBonus(),
                    row.getMonthlySalary());
        }

        System.out.println("-----------------------------------------------------------------------------------------------");
    }

    private void generateTopScorerReport() {
        List<Player> sortedPlayers
                = reportService.sortPlayersByTotalPerformanceDesc(
                        playerService.getPlayers());

        System.out.println("\n=++= TOP SCORER REPORT =++=");

        if (sortedPlayers.isEmpty()) {
            System.out.println("No players available.");
            return;
        }

        System.out.println("---------------------------------------------------------------");
        System.out.printf("%-5s | %-10s | %-25s | %-18s%n",
                "Rank", "Player ID", "Name", "Performance Points");
        System.out.println("---------------------------------------------------------------");

        int limit = Math.min(10, sortedPlayers.size());

        for (int i = 0; i < limit; i++) {
            Player player = sortedPlayers.get(i);
            int totalPoints = reportService.calculateTotalPerformancePoints(player);

            System.out.printf("%-5d | %-10s | %-25s | %-18d%n",
                    i + 1,
                    player.getPlayerId(),
                    player.getFullName(),
                    totalPoints);
        }

        System.out.println("---------------------------------------------------------------");
    }

    private void manageBonusMultiplier() {
        System.out.println("\n===== BONUS MULTIPLIER MANAGEMENT =====");
        System.out.println("Current Bonus Multiplier for Star Player: "
                + StarPlayer.getBonusMultiplier() + " VND/point");

        double newMultiplier = InputUtil.readDoubleMin(sc,
                "Enter new multiplier (or 0 to keep current): ", 0);
        if (newMultiplier > 0) {
            try {
                StarPlayer.setBonusMultiplier(newMultiplier);
                System.out.println("Updated bonus multiplier to: " + newMultiplier);
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("No change was made.");
        }
    }
}
