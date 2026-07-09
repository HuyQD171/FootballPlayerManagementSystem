package ui;

import java.util.Scanner;
import service.MatchService;
import service.PlayerService;
import service.ReportService;
import service.TrainingService;
import storage.DataStore;
import util.InputUtil;

public class MainMenu {

    public static void main(String[] args) {
        Scanner sc = InputUtil.SCANNER;
        DataStore dataStore = new DataStore();
        PlayerService playerService = new PlayerService(dataStore);
        TrainingService trainingService = new TrainingService(dataStore, playerService);
        MatchService matchService = new MatchService(dataStore, playerService);
        ReportService reportService = new ReportService();

        PlayerView playerView = new PlayerView(sc, playerService);
        TrainingView trainingView = new TrainingView(sc, trainingService);
        MatchView matchView = new MatchView(sc, matchService);
        ReportView reportView = new ReportView(sc, playerService, reportService);

        int choice;

        do {
            System.out.println("\n===== FOOTBALL PLAYER MANAGEMENT SYSTEM =====");
            System.out.println("1. Player Management");
            System.out.println("2. Training Management");
            System.out.println("3. Match Management");
            System.out.println("4. Reports");
            System.out.println("0. Exit");

            choice = InputUtil.readIntInRange(sc, "Choose: ", 0, 4);

            switch (choice) {
                case 1:
                    playerView.show();
                    break;
                case 2:
                    trainingView.show();
                    break;
                case 3:
                    matchView.show();
                    break;
                case 4:
                    reportView.show();
                    break;
                case 0:
                    System.out.println("Program closed.");
                    break;
            }
        } while (choice != 0);
    }
}
