package com.pularsight;

import java.util.*;
import java.io.*;

public class BattleArena {

    static final String[][] ROSTER = {
            {"Goku",        "9001",    "100", "saiyan"},
            {"Gohan",       "8000",    "100", "saiyan"},
            {"Goten",       "6000",    "90",  "saiyan"},
            {"Trunks",      "6500",    "90",  "saiyan"},
            {"Vegeta",      "8800",    "100", "saiyan"},
            {"Broly",       "9200",    "150", "saiyan"},
            {"Bardock",     "7000",    "100", "saiyan"},
            {"Piccolo",     "7500",    "100", "namekian"},
            {"Cell",        "8700",    "120", "fighter"},
            {"Majin Buu",   "9200",    "130", "fighter"},
            {"Frieza",      "8500",    "100", "fighter"},
            {"Krillin",     "5000",    "80",  "fighter"},
            {"Master Roshi","4000",    "70",  "fighter"},
            {"Tien",        "5500",    "85",  "fighter"},
            {"Juiren",      "7200",    "110", "fighter"},
    };

    static Scanner scanner = new Scanner(System.in);
    static List<String> battleLog = new ArrayList<>();

    //Entry point called from Main--------------------------------------------------------------------------------------
    public static void launch() {
        System.out.println("\n=== DBZ Battle Arena ===");

        System.out.println("\n--- Build YOUR Team ---");
        String playerTeamName = promptTeamName("Enter your team name: ");
        List<Fighter> playerTeam = buildTeam(playerTeamName);

        System.out.println("\n--- Build ENEMY Team ---");
        String enemyTeamName = promptTeamName("Enter enemy team name: ");
        List<Fighter> enemyTeam = buildTeam(enemyTeamName);

        boolean running = true;
        while (running) {
            printMenu(playerTeamName, enemyTeamName);
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addFighterToTeam(playerTeam, playerTeamName, "saiyan");
                case "2" -> addFighterToTeam(playerTeam, playerTeamName, "namekian");
                case "3" -> viewTeams(playerTeamName, playerTeam, enemyTeamName, enemyTeam);
                case "4" -> calculateTotalPower(playerTeamName, playerTeam, enemyTeamName, enemyTeam);
                case "5" -> startBattle(playerTeamName, playerTeam, enemyTeamName, enemyTeam);
                case "6" -> saveBattleReport();
                case "0" -> { System.out.println("Goodbye!"); running = false; }
                default  -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    // Menu-------------------------------------------------------------------------------------------------------------
    static void printMenu(String p, String e) {
        System.out.println("\n=== DBZ Battle Arena ===");
        System.out.println("Teams: " + p + " vs " + e);
        System.out.println("1) Add Saiyan to " + p);
        System.out.println("2) Add Namekian to " + p);
        System.out.println("3) View Teams");
        System.out.println("4) Calculate Total Team Power");
        System.out.println("5) Start Battle");
        System.out.println("6) Save Battle Report");
        System.out.println("0) Exit");
        System.out.print("Choose: ");
    }

    //Team name (no empty names allowed)--------------------------------------------------------------------------------
    static String promptTeamName(String prompt) {
        String name = "";
        while (name.isBlank()) {
            System.out.print(prompt);
            name = scanner.nextLine().trim();
            if (name.isBlank()) System.out.println("Team name cannot be empty!");
        }
        return name;
    }

    // Build a 3-fighter team from the roster---------------------------------------------------------------------------
    static List<Fighter> buildTeam(String teamName) {
        List<Fighter> team = new ArrayList<>();
        System.out.println("Pick 3 fighters for " + teamName + " from the roster:");
        while (team.size() < 3) {
            printRoster();
            System.out.print("Pick fighter #" + (team.size() + 1) + " (enter number): ");
            int idx = parseIndex(scanner.nextLine().trim(), ROSTER.length);
            if (idx == -1) { System.out.println("Invalid choice."); continue; }
            Fighter f = makeFighter(ROSTER[idx]);
            team.add(f);
            System.out.println(f.getName() + " has been added to " + teamName + "!");
        }
        return team;
    }

    //Add a fighter mid-game (max 3)------------------------------------------------------------------------------------
    static void addFighterToTeam(List<Fighter> team, String teamName, String type) {
        if (team.size() >= 3) {
            System.out.println(teamName + " already has 3 fighters (max allowed).");
            return;
        }
        System.out.print("Enter fighter name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter power level: ");
        int power = parsePositiveInt(scanner.nextLine().trim());
        System.out.print("Enter health: ");
        int health = parsePositiveInt(scanner.nextLine().trim());

        Fighter f = switch (type) {
            case "saiyan"   -> new Saiyan(name, power, health);
            case "namekian" -> new Namekian(name, power, health);
            default         -> new Fighter(name, power, health) {
                @Override
                void specialAblily() {

                }
            };
        };

        team.add(f);
        System.out.println(f.getName() + " has been added to " + teamName + "!");
    }

    //View both teams---------------------------------------------------------------------------------------------------
    static void viewTeams(String pName, List<Fighter> pTeam,
                          String eName, List<Fighter> eTeam) {
        System.out.println("\n--- " + pName + " ---");
        if (pTeam.isEmpty()) System.out.println("  (no fighters)");
        for (Fighter f : pTeam) System.out.println("  " + f);

        System.out.println("--- " + eName + " ---");
        if (eTeam.isEmpty()) System.out.println("  (no fighters)");
        for (Fighter f : eTeam) System.out.println("  " + f);
    }

    //Total power comparison--------------------------------------------------------------------------------------------
    static void calculateTotalPower(String pName, List<Fighter> pTeam,
                                    String eName, List<Fighter> eTeam) {
        int pp = pTeam.stream().mapToInt(Fighter::getPowerLevel).sum();
        int ep = eTeam.stream().mapToInt(Fighter::getPowerLevel).sum();
        System.out.println(pName + " total power: " + pp);
        System.out.println(eName + " total power: " + ep);
    }

    // Battle engine----------------------------------------------------------------------------------------------------
    static void startBattle(String pName, List<Fighter> pTeam,
                            String eName, List<Fighter> eTeam) {
        if (pTeam.size() < 3 || eTeam.size() < 3) {
            System.out.println("Both teams need exactly 3 fighters before battling!");
            return;
        }

        battleLog.clear();
        log("=== BATTLE START: " + pName + " vs " + eName + " ===");

        List<Fighter> pAlive = new ArrayList<>(pTeam);
        List<Fighter> eAlive = new ArrayList<>(eTeam);

        // Round 1: all 6 fighters attack once (interleaved)
        log("\n--- Round 1: Opening Attacks ---");
        for (int i = 0; i < 3; i++) {
            if (i < pAlive.size() && i < eAlive.size()) {
                Fighter pf = pAlive.get(i);
                Fighter ef = eAlive.get(i);

                log(pf.getName() + " attacks " + ef.getName() + "!");
                pf.attack(ef);
                log(ef.getName() + " HP: " + ef.getHealth());

                log(ef.getName() + " attacks " + pf.getName() + "!");
                ef.attack(pf);
                log(pf.getName() + " HP: " + pf.getHealth());
            }
        }

        pAlive.removeIf(f -> !f.isAlive());
        eAlive.removeIf(f -> !f.isAlive());

        // Great Ape event
        log("\n🦍 THE GREAT APE APPEARS TO FIGHT ALL WHO DARES! 🦍");
        System.out.println("\n🦍 THE GREAT APE APPEARS TO FIGHT ALL WHO DARES! 🦍");

        Fighter greatApe = new Fighter("Great Ape", 4500, 235) {
            @Override
            void specialAblily() {

            }
        };

        if (!pAlive.isEmpty()) {
            Fighter victim = pAlive.remove(0);
            log("Great Ape crushes " + victim.getName() + " instantly!");
            System.out.println("Great Ape crushes " + victim.getName() + " instantly!");
        }
        if (!eAlive.isEmpty()) {
            Fighter victim = eAlive.remove(0);
            log("Great Ape crushes " + victim.getName() + " instantly!");
            System.out.println("Great Ape crushes " + victim.getName() + " instantly!");
        }

        // All survivors fight the Great Ape together
        log("\n--- All survivors must defeat the Great Ape! ---");
        List<Fighter> allSurvivors = new ArrayList<>();
        allSurvivors.addAll(pAlive);
        allSurvivors.addAll(eAlive);

        while (greatApe.isAlive() && !allSurvivors.isEmpty()) {
            for (Fighter f : allSurvivors) {
                if (greatApe.isAlive()) {
                    log(f.getName() + " attacks Great Ape!");
                    f.attack(greatApe);
                    log("Great Ape HP: " + greatApe.getHealth());
                }
            }
            if (greatApe.isAlive()) {
                for (Fighter f : new ArrayList<>(allSurvivors)) {
                    log("Great Ape attacks " + f.getName() + " for 45 damage!");
                    f.takeDamage(15);
                    log(f.getName() + " HP: " + f.getHealth());
                }
                allSurvivors.removeIf(f -> !f.isAlive());
            }
        }

        if (!greatApe.isAlive()) {
            log("\nThe Great Ape has been defeated!");
            System.out.println("\nThe Great Ape has been defeated!");
        } else {
            log("\nThe Great Ape wiped everyone out...");
            endBattle(pName, pAlive, eName, eAlive);
            return;
        }

        pAlive.removeIf(f -> !f.isAlive());
        eAlive.removeIf(f -> !f.isAlive());

        // Survivors transform before the final fight
        log("\n--- Survivors power up for the final round! ---");
        for (Fighter f : pAlive) transformIfAble(f);
        for (Fighter f : eAlive) transformIfAble(f);

        // Final showdown
        log("\n--- Final Showdown ---");
        while (!pAlive.isEmpty() && !eAlive.isEmpty()) {
            Fighter p = pAlive.get(0);
            Fighter e = eAlive.get(0);

            log(p.getName() + " vs " + e.getName());
            p.attack(e);
            log(e.getName() + " HP: " + e.getHealth());
            if (!e.isAlive()) { log(e.getName() + " is defeated!"); eAlive.remove(e); continue; }

            e.attack(p);
            log(p.getName() + " HP: " + p.getHealth());
            if (!p.isAlive()) { log(p.getName() + " is defeated!"); pAlive.remove(p); }
        }

        endBattle(pName, pAlive, eName, eAlive);
    }

    // Announce winner--------------------------------------------------------------------------------------------------
    static void endBattle(String pName, List<Fighter> pAlive,
                          String eName, List<Fighter> eAlive) {
        log("\n=== BATTLE OVER ===");
        if (!pAlive.isEmpty() && eAlive.isEmpty())       log(pName + " WINS!");
        else if (!eAlive.isEmpty() && pAlive.isEmpty())  log(eName + " WINS!");
        else                                              log("It's a draw!");
        System.out.println(battleLog.get(battleLog.size() - 1));
        System.out.println("Use option 6 to save the battle report.");
    }

    // transactions.txt-------------------------------------------------------------------------------------------------
    static void saveBattleReport() {
        if (battleLog.isEmpty()) {
            System.out.println("No battle has been fought yet.");
            return;
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter("transactions.txt", true))) {
            pw.println("\n========================================");
            pw.println("Battle Report — " + new Date());
            pw.println("========================================");
            for (String line : battleLog) pw.println(line);
            System.out.println("Battle report saved to transactions.txt!");
        } catch (IOException e) {
            System.out.println("Error saving report: " + e.getMessage());
        }
    }

    //Utility helpers---------------------------------------------------------------------------------------------------
    static void log(String msg) {
        System.out.println(msg);
        battleLog.add(msg);
    }

    static void transformIfAble(Fighter f) {
        if (f instanceof Saiyan s && !s.isTransformed()) {
            s.transform();
        } else if (f instanceof Namekian n) {
            n.regenerate();
        }
    }

    static void printRoster() {
        System.out.println("\n--- Playable Fighters ---");
        for (int i = 0; i < ROSTER.length; i++) {
            String[] r = ROSTER[i];
            System.out.printf("  %2d) %-14s | Power: %-10s | HP: %-4s | Type: %s%n",
                    i + 1, r[0], r[1], r[2], r[3]);
        }
    }

    static Fighter makeFighter(String[] row) {
        return switch (row[3]) {
            case "saiyan"   -> new Saiyan(row[0], Integer.parseInt(row[1]), Integer.parseInt(row[2]));
            case "namekian" -> new Namekian(row[0], Integer.parseInt(row[1]), Integer.parseInt(row[2]));
            default         -> new Fighter(row[0], Integer.parseInt(row[1]), Integer.parseInt(row[2])) {
                @Override
                void specialAblily() {
                    
                }
            };
        };
    }

    static int parseIndex(String input, int max) {
        try {
            int i = Integer.parseInt(input) - 1;
            return (i >= 0 && i < max) ? i : -1;
        } catch (NumberFormatException e) { return -1; }
    }

    static int parsePositiveInt(String input) {
        try { return Math.max(1, Integer.parseInt(input)); }
        catch (NumberFormatException e) { return 1; }
    }
}