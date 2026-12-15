import JSONReader.JSONReader;
import JSONWriter.JSONWriter;
import ToPlay.Game;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TestRunner {
    private static int numberOfTestsPassed;

    public static void main(String[] args) throws Exception {
        // Create a temporary folder for the files used in the tests
        Path testDirectory = Files.createTempDirectory("digital-artifact-tests-");
        try {
            runTest("valid game statuses", TestRunner::validGameStatuses);
            runTest("invalid game statuses", TestRunner::invalidGameStatuses);
            runTest("game record retains supplied values", TestRunner::gameRecordStoresSuppliedValues);
            runTest("JSON round trip preserves special characters", () -> jsonRoundTrip(testDirectory));
            runTest("empty list writes and reads as an empty array", () -> emptyListRoundTrip(testDirectory));
            runTest("missing JSON file reports an IOException", () -> missingFile(testDirectory));
            System.out.println("Passed " + numberOfTestsPassed + " tests.");
        } finally {
            // Delete the temporary files used for testing
            try (var testFiles = Files.walk(testDirectory)) {
                testFiles.sorted((firstPath, secondPath) -> secondPath.compareTo(firstPath))
                        .forEach(filePath -> {
                            try {
                                Files.deleteIfExists(filePath);
                            } catch (IOException e) {
                                throw new RuntimeException("Unable to delete test file", e);
                            }
                        });
            }
        }
    }

    private static void validGameStatuses() {
        assertEquals(Game.CompletionState.unstarted, Game.createGameRecord("A", "PC", 1).state());
        assertEquals(Game.CompletionState.started, Game.createGameRecord("B", "PC", 2).state());
        assertEquals(Game.CompletionState.finished, Game.createGameRecord("C", "PC", 3).state());
        assertEquals(Game.CompletionState.completed, Game.createGameRecord("D", "PC", 4).state());
    }

    private static void invalidGameStatuses() {
        assertThrows(IllegalArgumentException.class, () -> Game.createGameRecord("A", "PC", 0));
        assertThrows(IllegalArgumentException.class, () -> Game.createGameRecord("A", "PC", 5));
    }

    private static void gameRecordStoresSuppliedValues() {
        LocalDateTime dateTime = LocalDateTime.of(2026, 12, 9, 13, 8);
        Game.GameRecord gameRecord = new Game.GameRecord("Zelda", "NES", Game.CompletionState.completed, dateTime);
        assertEquals("Zelda", gameRecord.name());
        assertEquals("NES", gameRecord.platform());
        assertEquals(Game.CompletionState.completed, gameRecord.state());
        assertEquals(dateTime, gameRecord.dateTime());
    }

    private static void jsonRoundTrip(Path testDirectory) throws Exception {
        Path outputFile = testDirectory.resolve("games.json");
        LocalDateTime dateTime = LocalDateTime.of(2026, 12, 9, 13, 8);
        ArrayList<Game.GameRecord> gameRecords = new ArrayList<>();
        // Add characters that need to be escaped when written to the JSON file
        gameRecords.add(new Game.GameRecord(
                "Zelda \"Ocarina\" \\ of Time",
                "Nintendo\nSwitch 2",
                Game.CompletionState.finished,
                dateTime));

        JSONWriter.writeGameToJSON(gameRecords, outputFile);
        List<Game.GameRecord> savedGames = JSONReader.readGames(outputFile);

        assertEquals(gameRecords, savedGames);
    }

    private static void emptyListRoundTrip(Path testDirectory) throws Exception {
        Path outputFile = testDirectory.resolve("empty.json");

        JSONWriter.writeGameToJSON(new ArrayList<>(), outputFile);

        assertEquals("[\n]", Files.readString(outputFile));
        assertTrue(JSONReader.readGames(outputFile).isEmpty(), "Expected an empty list");
    }

    private static void missingFile(Path testDirectory) {
        Path missingFilePath = testDirectory.resolve("missing.json");
        assertThrows(IOException.class, () -> JSONReader.readGames(missingFilePath));
    }

    private static void runTest(String testName, TestCase testCase) throws Exception {
        testCase.run();
        numberOfTestsPassed++;
        System.out.println("PASS: " + testName);
    }

    private static void assertEquals(Object expected, Object actual) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError("Expected <" + expected + "> but got <" + actual + ">");
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertThrows(Class<? extends Throwable> expectedType, TestCase action) {
        try {
            action.run();
        } catch (Throwable actual) {
            if (expectedType.isInstance(actual)) {
                return;
            }
            throw new AssertionError(
                    "Expected " + expectedType.getSimpleName() + " but got "
                            + actual.getClass().getSimpleName(),
                    actual);
        }
        throw new AssertionError("Expected " + expectedType.getSimpleName() + " to be thrown");
    }

    @FunctionalInterface
    private interface TestCase {
        void run() throws Exception;
    }
}
