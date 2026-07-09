package service;

import model.PerformanceRecord;
import model.Player;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ReportService {

    public List<SalaryReportRow> generateSalaryReport(List<Player> players,
                                                      int month,
                                                      int year) {

        List<SalaryReportRow> rows = new ArrayList<>();

        if (players == null) {
            return rows;
        }

        for (Player player : players) {

            if (player == null) {
                continue;
            }

            int totalPoints = calculateMonthlyPerformancePoints(player, month, year);

            double bonus = player.calculateBonus(totalPoints);
            double salary = player.calculateMonthlySalary(bonus);

            rows.add(new SalaryReportRow(player, totalPoints, bonus, salary));
        }

        return rows;
    }

    public List<Player> sortPlayersByTotalPerformanceDesc(List<Player> players) {

        List<Player> sortedPlayers = new ArrayList<>();

        if (players == null) {
            return sortedPlayers;
        }

        sortedPlayers.addAll(players);

        Collections.sort(sortedPlayers, new Comparator<Player>() {

            @Override
            public int compare(Player p1, Player p2) {

                return Integer.compare(
                        calculateTotalPerformancePoints(p2),
                        calculateTotalPerformancePoints(p1)
                );
            }
        });

        return sortedPlayers;
    }

    public int calculateMonthlyPerformancePoints(Player player,
                                                 int month,
                                                 int year) {

        int totalPoints = 0;

        if (player == null || player.getPerformanceRecords() == null) {
            return totalPoints;
        }

        for (PerformanceRecord record : player.getPerformanceRecords()) {

            if (record == null || record.getMatchRecord() == null) {
                continue;
            }

            LocalDate matchDate = record.getMatchRecord().getMatchDate();

            if (matchDate != null
                    && matchDate.getMonthValue() == month
                    && matchDate.getYear() == year) {

                totalPoints += record.calculatePerformancePoints();
            }
        }

        return totalPoints;
    }

    public int calculateTotalPerformancePoints(Player player) {

        int totalPoints = 0;

        if (player != null && player.getPerformanceRecords() != null) {

            for (PerformanceRecord record : player.getPerformanceRecords()) {

                if (record != null) {
                    totalPoints += record.calculatePerformancePoints();
                }

            }
        }

        return totalPoints;
    }

    public static class SalaryReportRow {

        private final Player player;
        private final int totalPoints;
        private final double bonus;
        private final double monthlySalary;

        public SalaryReportRow(Player player,
                               int totalPoints,
                               double bonus,
                               double monthlySalary) {

            this.player = player;
            this.totalPoints = totalPoints;
            this.bonus = bonus;
            this.monthlySalary = monthlySalary;
        }

        public Player getPlayer() {
            return player;
        }

        public int getTotalPoints() {
            return totalPoints;
        }

        public double getBonus() {
            return bonus;
        }

        public double getMonthlySalary() {
            return monthlySalary;
        }
    }

}