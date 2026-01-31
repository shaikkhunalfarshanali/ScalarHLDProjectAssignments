public class AdderTest {
    public void testAdder() {
        Adder adder = new Adder();
        int result = adder.adder(2, 3);
        if (result != 5) {
            throw new AssertionError("Expected 5 but got " + result);
        }
    }
}