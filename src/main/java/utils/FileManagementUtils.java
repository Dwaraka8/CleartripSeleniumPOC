package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Comparator;

public class FileManagementUtils {

    public static void cleanAllureReports() throws IOException {

        Path results = Paths.get("allure-results");
        Path report = Paths.get("allure-report");

        deleteDirectory(results);
        deleteDirectory(report);
    }

    private static void deleteDirectory(Path path) throws IOException {

        if (Files.exists(path)) {
            Files.walk(path)
                    .sorted(Comparator.reverseOrder())
                    .map(Path::toFile)
                    .forEach(file -> file.delete());
        }
    }
}
