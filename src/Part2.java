import java.util.ArrayList;
import java.util.List;

public class Part2 {
    /**
     * Counts the number of safe reports in the given matrix.
     * A report is considered safe if it is either strictly increasing or strictly decreasing,
     * or if it can be made safe by removing one element.
     *
     * @param matrix The matrix containing the reports.
     * @return The count of safe reports.
     */
    public static int countSafeReports(List<List<Integer>> matrix) {
        int safeRecordCount = 0;

        for (int i = 0; i < matrix.size(); i++) {
            if (isSafeReport(matrix, i)) {
                safeRecordCount++;
            }
        }

        return safeRecordCount;
    }

    private static boolean isSafeReport(List<List<Integer>> matrix, int row) {
        if (row < 0 || row >= matrix.size()) {
            return false;
        }

        List<Integer> currentRecord = matrix.get(row);

        // Helper to check if a record is safe
        java.util.function.Predicate<List<Integer>> isSafe = record -> {
            boolean isIncreasing = true;
            boolean isDecreasing = true;

            for (int i = 1; i < record.size(); i++) {
                if (record.get(i) > record.get(i - 1)) {
                    isDecreasing = false;
                } else if (record.get(i) < record.get(i - 1)) {
                    isIncreasing = false;
                }
            }

            if (!isIncreasing && !isDecreasing) {
                return false;
            }

            for (int i = 0; i < record.size() - 1; i++) {
                int diff = Math.abs(record.get(i) - record.get(i + 1));
                if (diff < 1 || diff > 3) {
                    return false;
                }
            }
            return true;
        };

        // Check if original record is safe
        if (isSafe.test(currentRecord)) {
            return true;
        }

        // Try removing each element and check if it becomes safe
        for (int i = 0; i < currentRecord.size(); i++) {
            List<Integer> modified = new ArrayList<>(currentRecord);
            modified.remove(i);
            if (modified.size() >= 2 && isSafe.test(modified)) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) throws Exception {
        List<List<Integer>> testData = Utils.generateListFromFile();
        int safeReports = Part2.countSafeReports(testData);
        System.out.println("Number of safe reports: " + safeReports);
    }
}
