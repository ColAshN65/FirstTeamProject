package test;

import test.framework.TestRunner;

public class EntityBuilderTest {

    private static final String BUILDER = "shared.entites.abstractions.EntityBuilder";
    private static final String ENTITY = "shared.entites.abstractions.Entity";

    public static void runAll() {
        TestRunner.runSkippable("EntityBuilder: exists with build()", BUILDER, () -> {
            try {
                Class<?> builder = Class.forName(BUILDER);
                Class<?> entity = Class.forName(ENTITY);
                builder.getMethod("build");
                TestRunner.assertTrue(true, "build() exists");
            } catch (ReflectiveOperationException e) {
                throw new AssertionError("reflection failed: " + e.getCause(), e);
            }
        });
    }
}