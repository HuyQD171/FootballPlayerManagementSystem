package ui;

import java.util.List;
import java.util.Scanner;
import model.MatchRecord;
import model.PerformanceRecord;
import service.MatchService;
import util.InputUtil;

public class MatchView {

    private final Scanner sc;
    private final MatchService matchService;

    public MatchView(Scanner sc, MatchService matchService) {
        this.sc = sc;
        this.matchService = matchService;
    }

    public void show() {
        int choice;

        do {
            System.out.println("\n===== MATCH MANAGEMENT =====");
            System.out.println("1. Create Match Record");
            System.out.println("2. Add Performance Record");
            System.out.println("3. Display Match Records");
            System.out.println("4. Display Performance Records");
            System.out.println("0. Back");

            choice = InputUtil.readIntInRange(sc, "Choose: ", 0, 4);

            switch (choice) {
                case 1:
                    createMatchRecord();
                    break;
                case 2:
                    addPerformanceRecord();
                    break;
                case 3:
                    displayMatchRecords();
                    break;
                case 4:
                    displayPerformanceRecords();
                    break;
                case 0:
                    break;
            }
        } while (choice != 0);
    }

    private void createMatchRecord() {
        String matchId = InputUtil.readRequiredString(sc, "Enter Match ID: ");
        java.time.LocalDate matchDate = InputUtil.readLocalDate(sc,
                "Enter Match Date (yyyy-MM-dd): ");
        String opponentTeam = InputUtil.readRequiredString(sc,
                "Enter Opponent Team: ");
        String matchType = InputUtil.readOption(sc,
                "Enter Match Type (Friendly/League/Cup): ",
                "Friendly", "League", "Cup");

        System.out.println(matchService.createMatchRecord(matchId, matchDate,
                opponentTeam, matchType));
    }

    private void addPerformanceRecord() {
        String matchId = InputUtil.readRequiredString(sc, "Enter Match ID: ");
        String playerId = InputUtil.readRequiredString(sc, "Enter Player ID: ");
        String performanceId = InputUtil.readRequiredString(sc,
                "Enter Performance ID: ");
        int goals = InputUtil.readIntMin(sc, "Enter Goals: ", 0);
        int assists = InputUtil.readIntMin(sc, "Enter Assists: ", 0);
        int yellowCards = InputUtil.readIntInRange(sc, "Enter Yellow Cards: ", 0, 2);
        int redCards = InputUtil.readIntInRange(sc, "Enter Red Cards: ", 0, 1);
        int minutesPlayed = InputUtil.readIntInRange(sc,
                "Enter Minutes Played: ", 0, 120);

        System.out.println(matchService.addPerformanceRecord(performanceId,
                playerId, matchId, goals, assists, yellowCards,
                redCards, minutesPlayed));
    }

    private void displayMatchRecords() {
        List<MatchRecord> matches = matchService.getMatches();
        if (matches.isEmpty()) {
            System.out.println("No match records available.");
            return;
        }

        System.out.println("\n===== MATCH RECORDS =====");
        displayMatchHeader();
        for (MatchRecord match : matches) {
            displayMatchRow(match);
        }
    }

    private void displayPerformanceRecords() {
        List<PerformanceRecord> records = matchService.getPerformanceRecords();
        if (records.isEmpty()) {
            System.out.println("No performance records available.");
            return;
        }

        System.out.println("\n===== PERFORMANCE RECORDS =====");
        System.out.printf("%-8s | %-20s | %-8s | %5s | %7s | %6s | %4s | %7s | %6s%n",
                "ID", "Player", "Match", "Goals", "Assists", "Yellow", "Red", "Minutes", "Points");
        for (PerformanceRecord record : records) {
            System.out.printf("%-8s | %-20s | %-8s | %5d | %7d | %6d | %4d | %7d | %6d%n",
                    record.getPerformanceId(),
                    record.getPlayer().getFullName(),
                    record.getMatchRecord().getMatchId(),
                    record.getGoals(),
                    record.getAssists(),
                    record.getYellowCards(),
                    record.getRedCards(),
                    record.getMinutesPlayed(),
                    record.calculatePerformancePoints());
        }
    }

    private void displayMatchHeader() {
        System.out.printf("%-8s | %-12s | %-20s | %-8s%n",
                "ID", "Date", "Opponent", "Type");
    }

    private void displayMatchRow(MatchRecord match) {
        System.out.printf("%-8s | %-12s | %-20s | %-8s%n",
                match.getMatchId(),
                match.getMatchDate(),
                match.getOpponentTeam(),
                match.getMatchType());
    }
}
