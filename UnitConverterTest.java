import org.junit.*;

public class UnitConverterTest {
     UnitConverter converter = new UnitConverter();
    @Test
    public void testPoundsToKg() {
        Assert.assertEquals(0.453592, UnitConverter.poundsToKg(1), 0.000001);
        Assert.assertEquals(4.53592, UnitConverter.poundsToKg(10), 0.000001);
    }
    @Test
    public void testcmToMeters() {
        Assert.assertEquals(0.1, UnitConverter.cmToMeters(10), 0.000001);
    }
    @Test
    public void feetInchesToMetersToMeters() {
        Assert.assertEquals(1.8288, UnitConverter.feetInchesToMeters(6, 0), 0.000001);
    }
}

