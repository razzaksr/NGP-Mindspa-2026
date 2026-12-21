class DemoObjects{
	public static void main(String[] arr){
		Laptop l1 = new Laptop();
		l1.model="Vostro 1014";l1.cost=32500.8;
		Laptop l2 = new Laptop(); l2.model="Vostro 1014";l2.cost=32500.8;
		System.out.println(l1.equals(l2));
		System.out.println(l1.hashCode()+" "+l2.hashCode());
	}
}
// Object is parent
class Laptop{
	String model;
	double cost;
	// override
	public boolean equals(Laptop other){
		if(this.model.equals(other.model)&&this.cost==other.cost)
			return true;
		else return false;
	}
}