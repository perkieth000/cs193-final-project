package ListeningTimeCalculator;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

/**
 * An application that tracks and stores weeks of music listening
 * data in minutes that is inputted by the user.
 * 
 * @author Ethan Perkins
 * @version 1.0 - Nov 29, 2026
 */

public class ListeningTimeCalculator {
    private static int totalListeningTime = 0;
    private static ArrayList<ListenWeek> weeks = new ArrayList<ListenWeek>();
    private static boolean running = true;

    /**
     * Calculates the total amount of listening time that
     * the user has listened to.
     * 
     * @param weeks the array of weeks of listening time
     */
    public static void calculateTotalListeningTime(ListenWeek[] weeks) {
        int localTotal = 0;
        for (int i = 0; i < weeks.length; i++) {
            localTotal += weeks[i].getMinutesListened();
        }
        totalListeningTime = localTotal;
    }

    /**
     * Reads the week data in weeks.txt and configures the weeks ArrayList
     * with the data.
     */
    public static void readWeeks() {
        try (BufferedReader br = new BufferedReader(new FileReader("ListeningTimeCalculator/weeks.txt"))) {
            weeks.clear();
            String line = null;
            while ((line = (String) br.readLine()) != null) {
                weeks.add(new ListenWeek(line));
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Adds the inputted ListenWeek object to the data in weeks.txt
     * 
     * @param week the week being added
     */
    public static void addWeek(ListenWeek week) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("ListeningTimeCalculator/weeks.txt", true))) {
            weeks.add(week);
            pw.println(week.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        while (running) {
            readWeeks();

            calculateTotalListeningTime(weeks.toArray(new ListenWeek[0]));
            // clears the terminal, for terminal access
            System.out.print("\033[H\033[2J");
            System.out.flush();
            
            // displays a makeshift user interface for the terminal
            IO.println("------------------------------------");
            IO.println("Music Listening Time Calculator");
            IO.println("------------------------------------");
            IO.println("Total Minutes Listened: " + totalListeningTime);
            if (weeks.size() > 0)
                IO.println("Most Recently Added Week: " + weeks.getLast());
            IO.println("Number of Weeks: " + weeks.size());
            IO.println("------------------------------------");
            IO.println("Select, invalid selection will exit.");
            
            // print the options
            IO.println(" 1. Add Week");
            IO.println(" 2. View Weeks");
            IO.println(" 3. View Stats");
            
            int choice = -1;

            // validate the user's choice
            try {
                choice = Integer.parseInt(IO.readln("--> "));
                // add the week to the user's week data
                if (choice == 1) {
                    String[] date = IO.readln("Date as String (m/d/y) --> ").split("/");
                    ListenWeek week = new ListenWeek(
                        Integer.parseInt(date[2]), 
                        Integer.parseInt(date[0]), 
                        Integer.parseInt(date[1])
                    );
                    int mins = Integer.parseInt(IO.readln("Minutes Listened --> "));
                    week.setMinutesListened(mins);
                    addWeek(week);
                    IO.println("Week '" + weeks.getLast() + "' successfully added!");
                } else if (choice == 2) {
                    // clears the terminal, temporary for terminal access
                    System.out.print("\033[H\033[2J");
                    System.out.flush();

                    if (totalListeningTime == 0) {
                        IO.println("There is no week listening time data.");
                        IO.readln("Press ENTER to continue");
                    } else {
                        IO.println("Weeks currently stored in weeks.txt:");
                        for (int i = 0; i < weeks.size(); i++) {
                            double localPercent = (weeks.get(i).getMinutesListened() / 10080.0) * 100.0;
                            IO.println(" " + (i + 1) + ". " + weeks.get(i) + " - " + String.format("%.2f", localPercent) + "%");
                        }
                        IO.readln("Press ENTER to continue");
                    }

                } else if (choice == 3) { 
                    // clears the terminal, temporary for terminal access
                    System.out.print("\033[H\033[2J");
                    System.out.flush();

                    if (totalListeningTime == 0) {
                        IO.println("There is no week listening time data.");
                        IO.readln("Press ENTER to continue");
                    } else {
                        IO.println("Gathered Stats");
                        IO.println(" - You have spent " + totalListeningTime + " total minutes listening to music");
                        double percent = (totalListeningTime / (10080.0 * weeks.size())) * 100;
                        IO.println(" - You have spent " + String.format("%.2f", percent) + "% of the " + weeks.size() + " weeks given listening to music");
                        IO.readln("Press ENTER to continue");
                    }

                } else {
                    // closes the application if choice is invalid
                    IO.println("Invalid choice. Exiting program.");
                    running = false;
                }
            } catch (Exception e) {
                // closes the application if choice throws error
                IO.println("Invalid value. Process failed.");
                running = false;
            }
        }
    }
}