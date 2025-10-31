import java.util.Scanner;

public class votingSystem {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        int userVote;

        String[] candidates = {"Rosa", "Bob", "Dilphy"};
        int[] votes = new int[candidates.length];


        System.out.println("Voting System");
        System.out.println("Who would you vote for?");

        for(int i = 0; i < candidates.length; i++){
            System.out.println((i + 1) + ". " + candidates[i]);
        }

        System.out.println("0 to exit.");

        while (true){

            System.out.print("Enter your vote (1-" + candidates.length + "): ");
            userVote = scanner.nextInt();

            if (userVote == 0) break;

            if(userVote >= 1 && userVote <= candidates.length){
                votes[userVote - 1]++;
            }
            else System.out.println("Invalid vote");

        }

        System.out.println("\nWinner summary:");
        
        for(int i = 0; i < votes.length; i++){
            System.out.printf("Candidate %s with %d votes\n", candidates[i], votes[i] );
        }

        int highestVote = votes[0];
        String winningCandidate = candidates[0];
        for(int i = 0; i < votes.length; i++){
            if(votes[i] > highestVote){
                highestVote = votes[i];
                winningCandidate = candidates[i];
            }
        }

        System.out.printf("\nThe winner of this election is %s with a total of %d votes", winningCandidate, highestVote);
        


        scanner.close();

    }
}
