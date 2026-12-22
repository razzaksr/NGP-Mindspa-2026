enum OrderStatus{
	CONFIRMED("Order has been confirmed"),
	SHIPPED("Order has been shipped by seller"),
	DELIVERY("Order has been out for delivery"),
	CANCEL("Order has been cancelled");
	// data member
	private final String desc;
	// constructor
	OrderStatus(String des) { this.desc = des; }
	public String getDesc(){return desc;}
}
public class DemoEnum{
	public static void main(String[] arr){
		OrderStatus status1 = OrderStatus.CONFIRMED;
		System.out.println(status1.getDesc());
		System.out.println("Every status");
		for(OrderStatus each:OrderStatus.values()) System.out.println(each.getDesc());
	}
}