package test;

import shared.entites.User;
import test.framework.TestRunner;

public class EntityTest {

    public static void runAll() {
        TestRunner.run("Entity: compareTo currently throws (placeholder)", () -> {
            User a = new User("A", "p", "a@a.com", 20);
            User b = new User("B", "p", "b@b.com", 30);
            TestRunner.assertThrows(UnsupportedOperationException.class,
                () -> a.compareTo(b), "compareTo not implemented yet");
        });
    }
}