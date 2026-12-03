//АВТОР: Страшников Денис

package tests;

import tests.framework.TestRunner;

public class AllTests {

    public static void main(String[] args) {
        UserTest.runAll();
        CarTest.runAll();
        BusTest.runAll();
        EntityTest.runAll();
        EntityCollectionTest.runAll();
        EntityReaderTest.runAll();
        EntitySorterTest.runAll();
        EntityBuilderTest.runAll();
        EntityFinderTest.runAll();

        TestRunner.summary();
        if (TestRunner.getFailedCount() > 0) {
            System.exit(1);
        }
    }
}