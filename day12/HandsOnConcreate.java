interface Health{
	// concreate default, static, private; those can only called via template/factory pattern
	default double waterIntake(double each){
		return each*0.040;
	}
	static double stepsToWalk(double each){
		return each*100;
	}
	private double fibers(double each){
		return (each*24)/1000*14;
	}
}
public class HandsOnConcreate implements Health{
	public static void main(String[] arr){
		double myWeight = 58.60;
		Health con = new HandsOnConcreate();
		System.out.println("for "+myWeight+" required steps to walk "+Health.stepsToWalk(myWeight)+" water in take "+con.waterIntake(myWeight));
	}
}