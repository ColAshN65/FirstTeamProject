//АВТОР: Страшников Денис

package tests;

import shared.entites.abstractions.EntityCollection;
import tests.framework.TestRunner;

public class EntityCollectionTest {

    public static void runAll() {
        TestRunner.run("EntityCollection: is interface", () -> {
            TestRunner.assertTrue(EntityCollection.class.isInterface(), "EntityCollection is interface");
        });

        TestRunner.run("EntityCollection: has getEntites()", () -> {
            try {
                EntityCollection.class.getMethod("getEntites");
                TestRunner.assertTrue(true, "getEntites exists");
            } catch (NoSuchMethodException e) {
                throw new AssertionError("getEntites() missing");
            }
        });

        TestRunner.run("EntityCollection: has getEntityList()", () -> {
            try {
                EntityCollection.class.getMethod("getEntityList");
                TestRunner.assertTrue(true, "getEntityList exists");
            } catch (NoSuchMethodException e) {
                throw new AssertionError("getEntityList() missing");
            }
        });
    }
}