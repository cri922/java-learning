/*
 * EXERCISE: DayType
 * Location: 01-java-basics/control-flow
 *
 * Given an int variable "day" (1 = Monday, 2 = Tuesday, ... 7 = Sunday),
 * write a program that prints:
 *   - "Weekday"      for values 1 to 5
 *   - "Weekend"      for values 6 and 7
 *   - "Invalid day"  for any other value
 *
 * Requirements:
 *   1. Write the program TWICE in the same file (two separate blocks):
 *        a) with the CLASSIC switch (case ... : and break), grouping the
 *           cases on purpose using fall-through
 *           (e.g. case 1: case 2: ... break;);
 *        b) with the MODERN switch (case ... ->), grouping the cases
 *           with commas (e.g. case 1, 2 -> ...).
 */

public class DayType {
    public static void main(String[] args) {
        int day = 4;
        String message;

        switch (day) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                message = "Weekday";
                break;
            case 6:
            case 7:
                message = "Weekend";
                break;
            default:
                message = "Invalid day";
                break;
        }
        System.out.println(message);

        message = switch (day) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7 -> "Weekend";
            default -> "Invalid day";
        };
        System.out.println(message);
    }
}
