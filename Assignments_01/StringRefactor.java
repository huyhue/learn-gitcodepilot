public class StringRefactor {

    // Simulating the user's workflow:
    
    // ==========================================
    // STEP 1: The original inefficient code
    // ==========================================
    /*
    public static String generateStringInefficiently() {
        String result = "";
        for (int i = 0; i < 100; i++) {
            // Inefficient string concatenation inside a loop using +
            result += "Value: " + i + "\n";
        }
        return result;
    }
    */

    // ==========================================
    // STEP 2 & 3: Prompted Copilot and accepted the refactored StringBuilder alternative
    // // prompt: refactor this to be more efficient using StringBuilder.
    // ==========================================
    public static String generateStringEfficiently() {
        // More efficient code utilizing StringBuilder to avoid creating multiple String objects in memory
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 100; i++) {
            sb.append("Value: ").append(i).append("\n");
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        // Execute the refactored code to verify it works
        String output = generateStringEfficiently();
        System.out.println("Generated string successfully using StringBuilder. Length is: " + output.length());
    }
}
