public class Main {
    public static void main(String[] args) {
        double PersonHeight = 1.87;
        double PersonWeight = 98;
        BmiService service = new BmiService();
        int bmi = service.calculate(PersonWeight, PersonHeight);
        System.out.println(bmi);
    }
}