class FeaturesDemo{
	public static void main(String[] arr){
		TimeSheet t1 = new TimeSheet();
		t1.employee = "Viaks";t1.hours = 23;
		t1.exp=11;t1.skill="Web";
		t1.calculate();
		TimeSheet t2 = new TimeSheet("Balaji",3,12,"ai");
		t2.calculate();
	}
}
class TimeSheet{
	// decide role and time based salary
	String employee;int hours;
	int exp; String skill; double cost;
	// default constructor>> new TimeSheet();
	public TimeSheet(){
		employee="";hours=0;exp=0;skill="";cost=0;
	}
	// constructor overloading
	// parameterized >> use defined values initlaize while creating object itself
	public TimeSheet(String nm, int ep, int hrs,String sk){
		this.employee = nm;this.exp=ep;this.hours=hrs;this.skill =sk;
	}

	{
		System.out.println("Instance block");
	}

	// feature/ method
	// by default data in this method refers the current calling objects
	public void calculate(){
		int basic=0;
		if(this.exp>=5&&this.exp<=15)
			basic=500;
		else if(this.exp>15)
			basic=1000;
		else basic=200;
		this.cost = switch(skill){
			case "web","app" -> (basic+300)*this.hours;
			case "data","ai" -> (basic+500)*this.hours;
			default -> basic*this.hours;
		};
		System.out.println(this.cost);
	}
}