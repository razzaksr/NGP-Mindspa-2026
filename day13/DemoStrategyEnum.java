interface Contract { double calculate(double alpha, double beta); }
class ConstructionContract implements Contract{
	public double calculate(double sqft, double perFeet) { return sqft*perFeet; }
}
class InterriorContract implements Contract{
	public double calculate(double wallArea, double coverage) { return wallArea*coverage; }
}
enum CalculationType{
	BUILDING(new ConstructionContract()),
	INTERRIOR(new InterriorContract());
	private final Contract cont;
	CalculationType(Contract temp){cont=temp;}
	public double calculate(double alpha,double beta){
		return cont.calculate(alpha,beta);
	}
}
public class DemoStrategyEnum{
	public static void main(String[] arr){
		CalculationType type = CalculationType.BUILDING;
		System.out.println(type.calculate(620.5,1950));
		type = CalculationType.INTERRIOR;
		System.out.println(type.calculate(156,(620.5/30)));
	}
}