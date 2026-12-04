class AgeRequirementException extends Exception {
    AgeRequirementException(String details) {
        super(details);
    }
}

public class VotingAgeValidator {
    static void validate(int years) throws AgeRequirementException {
        if (years < 18) {
            throw new AgeRequirementException("A person must be at least 18 years old.");
        }

        System.out.println("Age requirement satisfied.");
    }

    public static void main(String[] args) {
        int applicantAge = 17;

        try {
            validate(applicantAge);
        } catch (AgeRequirementException problem) {
            System.out.println("Validation failed: " + problem.getMessage());
        }
    }
}
