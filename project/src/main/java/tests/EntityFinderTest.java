//АВТОР: Страшников Денис

package tests;

import tests.framework.TestRunner;

public class EntityFinderTest {

    private static final String FINDER = "model.abstractions.EntityFinder";
    private static final String COLLECTION = "shared.entites.abstractions.EntityCollection";
    private static final String ENTITY = "shared.entites.abstractions.Entity";

    public static void runAll() {
        TestRunner.runSkippable("EntityFinder: exists with findEntity()", FINDER, () -> {
            try {
                Class<?> finder = Class.forName(FINDER);
                Class<?> collection = Class.forName(COLLECTION);
                Class<?> entity = Class.forName(ENTITY);
                finder.getMethod("findEntity", collection, entity);
                TestRunner.assertTrue(true, "findEntity(EntityCollection, Entity) exists");
            } catch (ReflectiveOperationException e) {
                throw new AssertionError("reflection failed: " + e.getCause(), e);
            }
        });
    }
}