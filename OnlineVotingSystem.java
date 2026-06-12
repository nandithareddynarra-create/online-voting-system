import java.util.*;

public class OnlineVotingSystem {

    static HashMap<String, Integer> candidates = new HashMap<>();
    static HashSet<String> voters = new HashSet<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        candidates.put("Alice", 0);
        candidates.put("Bob", 0);
        candidates.put("Charlie", 0);

        while (true) {
            System.out.println("\n===== ONLINE VOTING SYSTEM =====");
            System.out.println("1. Vote");
            System.out.println("2. View Results");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Voter ID: ");
                    String voterId = sc.nextLine();

                    if (voters.contains(voterId)) {
                        System.out.println("You have already voted!");
                        break;
                    }

                    System.out.println("\nCandidates:");
                    for (String candidate : candidates.keySet()) {
                        System.out.println(candidate);
                    }

                    System.out.print("Enter candidate name: ");
                    String vote = sc.nextLine();

                    if (candidates.containsKey(vote)) {
                        candidates.put(vote, candidates.get(vote) + 1);
                        voters.add(voterId);
                        System.out.println("Vote cast successfully!");
                    } else {
                        System.out.println("Invalid candidate!");
                    }
                    break;

                case 2:
                    System.out.println("\n===== RESULTS =====");
                    for (Map.Entry<String, Integer> entry : candidates.entrySet()) {
                        System.out.println(entry.getKey() + " : " + entry.getValue() + " votes");
                    }
                    break;

                case 3:
                    System.out.println("Thank you!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}