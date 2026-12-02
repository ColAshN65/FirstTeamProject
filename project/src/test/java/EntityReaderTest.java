package test;

import controller.abstractions.EntityReader;
import test.framework.TestRunner;

public class EntityReaderTest {

    public static void runAll() {
        TestRunner.run("EntityReader: is interface", () -> {
            TestRunner.assertTrue(EntityReader.class.isInterface(), "EntityReader is interface");
        });

        TestRunner.run("EntityReader: has readEntities()", () -> {
            try {
                EntityReader.class.getMethod("readEntities");
                TestRunner.assertTrue(true, "readEntities exists");
            } catch (NoSuchMethodException e) {
                throw new AssertionError("readEntities() missing");
            }
        });
    }
}