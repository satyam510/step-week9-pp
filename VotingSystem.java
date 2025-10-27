public class VotingSystem {
    public void processVote(String voterId, String candidate) {
        class VoteValidator {
            public boolean validate(String id) {
                return id != null && id.startsWith("VOTER") && id.length() == 9;
            }
        }

        VoteValidator validator = new VoteValidator();

        if (validator.validate(voterId)) {
            System.out.println("Vote accepted for candidate: " + candidate);
        } else {
            System.out.println("Invalid voter ID: " + voterId);
        }
    }

    public static void main(String[] args) {
        VotingSystem system = new VotingSystem();
        system.processVote("VOTER123", "Alice");
        system.processVote("12345", "Bob");
        system.processVote("VOTER999", "Charlie");
    }
}
