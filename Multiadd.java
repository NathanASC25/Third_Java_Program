public class Multiadd{
    public static void main(String[] args){
	double test1Num = Math.PI / 4;
        double test1 = specialAdd1(test1Num, test1Num);
        double test2 = specialAdd2(10, 20);
	double test3 = expSum(2);
	double test4 = expSum(specialAdd2(100, 100));
	System.out.printf("\nTest 1: %f\nTest 2: %f\n", test1, test2);
	System.out.printf("\nTest 3: %f\nTest 4: %f\n", test3, test4);
    }
    public static double multiadd(double a, double b, double c){
        return a * b + c;
    }
    public static double specialAdd1(double num1, double num2){
        return Math.sin(num1) + (Math.cos(num2) / 2);
    }
    public static double specialAdd2(double num1, double num2){
        return Math.log10(num1) + Math.log10(num2);
    }
    public static double expSum(double num){
        return num * Math.exp(-1 * num) + Math.sqrt(1 - Math.exp(-1 * num));
    }
}
