import java.util.List;

public class Part1 {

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
        boolean isIncreasing = true;
        boolean isDecreasing = true;

        for (int i = 1; i < currentRecord.size(); i++) {
            if (currentRecord.get(i) > currentRecord.get(i - 1)) {
                isDecreasing = false;
            } else if (currentRecord.get(i) < currentRecord.get(i - 1)) {
                isIncreasing = false;
            }
        }

        if (!isIncreasing && !isDecreasing) {
            return false;
        }

        for (int i = 0; i < currentRecord.size() - 1; i++) {
            int diff = Math.abs(currentRecord.get(i) - currentRecord.get(i + 1));
            if (diff < 1 || diff > 3) {
                return false;
            }
        }
        
        return true;
    }

    public static void main(String[] args) throws Exception {
        List<List<Integer>> testData = Utils.generateListFromFile();
        int safeReports = Part1.countSafeReports(testData);
        System.out.println("Number of safe reports: " + safeReports);
    }
}
