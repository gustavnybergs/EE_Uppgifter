public class Main {
    public static void main(String[] args) {
        // Test 1: Försök skapa ett Record (kommer INTE fungera i Java 8)
        // record Student(String name) {}

        // Test 2: Enhanced Switch (kommer INTE fungera i Java 8)
        int day = 3;

        // Detta fungerar i Java 8:
        String result;
        switch (day) {
            case 1:
                result = "Monday";
                break;
            case 2:
                result = "Tuesday";
                break;
            case 3:
                result = "Wednesday";
                break;
            default:
                result = "Unknown";
                break;
        }
        System.out.println(result);

        // Detta fungerar INTE i Java 8 (kommentera bort):
        /*
        String result2 = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            default -> "Unknown";
        };
        System.out.println(result2);
        */
    }
}