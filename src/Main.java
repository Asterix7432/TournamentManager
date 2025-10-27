
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TournamentManager manager = new TournamentManager();

        while (true) {
            System.out.println("\n--- Sports Tournament Manager ---");
            System.out.println("1. Add Tournament");
            System.out.println("2. Edit Tournament");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 : {
                    System.out.print("Enter tournament name: ");
                    String tname = sc.nextLine();
                    System.out.print("Enter sport (Cricket/Football): ");
                    String sport = sc.nextLine();
                    manager.createTournament(tname, sport);
                    break;
                }

                case 2 : {
                    List<Tournament> tournaments = manager.getAllTournaments();
                    if (tournaments.isEmpty()) {
                        System.out.println("No tournaments found!");
                        break;
                    }
                    System.out.println("\n--- Existing Tournaments ---");
                    for (Tournament t : tournaments) {
                        System.out.printf("%d. %s (%s)%n", t.getId(), t.getName(), t.getSport());
                    }
                    System.out.print("Enter tournament ID to edit: ");
                    int tid = sc.nextInt();
                    sc.nextLine();

                    Tournament selected = tournaments.stream()
                            .filter(t -> t.getId() == tid)
                            .findFirst()
                            .orElse(null);
                    if (selected == null) {
                        System.out.println("Invalid tournament ID!");
                        break;
                    }

                    while (true) {
                        System.out.println("\n--- " + selected.getName() + " (" + selected.getSport() + ") ---");
                        System.out.println("1. Add Team");
                        System.out.println("2. List Teams");
                        System.out.println("3. Update Team Result");
                        System.out.println("4. Display Points Table");
                        System.out.println("5. Back to Main Menu");
                        System.out.print("Enter choice: ");
                        int c2 = sc.nextInt();
                        sc.nextLine();

                        switch (c2) {
                            case 1 : {
                                System.out.print("Enter team name: ");
                                String name = sc.nextLine();
                                manager.addTeam(name, tid);
                                break;
                            }
                            case 2 : {
                                manager.listTeams(tid);
                                break;
                            }
                            case 3 : {
                                System.out.print("Enter team name to update: ");
                                String tname = sc.nextLine();
                                System.out.print("Total matches played: ");
                                int matches = sc.nextInt();
                                System.out.print("Wins: ");
                                int wins = sc.nextInt();
                                System.out.print("Draws: ");
                                int draws = sc.nextInt();
                                System.out.print("Defeats: ");
                                int defeats = sc.nextInt();
                                manager.updateTeamResult(tname, tid, matches, wins, draws, defeats);
                                break;
                            }
                            case 4 : {
                                manager.displayPointsTable(tid);
                                break;
                            }
                            case 5 : { 
                                System.out.println("Returning to main menu..."); 
                                break; 
                            }
                            default : System.out.println("Invalid option!");
                        }

                        if (c2 == 5) break;
                    }
                    break;
                }

                case 3 : {
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                }

                default : System.out.println("Invalid choice!");
            }
        }
    }
}