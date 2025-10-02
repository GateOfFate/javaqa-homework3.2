//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class BmiService {
    public int calculate(int weightInKg, double heightInMeters) {
        double bmi = weightInKg / heightInMeters / heightInMeters;
        return (int) bmi;
    }
}