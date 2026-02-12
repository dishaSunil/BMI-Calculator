import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

public  class BMIInputTest {

    private String runProgramWithInput(String input) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setIn(in);
        System.setOut(new PrintStream(out));

        // Create object and call input()
        BMIInput bmi = new BMIInput();
        bmi.input();

        // Restore originals
        System.setIn(originalIn);
        System.setOut(originalOut);

        return out.toString();
    }

    @Test
    void testValidKgAndCmInput() {
        String input = "1\n70\n1\n170\n";
        String output = runProgramWithInput(input);

        assertTrue(output.contains("Weight: 70.0 kg"));
        assertTrue(output.contains("Height: 170.0 cm"));
    }

    @Test
    void testValidLbAndFtInput() {
        String input = "2\n154\n2\n5.8\n";
        String output = runProgramWithInput(input);

        assertTrue(output.contains("Weight: 154.0 lb"));
        assertTrue(output.contains("Height: 5.8 ft"));
    }

    @Test
    void testInvalidWeightChoiceThenValid() {
        String input = "3\n1\n70\n1\n170\n";
        String output = runProgramWithInput(input);

        assertTrue(output.contains("Invalid choice"));
        assertTrue(output.contains("Weight: 70.0 kg"));
    }

    @Test
    void testNegativeWeightThenValid() {
        String input = "1\n-70\n70\n1\n170\n";
        String output = runProgramWithInput(input);

        assertTrue(output.contains("Weight must be greater than 0"));
    }
}
