import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// --- ABSTRACTION & ENCAPSULATION ---
class App {
    private String name;
    private int timeSpent; // Encapsulated: Only modified through methods

    public App(String name) {
        this.name = name;
        this.timeSpent = 0;
    }

    public void addUsageTime(int minutes) {
        if (minutes > 0) {
            this.timeSpent += minutes;
        } else {
            System.out.println("Error: Time must be a positive number.");
        }
    }

    public int getTimeSpent() { return this.timeSpent; }
    public String getName() { return this.name; }
}

// --- COMPOSITION ---
// The User class manages the collection of Apps and handles the zone logic.
class User {
    private String username;
    private List<App> installedApps; 

    public User(String username) {
        this.username = username;
        this.installedApps = new ArrayList<>();
    }

    public void installApp(App app) {
        installedApps.add(app);
    }

    public void logSession(String appName, int minutes) {
        boolean found = false;
        for (App app : installedApps) {
            if (app.getName().equalsIgnoreCase(appName)) {
                app.addUsageTime(minutes);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Error: App '" + appName + "' not found on your device.");
        }
    }

    // Helper method to calculate raw total time
    public int getTotalTime() {
        int total = 0;
        for (App app : installedApps) {
            total += app.getTimeSpent();
        }
        return total;
    }

    public void viewDashboard() {
        System.out.println("\n--- " + username + "'s Live Dashboard ---");
        for (App app : installedApps) {
            System.out.println("- " + app.getName() + ": " + app.getTimeSpent() + " minutes");
        }
        
        int total = getTotalTime();
        System.out.println("-----------------------------------");
        System.out.println("Total Screen Time: " + total + " minutes");
        
        // ZONE LOGIC
        System.out.print("Current Status: ");
        if (total > 180) {
            System.out.println("🚨 WARNING! (Exceeded 3 hours)");
        } else if (total > 100) {
            System.out.println("🟠 ORANGE ZONE");
        } else if (total > 80) {
            System.out.println("🟡 YELLOW ZONE");
        } else if (total > 60) {
            System.out.println("🟢 GREEN ZONE");
        } else {
            System.out.println("🌟 EXCELLENT (Under 60 mins)");
        }
        System.out.println("-----------------------------------\n");
    }

    // SPECIFIC FEEDBACK LOGIC
    public void printEndOfDaySummary() {
        int total = getTotalTime();
        
        System.out.println("\n===================================");
        System.out.println("   END OF DAY DETOX SUMMARY");
        System.out.println("===================================");
        System.out.println("User: " + username);
        System.out.println("Total Time: " + total + " minutes");
        System.out.print("Feedback: ");

        if (total > 180) {
            System.out.println("WARNING! You have exceeded 3 hours. You need a serious digital detox tomorrow.");
        } else if (total >= 100 && total <= 180) {
            System.out.println("You must reduce your screen time by 60 minutes.");
        } else if (total > 60 && total < 100) {
            System.out.println("Not bad, but try to get your time under 60 minutes tomorrow!");
        } else if (total <= 60) {
            System.out.println("Great job you have made a productive day!");
        }
        System.out.println("===================================\n");
    }
}

// --- MAIN EXECUTION CLASS ---
public class detoxtracker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Welcome to the Digital Detox Tracker ===");
        System.out.print("Please enter your name: ");
        String userName = scanner.nextLine();

        User student = new User(userName);

        // Pre-installing the specific apps requested
        student.installApp(new App("Facebook"));
        student.installApp(new App("Instagram"));
        student.installApp(new App("YouTube"));
        student.installApp(new App("Snapchat"));
        student.installApp(new App("Other"));

        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Log App Usage");
            System.out.println("2. View Dashboard & Status Zones");
            System.out.println("3. Exit & View Final Feedback");
            System.out.print("Choose an option (1-3): ");
            
            // ERROR HANDLING: Check if user typed a number for the menu
            if (!scanner.hasNextInt()) {
                System.out.println("\n❌ Error: Please enter a valid number (1, 2, or 3).");
                scanner.next(); // Clear the bad input
                continue;
            }
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear the "enter" key

            switch (choice) {
                case 1:
                    System.out.print("Enter app name (Facebook, Instagram, YouTube, Snapchat, Other): ");
                    String appName = scanner.nextLine();
                    
                    System.out.print("How many minutes did you spend on it? ");
                    
                    // ERROR HANDLING: Strict check for minutes only
                    if (scanner.hasNextInt()) {
                        int minutes = scanner.nextInt();
                        student.logSession(appName, minutes);
                        System.out.println("✅ Time logged successfully!");
                    } else {
                        System.out.println("\n❌ Error: You must collect time in minutes only (e.g., type '45', not '45 mins').");
                        scanner.next(); // Clear the bad input so it doesn't infinite loop
                    }
                    break;
                    
                case 2:
                    student.viewDashboard();
                    break;
                    
                case 3:
                    student.printEndOfDaySummary();
                    isRunning = false;
                    break;
                    
                default:
                    System.out.println("\n❌ Error: Invalid choice. Please select 1, 2, or 3.");
            }
        }
        
        scanner.close(); 
    }
}