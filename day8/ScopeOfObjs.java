class ScopeOfObjs{
	public static void main(String[] ar){	
		Logistics log1 = new Logistics();
		log1.sender="Super Collections";
		log1.receiver = "Manikandan";
		log1.senderContact=8765456789L;log1.receiverContact=876545678L; log1.status = "shipped";log1.orderId=1012; 
		Logistics.orderId++;
		Logistics log2 = new Logistics();
		log2.sender="Aramya";
		log2.receiver = "Magilini";
		log2.senderContact=5678767L;log2.receiverContact=876545678L; log2.status = "out for delivery";
		log1=null;// defer the memory
		System.gc();// request garbage collector to invoke before main exit
		//System.out.println(log1.receiver+"'s order has "+log1.status);
		System.out.println(log2.receiver+"'s order has "+log2.status);
	}
}
class Logistics{
	static int orderId;
	String sender, receiver;
	long senderContact, receiverContact;
	String status;
}