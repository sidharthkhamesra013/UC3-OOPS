public class OOPS {

    /**
     * Builds the "OOPS" visual pattern using string concatenation.
     * This approach creates multiple temporary string objects due to immutability,
     * leading to performance issues and increased memory footprint.
     */
    public static String buildPatternWithConcatenation() {
        String line1 = "O" + " " + "O" + " " + "O" + " " + "P";
        String line2 = "O" + " " + "O" + " " + "O" + " " + "P";
        String line3 = "O" + " " + "O" + " " + "O" + " " + "P";
        String line4 = "S" + " " + "S" + " " + "S" + " " + "S";
        return line1 + "\n" + line2 + "\n" + line3 + "\n" + line4;
    }

    /**
     * Builds the "OOPS" visual pattern using String.join() method.
     * This optimized approach reduces temporary object creation,
     * improving memory efficiency and performance while maintaining the same output.
     */
    public static String buildPatternWithJoin() {
        String line1 = String.join(" ", "O", "O", "O", "P");
        String line2 = String.join(" ", "O", "O", "O", "P");
        String line3 = String.join(" ", "O", "O", "O", "P");
        String line4 = String.join(" ", "S", "S", "S", "S");
        return String.join("\n", line1, line2, line3, line4);
    }

    public static void main(String[] args) {
        System.out.println("OOPS Banner using optimized String.join():");
        System.out.println(buildPatternWithJoin());
    }
}