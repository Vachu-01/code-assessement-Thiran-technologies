import java.util.*;

public class Metro {
    public static void main(String[] args) {
        List<String> greenLine = Arrays.asList("A", "B", "C", "D", "E", "F", "G", "H");
        List<String> redLine = Arrays.asList("I", "J", "K", "L", "M", "N");

        Set<String> allStations = new LinkedHashSet<>();
        allStations.addAll(greenLine);
        allStations.addAll(redLine);

        System.out.print("Junction stations: ");
        for (String station : allStations) {
            System.out.print(station + " ");
        }

        System.out.println();

        String start = "A";
        String destination = "E";
        int startIndex = greenLine.indexOf(start);
        int destIndex = greenLine.indexOf(destination);

        int junctionsCount = destIndex - startIndex + 1;

        System.out.println("Number of junctions Krish should travel to reach Varun: " + junctionsCount);
    }
}