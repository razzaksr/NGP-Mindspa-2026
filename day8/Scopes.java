class Scopes{
	static{
		System.out.println("Patient3 would intialize now.....");
		Patient p3 = new Patient();
		//System.out.println(p3.bmi+" "+p3.name+" "+p3.treatement);
		Patient p1 = new Patient();// memory allocated
		//System.out.println(p1.bmi+" "+p1.name);
		Patient p2 = new Patient();
		//System.out.println(p2.name+" "+p2.treatement);
		System.out.println(p1);
		String response = p2.toString();// when assign object to the string 
		System.out.println(response);
		System.out.println(p3);
	}
	public static void main(String[] ar){
		
	}
	// p1 will be free by gc
}
class Patient{
	String name;
	double bmi;
	String treatement;
	
	// invokes whenever obj of Patient has been created	

	{
		name="Victor";bmi=24.5;treatement="Ortho";
	}

	public String toString(){
		return name+" with bmi "+bmi+" diagonising for "+treatement+"\n";
	}
}