//АВТОР: Страшников Денис

package tests;

import shared.entites.User;
import tests.framework.TestRunner;

public class UserTest {

    public static void runAll() {
        TestRunner.run("User: getName", () -> {
            User u = new User("Alice", "pass123", "a@b.com", 25);
            TestRunner.assertEquals("Alice", u.getName(), "getName");
        });

        TestRunner.run("User: getPassword", () -> {
            User u = new User("Alice", "pass123", "a@b.com", 25);
            TestRunner.assertEquals("pass123", u.getPassword(), "getPassword");
        });

        TestRunner.run("User: getEmail", () -> {
            User u = new User("Alice", "pass123", "a@b.com", 25);
            TestRunner.assertEquals("a@b.com", u.getEmail(), "getEmail");
        });

        TestRunner.run("User: getAge", () -> {
            User u = new User("Alice", "pass123", "a@b.com", 25);
            TestRunner.assertEquals(25, u.getAge(), "getAge");
        });

        TestRunner.run("User: constructor stores all fields", () -> {
            User u = new User("Bob", "qwerty", "bob@mail.ru", 30);
            TestRunner.assertEquals("Bob", u.getName(), "name");
            TestRunner.assertEquals("qwerty", u.getPassword(), "password");
            TestRunner.assertEquals("bob@mail.ru", u.getEmail(), "email");
            TestRunner.assertEquals(30, u.getAge(), "age");
        });
    }
}