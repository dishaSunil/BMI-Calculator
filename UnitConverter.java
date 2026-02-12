
public class UnitConverter {

    public static double poundsToKg(double pounds) {
        return pounds * 0.453592;
    }

    public static double cmToMeters(double cm) {
        return cm / 100;
    }

    public static double feetInchesToMeters(int feet, int inches) {
        double totalInches = (feet * 12) + inches;
        return totalInches * 0.0254;
    }
}
