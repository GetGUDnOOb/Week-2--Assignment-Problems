import java.util.*;

public class FileOrganizer {

    static class FileInfo {
        String originalName;
        String name;
        String extension;
        String category;
        String subcategory;
        String newName;
        boolean isValid;
        boolean isUnknown;

        FileInfo(String originalName, String name, String extension) {
            this.originalName = originalName;
            this.name = name;
            this.extension = extension;
            this.category = "Unknown";
            this.subcategory = "-";
            this.newName = "-";
            this.isValid = true;
            this.isUnknown = false;
        }
    }

    static final String[] DOCUMENTS = {"txt", "doc", "pdf"};
    static final String[] IMAGES = {"jpg", "jpeg", "png", "gif"};
    static final String[] CODE = {"java", "py", "cpp", "js"};
    static final String[] AUDIO = {"mp3", "wav"};

    static Map<String, Integer> categoryCount = new HashMap<>();
    static Set<String> usedNames = new HashSet<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<FileInfo> files = new ArrayList<>();

        System.out.println("Enter file names with extensions (end with a blank line):");

        while (true) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) break;

            FileInfo file = extractFileComponents(line);
            if (file != null) {
                categorizeFile(file);
                simulateContentAnalysis(file);
                generateNewName(file);
                files.add(file);
            }
        }

        displayReport(files);
        generateRenameCommands(files);
    }

    // b. Extract components manually
    public static FileInfo extractFileComponents(String fileName) {
        int dot = fileName.lastIndexOf('.');
        if (dot == -1 || dot == 0 || dot == fileName.length() - 1) {
            System.out.println("Invalid file name: " + fileName);
            return null;
        }

        String name = fileName.substring(0, dot);
        String extension = fileName.substring(dot + 1).toLowerCase();

        // Validate characters
        for (char ch : fileName.toCharArray()) {
            if (!(Character.isLetterOrDigit(ch) || ch == '.' || ch == '_' || ch == '-')) {
                System.out.println("Invalid characters in file name: " + fileName);
                return null;
            }
        }

        return new FileInfo(fileName, name, extension);
    }

    // c. Categorize file
    public static void categorizeFile(FileInfo file) {
        String ext = file.extension;

        if (Arrays.asList(DOCUMENTS).contains(ext)) {
            file.category = "Document";
        } else if (Arrays.asList(IMAGES).contains(ext)) {
            file.category = "Image";
        } else if (Arrays.asList(CODE).contains(ext)) {
            file.category = "Code";
        } else if (Arrays.asList(AUDIO).contains(ext)) {
            file.category = "Audio";
        } else {
            file.category = "Unknown";
            file.isUnknown = true;
        }

        categoryCount.put(file.category, categoryCount.getOrDefault(file.category, 0) + 1);
    }

    // e. Simulate content-based analysis
    public static void simulateContentAnalysis(FileInfo file) {
        String name = file.name.toLowerCase();

        if (file.category.equals("Document")) {
            if (name.contains("resume")) file.subcategory = "Resume";
            else if (name.contains("report")) file.subcategory = "Report";
            else if (name.contains("note")) file.subcategory = "Notes";
            else file.subcategory = "General Doc";
        } else if (file.category.equals("Code")) {
            if (name.contains("main") || name.contains("project")) file.subcategory = "Project";
            else file.subcategory = "Snippet";
        }
    }

    // d. Generate new name
    public static void generateNewName(FileInfo file) {
        StringBuilder newName = new StringBuilder();
        String base = file.category + "_" + file.subcategory.replace(" ", "") + "_" + getDate();
        String ext = file.extension;

        String finalName = base;
        int suffix = 1;
        while (usedNames.contains(finalName.toLowerCase())) {
            finalName = base + "_" + suffix;
            suffix++;
        }

        file.newName = finalName + "." + ext;
        usedNames.add(finalName.toLowerCase());
    }

    // Utility: Simulated current date string
    public static String getDate() {
        return "20250825";
    }

    // f. Display file organization report
    public static void displayReport(List<FileInfo> files) {
        System.out.println("\nFile Organization Report");
        System.out.println("=".repeat(80));
        System.out.printf("%-25s %-12s %-15s %-25s\n", "Original Name", "Category", "Subcategory", "New Name");
        System.out.println("-".repeat(80));

        for (FileInfo file : files) {
            System.out.printf("%-25s %-12s %-15s %-25s\n",
                    file.originalName,
                    file.category,
                    file.subcategory,
                    file.newName);
        }

        System.out.println("=".repeat(80));
        System.out.println("\nCategory Counts:");
        for (Map.Entry<String, Integer> entry : categoryCount.entrySet()) {
            System.out.printf("%-10s : %d\n", entry.getKey(), entry.getValue());
        }

        System.out.println("\nFiles needing attention:");
        for (FileInfo file : files) {
            if (file.isUnknown) {
                System.out.println("Unknown type: " + file.originalName);
            }
        }

        System.out.println("\nRecommendations:");
        System.out.println("- Standardize naming using category + subcategory + date.");
        System.out.println("- Review files with unknown types for manual classification.");
    }

    // g. Batch rename command generation
    public static void generateRenameCommands(List<FileInfo> files) {
        System.out.println("\nSimulated Rename Commands:");
        int improved = 0;
        for (FileInfo file : files) {
            if (!file.originalName.equals(file.newName)) {
                System.out.printf("RENAME \"%s\" => \"%s\"\n", file.originalName, file.newName);
                improved++;
            }
        }

        double improvement = (files.size() == 0) ? 0 : (100.0 * improved / files.size());
        System.out.printf("\nEstimated Naming Consistency Improvement: %.2f%%\n", improvement);
    }
}
