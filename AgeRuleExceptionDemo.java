public class AgeRuleExceptionDemo {
    public static void main(String[] args) {
        int applicantAge = 16;

        try {
            if (applicantAge < 18) {
                throw new IllegalArgumentException(
                    "The minimum required age is 18."
                );
            }
            System.out.println("The applicant meets the age requirement.");
        } catch (IllegalArgumentException error) {
            System.out.println("Validation failed: " + error.getMessage());
        }
    }
}
