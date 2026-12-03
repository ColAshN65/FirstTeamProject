//АВТОР: Страшников Денис

package tests;

import shared.entites.Bus;
import tests.framework.TestRunner;

public class BusTest {

    public static void runAll() {
        TestRunner.run("Bus: constructor stores all fields", () -> {
            Bus b = new Bus(42, "LiAZ", 100_000);
            TestRunner.assertEquals(42, b.getNumber(), "number");
            TestRunner.assertEquals("LiAZ", b.getModel(), "model");
            TestRunner.assertEquals(100_000, b.getMileage(), "mileage");
        });
    }
}