package ui;

import java.util.List;
import java.util.Scanner;
import model.AttendanceRecord;
import model.TrainingSession;
import service.TrainingService;
import util.InputUtil;

public class TrainingView {

    private final Scanner sc;
    private final TrainingService trainingService;

    public TrainingView(Scanner sc, TrainingService trainingService) {
        this.sc = sc;
        this.trainingService = trainingService;
    }

    public void show() {
        int choice;

        do {
            System.out.println("\n===== TRAINING MANAGEMENT =====");
            System.out.println("1. Create Training Session");
            System.out.println("2. Search Training By ID");
            System.out.println("3. Record Attendance");
            System.out.println("4. Display Training Sessions");
            System.out.println("5. Display Attendance Records");
            System.out.println("0. Back");

            choice = InputUtil.readIntInRange(sc, "Choose: ", 0, 5);

            switch (choice) {
                case 1:
                    createTrainingSession();
                    break;
                case 2:
                    searchTrainingById();
                    break;
                case 3:
                    recordAttendance();
                    break;
                case 4:
                    displayTrainingSessions();
                    break;
                case 5:
                    displayAttendanceRecords();
                    break;
                case 0:
                    break;
            }
        } while (choice != 0);
    }

    private void createTrainingSession() {
        String sessionId = InputUtil.readRequiredString(sc, "Enter Session ID: ");
        java.time.LocalDate trainingDate = InputUtil.readLocalDate(sc,
                "Enter Training Date (yyyy-MM-dd): ");
        String location = InputUtil.readRequiredString(sc, "Enter Location: ");
        String topic = InputUtil.readRequiredString(sc, "Enter Topic: ");

        System.out.println(trainingService.createTrainingSession(sessionId,
                trainingDate, location, topic));
    }

    private void searchTrainingById() {
        String sessionId = InputUtil.readRequiredString(sc, "Enter Session ID: ");
        TrainingSession session = trainingService.findById(sessionId);

        if (session == null) {
            System.out.println("Training session not found.");
            return;
        }

        displayTrainingHeader();
        displayTrainingRow(session);
    }

    private void recordAttendance() {
        String playerId = InputUtil.readRequiredString(sc, "Enter Player ID: ");
        String sessionId = InputUtil.readRequiredString(sc, "Enter Session ID: ");
        String attendanceId = InputUtil.readRequiredString(sc,
                "Enter Attendance ID: ");
        boolean present = InputUtil.readBoolean(sc, "Present (true/false): ");
        System.out.print("Note: ");
        String note = sc.nextLine();

        System.out.println(trainingService.recordAttendance(attendanceId,
                playerId, sessionId, present, note));
    }

    private void displayTrainingSessions() {
        List<TrainingSession> sessions = trainingService.getTrainingSessions();
        if (sessions.isEmpty()) {
            System.out.println("No training sessions found!");
            return;
        }

        System.out.println("\n===== TRAINING SESSION LIST =====");
        displayTrainingHeader();
        for (TrainingSession session : sessions) {
            displayTrainingRow(session);
        }
    }

    private void displayAttendanceRecords() {
        List<AttendanceRecord> records = trainingService.getAttendanceRecords();
        if (records.isEmpty()) {
            System.out.println("No attendance records found!");
            return;
        }

        System.out.println("\n===== ATTENDANCE RECORDS =====");
        System.out.printf("%-8s | %-20s | %-8s | %-20s | %-20s%n",
                "ID", "Player", "Present", "Session", "Note");
        for (AttendanceRecord record : records) {
            System.out.printf("%-8s | %-20s | %-8s | %-20s | %-20s%n",
                    record.getAttendanceId(),
                    record.getPlayer().getFullName(),
                    record.isPresent(),
                    record.getTrainingSession().getSessionId(),
                    record.getNote());
        }
    }

    private void displayTrainingHeader() {
        System.out.printf("%-8s | %-12s | %-15s | %-20s%n",
                "ID", "Date", "Location", "Topic");
    }

    private void displayTrainingRow(TrainingSession session) {
        System.out.printf("%-8s | %-12s | %-15s | %-20s%n",
                session.getSessionId(),
                session.getTrainingDate(),
                session.getLocation(),
                session.getTopic());
    }
}
