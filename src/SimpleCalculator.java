public class SimpleCalculator {

    private static int total_calculations = 0;
    protected double last_result = 0;

    public String calculator_name = "General Greivous' Basic Calculator";

    public static void main(String[] args) {

        SimpleCalculator calc_1 = new SimpleCalculator();
        System.out.println(calc_1.calculator_name);
        System.out.println();
        System.out.println("Integer Data type operations: \n");
        int sum_1 = calc_1.add(9, 10);
        System.out.println("Sum(9,10): " + sum_1);
        calc_1.showLastResult();

        int sub_1 = calc_1.subtract(9,10);
        System.out.println("Subtract(9,10): " + sub_1);
        calc_1.showLastResult();

        System.out.println("Floating point operations: \n");

        double sum_2 = calc_1.add(9.5, 10.0);
        System.out.println("Sum(9.5,10.0): " + sum_2);
        calc_1.showLastResult();

        double sub_2 = calc_1.subtract(9.5,10.0);
        System.out.println("Subtract(9.5,10.0): " + sub_2);
        calc_1.showLastResult();

        double product_1 = calc_1.multiply(9.5,10);
        System.out.println("multiply(9.5,10): " + product_1);
        calc_1.showLastResult();

        double division_1 = calc_1.divide(15.5,5);
        System.out.println("divide(15.5,5): " + division_1);
        calc_1.showLastResult();

        SimpleCalculator.showTotalCalculations();
        calc_1.monthlyReset();
        calc_1.showLastResult();

    }

    public int add(int a, int b){
        int sum_result = a + b;
        last_result = sum_result;
        total_calculations++;
        return sum_result;
    }

    public double add(double a, double b){
        double sum_result = a + b;
        last_result = sum_result;
        total_calculations++;
        return sum_result;
    }

    protected int subtract(int a, int b){
        int sub_result = a - b;
        last_result = sub_result;
        total_calculations++;
        return sub_result;
    }

    protected double subtract(double a, double b){
        double sub_result = a - b;
        last_result = sub_result;
        total_calculations++;
        return sub_result;
    }

    private void resetCalculator(){
        last_result = 0;
    }

    public void monthlyReset(){
        resetCalculator();
    }

    public static void showTotalCalculations(){
        System.out.println("Total Calculations: "+ total_calculations);
    }

    public void showLastResult(){
        double last_result = 0;
        System.out.println("Instance Last Result: " + this.last_result + " | Local Last Result: " + last_result + "\n");
    }

    public double multiply(double a, double b){
        double prod_result = a * b;
        last_result = prod_result;
        total_calculations++;
        return prod_result;
    }

    public double divide(double a, double b){
        double div_result = a / b;
        last_result = div_result;
        total_calculations++;
        return div_result;
    }
}