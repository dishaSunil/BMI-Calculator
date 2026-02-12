import org.junit.*;


public class BMICalculatorTest {
    @Test
    public void cal(){
        BMICalculator v1=new BMICalculator();
        Assert.assertEquals(1,v1.calculateBMI(1, 1),0.1);
        Assert.assertEquals(0.187,v1.calculateBMI(52, 16.7),0.1);
        Assert.assertEquals(0.18,v1.calculateBMI(48, 16.3),0.1);
        Assert.assertEquals(0.24,v1.calculateBMI(60, 15.7),0.1);
    }
}
