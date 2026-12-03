//АВТОР: Страшников Денис

package tests;

import java.lang.reflect.Method;

import tests.framework.TestRunner;

public class EvenOnlySortTest {

    private static final String SORTER = "strategy.EvenOnlySorter";

    public static void runAll() {
        TestRunner.runSkippable("EvenOnly: odd stay, even sorted", SORTER, () -> {
            try {
                Class<?> clazz = Class.forName(SORTER);
                Method sort = clazz.getMethod("sort", int[].class);
                int[] result = (int[]) sort.invoke(null, (Object) new int[]{4, 3, 2, 1, 6});
                TestRunner.assertEquals("[2, 3, 4, 1, 6]",
                        java.util.Arrays.toString(result), "even-only");
            } catch (ReflectiveOperationException e) {
                throw new AssertionError("reflection failed: " + e.getCause(), e);
            }
        });

        TestRunner.runSkippable("EvenOnly: all odd unchanged", SORTER, () -> {
            try {
                Class<?> clazz = Class.forName(SORTER);
                Method sort = clazz.getMethod("sort", int[].class);
                int[] result = (int[]) sort.invoke(null, (Object) new int[]{3, 1, 5});
                TestRunner.assertEquals("[3, 1, 5]",
                        java.util.Arrays.toString(result), "odd");
            } catch (ReflectiveOperationException e) {
                throw new AssertionError("reflection failed: " + e.getCause(), e);
            }
        });
    }
}