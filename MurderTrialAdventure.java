import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MurderTrialAdventure {
    private static Scanner scanner = new Scanner(System.in);
    private static List<String> courtRecord = new ArrayList<>();
    private static int credibility = 3;
    public static String name;

    public static void main(String[] args) {
        printHeader("TURNABOUT MIDNIGHT: THE STUDY MURDER");
        System.out.print("Enter your name: ");
        name = scanner.nextLine(); // Read a full line of text

        System.out.println("Welcome, " + name + ".");

        System.out.println("Victim: Lady Sarah Caron, a wealthy art collector.");
        System.out.println("Defendant: Louis, her son, found holding the murder weapon.");
        System.out.println("As his defense attorney, you have one chance to find the truth.");
        
        courtRecord.add("Autopsy Report (Time of death: 10:00 PM - 10:30 PM; Cause: Blunt force to back of head)");
        System.out.println("\n>> Added 'Autopsy Report' to your Court Record.");
        pause();

        investigationPhase();
        trialPhase();
    }

    // PHASE 1: CRIME SCENE INVESTIGATION
    private static void investigationPhase() {
        printHeader("PHASE 1: CARON MANSION - THE STUDY");
        System.out.println("Police tape surrounds the room. You have a few minutes to inspect the scene.");

        boolean checkedDesk = false;
        boolean checkedFireplace = false;
        boolean checkedWindow = false;

        while (true) {
            System.out.println("\nWhere do you want to investigate?");
            System.out.println("1. The Mahogany Desk");
            System.out.println("2. The Fireplace");
            System.out.println("3. The Balcony Window");
            System.out.println("4. Head to Court (Begin Trial)");
            System.out.print("> ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    if (!checkedDesk) {
                        System.out.println("\n[EXAMINE: MAHOGANY DESK]");
                        System.out.println("A heavy brass candlestick lies near the floor—the murder weapon.");
                        System.out.println("On the desk sits a shattered pocket watch stopped at 10:15 PM.");
                        courtRecord.add("Shattered Watch (Stopped at 10:15 PM)");
                        System.out.println(">> Added 'Shattered Watch' to the Court Record!");
                        checkedDesk = true;
                    } else {
                        System.out.println("\nYou already examined the desk and the watch.");
                    }
                    break;

                case "2":
                    if (!checkedFireplace) {
                        System.out.println("\n[EXAMINE: FIREPLACE]");
                        System.out.println("The fire is cold, but a half-burned envelope sits on the grate.");
                        System.out.println("You can make out the words: '...found out about your embezzlement, Butler...'");
                        courtRecord.add("Burned Letter (Mentions butler's embezzlement)");
                        System.out.println(">> Added 'Burned Letter' to the Court Record!");
                        checkedFireplace = true;
                    } else {
                        System.out.println("\nNothing else among the ashes.");
                    }
                    break;

                case "3":
                    if (!checkedWindow) {
                        System.out.println("\n[EXAMINE: BALCONY WINDOW]");
                        System.out.println("The glass doors are latched from the inside.");
                        System.out.println("However, the floor below the window is soaked with rainwater, and the curtains are drenched.");
                        courtRecord.add("Wet Floor & Curtains (Rain started at 10:45 PM)");
                        System.out.println(">> Added 'Wet Floor & Curtains' to the Court Record!");
                        checkedWindow = true;
                    } else {
                        System.out.println("\nJust the latched window and soaked curtains.");
                    }
                    break;

                case "4":
                    if (courtRecord.size() < 2) {
                        System.out.println("\nYou need more than just the autopsy report! Search the room first.");
                    } else {
                        System.out.println("\nThe bailiff calls you to the courtroom...");
                        pause();
                        return;
                    }
                    break;

                default:
                    System.out.println("\nInvalid choice. Enter 1, 2, 3, or 4.");
            }
        }
    }

    // ==========================================
    // PHASE 2: COURTROOM CROSS-EXAMINATION
    // ==========================================
    private static void trialPhase() {
        printHeader("PHASE 2: COURTROOM - CROSS-EXAMINATION");
        System.out.println("Prosecutor Fournier: 'The prosecution calls the estate butler, Mr. Whitaker, to the stand.'");
        System.out.println("Judge: 'Mr. Whitaker, please tell the court what you witnessed last night.'");
        pause();

        String[] testimony = {
            "1. 'I brought Lady Caron her evening tea at 10:00 PM sharp.'",
            "2. 'At 10:15 PM, I heard a loud crash from the hallway and rushed inside.'",
            "3. 'I saw Louis standing over the body holding the bloody candlestick!'",
            "4. 'He panicked, bolted out the open balcony doors, and vanished into the night!Leaving his poor mother to bleed out and die...'"
        };

        int currentStatement = 0;

        while (credibility > 0) {
            System.out.println("\n--------------------------------------------------");
            System.out.println("CREDIBILITY: " + "★ ".repeat(credibility));
            System.out.println("WHITAKER'S TESTIMONY:");
            System.out.println(testimony[currentStatement]);
            System.out.println("--------------------------------------------------");
            System.out.println("Options: [N] Next statement | [P] Press witness | [O] Objection! (Present Evidence)");
            System.out.print("> ");

            String action = scanner.nextLine().trim().toUpperCase();

            if (action.equals("N")) {
                currentStatement = (currentStatement + 1) % testimony.length;
            } else if (action.equals("P")) {
                pressWitness(currentStatement);
            } else if (action.equals("O")) {
                if (presentEvidence(currentStatement)) {
                    winGame();
                    return;
                }
            } else {
                System.out.println("Invalid input. Type N, P, or O.");
            }
        }

        loseGame();
    }

    private static void pressWitness(int statementIndex) {
        System.out.println("\n>> HOLD IT! <<");
        switch (statementIndex) {
            case 0:
                System.out.println(name + ": 'Was Lady Caron alone when you served the tea?'");
                System.out.println("Whitaker: 'Yes, completely alone. She seemed apprehensive about something. I believe she was figuring out the details of Louis's tuition.'");
                break;
            case 1:
                System.out.println(name + ": 'Are you certain about the time?'");
                System.out.println("Whitaker: 'Certain indeed! The grandfather clock in the hall chimed the quarter-hour.'");
                break;
            case 2:
                System.out.println((name + ": 'Couldn't someone else have dropped the weapon before he arrived?'");
                System.out.println("Whitaker: 'Impossible! The room was sealed tight until I opened the door!'");
                break;
            case 3:
                System.out.println((name + ": 'Wait—she ran out the balcony doors? Did you close them afterward?'");
                System.out.println("Whitaker: 'No! I rushed straight to the phone to call the police. Nobody touched those doors!'");
                break;
        }
        pause();
    }

    private static boolean presentEvidence(int statementIndex) {
        System.out.println("\nSelect the evidence that contradicts this statement:");
        for (int i = 0; i < courtRecord.size(); i++) {
            System.out.println((i + 1) + ". " + courtRecord.get(i));
        }
        System.out.println("0. Cancel");
        System.out.print("> ");

        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return false;
        }

        if (choice == 0 || choice > courtRecord.size()) {
            return false;
        }

        String selectedEvidence = courtRecord.get(choice - 1);
        System.out.println("\n>> OBJECTION! <<");

        // Winning condition: Statement 4 (index 3) + Wet Floor & Curtains
        if (statementIndex == 3 && selectedEvidence.startsWith("Wet Floor & Curtains")) {
            System.out.println("You point dramatically across the courtroom!");
            System.out.println((name + ": 'Your testimony has a fatal flaw, Mr. Whitaker!'");
            System.out.println((name + ": 'You claim Louis fled through the balcony doors at 10:15 PM—and that nobody touched them afterward!'");
            System.out.println((name + ": 'Yet the rain didn't start until 10:45 PM, and the floor inside is soaked! Someone closed those doors AFTER the rain began!'");
            System.out.println((name + ": 'Louis was already in police custody by 10:30 PM. Only YOU were left in the house to lock the balcony—after staging the scene!'");
            pause();
            return true;
        } else {
            System.out.println("Fournier: 'Tsk, tsk. Is that the best logic you can muster?'");
            System.out.println("Judge: 'That evidence does not disprove the witness's claim. Penalty!'");
            credibility--;
            System.out.println(">> You lost credibility! <<");
            pause();
            return false;
        }
    }

    private static void winGame() {
        printHeader("CASE CLOSED - NOT GUILTY");
        System.out.println("Whitaker: 'N-No! He was going to turn me in for stealing from the estate! I had no choice!'");
        System.out.println("Judge: 'Bailiff, arrest the witness! The defendant, Louis, is declared NOT GUILTY!'");
        System.out.println("\nAnother impossible case turned around!");
    }

    private static void loseGame() {
        printHeader("GAME OVER - GUILTY");
        System.out.println("Judge: 'The defense has run out of arguments. This court finds Louis... GUILTY.'");
        System.out.println("\nThe true killer walks free...");
    }

    private static void printHeader(String title) {
        System.out.println("\n==================================================");
        System.out.println("  " + title);
        System.out.println("==================================================");
    }

    private static void pause() {
        System.out.println("\n[Press Enter to continue...]");
        scanner.nextLine();
    }
}
