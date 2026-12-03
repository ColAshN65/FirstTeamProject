//АВТОР: Страшников Денис

package tests;

import java.time.LocalDate;
import shared.entites.Car;
import tests.framework.TestRunner;

public class CarTest {

    public static void runAll() {
        TestRunner.run("Car: constructor stores all fields", () -> {
            LocalDate date = LocalDate.of(2020, 5, 15);
            Car c = new Car(150, "Toyota", date);
            TestRunner.assertEquals(150, c.getEnginePower(), "enginePower");
            TestRunner.assertEquals("Toyota", c.getModel(), "model");
            TestRunner.assertEquals(date, c.getReleaseDate(), "releaseDate");
        });
    }
}