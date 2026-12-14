import java.util.TreeSet;
import java.util.Comparator;
class AmtReverse implements Comparator<Transaction>{
	public int compare(Transaction t1, Transaction t2){
		return t2.amount.compareTo(t1.amount);
	}
}
class FromNatural implements Comparator<Transaction>{
	public int compare(Transaction t1, Transaction t2){
		return t1.from.compareTo(t2.from);
	}
}
class CustomSet{
	public static void main(String[] arr){
		AmtReverse rev = new AmtReverse();
		//TreeSet<Transaction> canara = new TreeSet(rev);
		TreeSet<Transaction> canara = new TreeSet(new FromNatural());
		Transaction t1 = new Transaction();t1.id=876567;t1.amount=780.5;t1.from=9876545678L;t1.to=76545678765L;
		Transaction t2 = new Transaction();t2.id=232323;t2.amount=12346.7;t2.from=8787878L;t2.to=76324732L;
		Transaction t3 = new Transaction();t3.id=9899;t3.amount=670.4;t3.from=67874844L;t3.to=678764334L;
		Transaction t4 = new Transaction();t4.id=98384;t4.amount=3289.5;t4.from=123434545L;t4.to=56787678555L;		
		canara.add(t1);canara.add(t2);
		canara.add(t3);canara.add(t4);
		System.out.println(canara);
	}
}