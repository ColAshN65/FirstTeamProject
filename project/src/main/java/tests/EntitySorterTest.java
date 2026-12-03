//АВТОР: Страшников Денис

package tests;

import tests.framework.TestRunner;

public class EntitySorterTest {

    private static final String SORTER = "model.abstractions.EntitySorter";
    private static final String COLLECTION = "shared.entites.abstractions.EntityCollection";

    public static void runAll() {
        TestRunner.runSkippable("EntitySorter: class exists", SORTER, () -> {
            try {
                Class<?> sorter = Class.forName(SORTER);
                Class<?> collection = Class.forName(COLLECTION);
                sorter.getMethod("sortEntities", collection);
                TestRunner.assertTrue(true, "sortEntities(EntityCollection) exists");
            } catch (ReflectiveOperationException e) {
                throw new AssertionError("reflection failed: " + e.getCause(), e);
            }
        });

        TestRunner.runSkippable("EntitySorter: has comparator field", SORTER, () -> {
            try {
                Class<?> sorter = Class.forName(SORTER);
                TestRunner.assertTrue(sorter.getDeclaredField("comparator") != null, "comparator field exists");
            } catch (ReflectiveOperationException e) {
                throw new AssertionError("reflection failed: " + e.getCause(), e);
            }
        });
    }
}