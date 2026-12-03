//АВТОР: Страшников Денис

package tests;

import tests.framework.TestRunner;

public class EntityBuilderTest {

    public static void runAll() {
        TestRunner.runSkippable("UserBuilder: exists with build()",
                "controller.UserBuilder", () -> {
                    try {
                        Class<?> clazz = Class.forName("controller.UserBuilder");
                        clazz.getMethod("build");
                        TestRunner.assertTrue(true, "UserBuilder.build() exists");
                    } catch (ReflectiveOperationException e) {
                        throw new AssertionError("reflection failed: " + e.getCause(), e);
                    }
                });

        TestRunner.runSkippable("CarBuilder: exists with build()",
                "controller.CarBuilder", () -> {
                    try {
                        Class<?> clazz = Class.forName("controller.CarBuilder");
                        clazz.getMethod("build");
                        TestRunner.assertTrue(true, "CarBuilder.build() exists");
                    } catch (ReflectiveOperationException e) {
                        throw new AssertionError("reflection failed: " + e.getCause(), e);
                    }
                });

        TestRunner.runSkippable("BusBuilder: exists with build()",
                "controller.BusBuilder", () -> {
                    try {
                        Class<?> clazz = Class.forName("controller.BusBuilder");
                        clazz.getMethod("build");
                        TestRunner.assertTrue(true, "BusBuilder.build() exists");
                    } catch (ReflectiveOperationException e) {
                        throw new AssertionError("reflection failed: " + e.getCause(), e);
                    }
                });
    }
}