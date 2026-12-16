class DemoImmutable{
	public static void main(String[] ar){
		Bus bus1 = new Bus("tn54ae7890","sleeper",30);
		System.out.println(bus1.getCapacity()+" "+bus1.getCoachType());
	}
}

class CheckFinal extends Bus{
	public CheckFinal(String regno, String coachType, int capacity){
		super(regno,coachType,capacity);
	}
	public static void main(String[] ar){
		//CheckFinal check = new CheckFinal();
		//System.out.pritnln();
	}
}

final class Bus{
	private final String regno,coachType;
	private final int capacity;
	public Bus(String regno, String coachType, int capacity){
		this.regno=regno;this.coachType = coachType;
		this.capacity = capacity;
	}
	public String getRegno(){return regno;}
	public String getCoachType(){return coachType;}
	public int getCapacity(){return capacity;}
}