import java.util.Scanner;
class DemoBlocks{
	public static void calculateBmi(double wt, double ht){
		ht/=100;// cm to m
		double bmi = wt/(ht*ht);
		System.out.println(bmi);
		String classy = getClassification(bmi);
		System.out.println(classy);
	}
	public static String getClassification(double bmi){
		return (bmi<18)?"Underweight":(bmi>=18&&bmi<=24)?"Normal":(bmi>24&&bmi<=26)?"Overweight":(bmi>26&&bmi<=30)?"Obesity I":(bmi>30)?"Obesity II":"";
	}
	public static void main(String[] arr){
		Scanner get = new Scanner(System.in);;
		double weight=0, height=0;
		System.out.println("Tell us your height and weight");
		height = get.nextDouble();
		weight=get.nextDouble();
		DemoBlocks.calculateBmi(weight,height);
	}
}