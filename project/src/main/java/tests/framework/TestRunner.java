//АВТОР: Страшников Денис

package tests.framework;

import java.util.ArrayList;
import java.util.List;

public final class TestRunner {

    private static int passed = 0;
    private static int failed = 0;
    private static int skipped = 0;
    private static final List<String> failures = new ArrayList<>();

    private TestRunner() {}

    public static void run(String testName, Runnable test) {
        try {
            test.run();
            passed++;
            System.out.println("[PASS] " + testName);
        } catch (AssertionError e) {
            failed++;
            failures.add(testName + " -> " + e.getMessage());
            System.out.println("[FAIL] " + testName + " -> " + e.getMessage());
        } catch (Exception e) {
            failed++;
            failures.add(testName + " -> unexpected " + e);
            System.out.println("[ERROR] " + testName + " -> " + e);
        }
    }

    public static void runSkippable(String testName, String requiredClass, Runnable test) {
        try {
            Class.forName(requiredClass);
        } catch (ClassNotFoundException e) {
            skipped++;
            System.out.println("[SKIP] " + testName + " (class " + requiredClass + " not found)");
            return;
        }
        run(testName, test);
    }

    public static void assertEquals(Object expected, Object actual, String msg) {
        if (expected == null && actual == null) return;
        if (expected == null || !expected.equals(actual)) {
            throw new AssertionError(msg + " | expected=" + expected + " actual=" + actual);
        }
    }

    public static void assertEquals(int expected, int actual, String msg) {
        if (expected != actual) {
            throw new AssertionError(msg + " | expected=" + expected + " actual=" + actual);
        }
    }

    public static void assertTrue(boolean cond, String msg) {
        if (!cond) throw new AssertionError(msg);
    }

    public static void assertFalse(boolean cond, String msg) {
        if (cond) throw new AssertionError(msg);
    }

    public static void assertNull(Object o, String msg) {
        if (o != null) throw new AssertionError(msg + " | expected null but was " + o);
    }

    public static void assertThrows(Class<? extends Throwable> expected, Runnable action, String msg) {
        try {
            action.run();
        } catch (Throwable t) {
            if (expected.isInstance(t)) return;
            throw new AssertionError(msg + " | expected " + expected.getSimpleName()
                    + " but got " + t.getClass().getSimpleName());
        }
        throw new AssertionError(msg + " | expected " + expected.getSimpleName() + " but nothing thrown");
    }

    public static void summary() {
        System.out.println("\n===== SUMMARY =====");
        System.out.println("Passed:  " + passed);
        System.out.println("Failed:  " + failed);
        System.out.println("Skipped: " + skipped);
        if (failed > 0) {
            System.out.println("Failures:");
            failures.forEach(f -> System.out.println("  - " + f));
        }
        System.out.println("===================");
    }

    public static int getFailedCount() {
        return failed;
    }
}