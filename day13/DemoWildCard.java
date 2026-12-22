import java.util.List;
class  Alpha<T>{
	// unbound wildcard(?)
	static void view(List<?> items){
		items.stream().forEach(each->System.out.print(each+" "));  System.out.println();
	}
	// Upper bound: Producer Extends/ only accept subclasses(int,short,long,float,double) of Number>> Class<T extends Number>
	static double findSum(List<? extends Number> items){
		double sum = 0;
		for(Number each:items) sum+=each.doubleValue();
		return sum;
	}
	// Lowerbound Consumer Super	/ only accepts bases class(Number,Object) of Integer>> Class<T super Integer>
	static void range(List<? super Integer> items, int start, int end){
		System.out.println(items.subList(start,end));
	}
}
// PECS
public class DemoWildCard{
	public static void main(String[] arr){
		List<String> orgs = List.of("Capgemini","Wipro");Alpha.view(orgs);
		List<Double> ctcs = List.of(4.5,8.9,12.4); Alpha.view(ctcs);
		System.out.println(Alpha.findSum(ctcs));    System.out.println(Alpha.findSum(List.of(12,56,11)));
		Alpha.range(List.of(1,2,3,4,5,6,7,8,9),4,9);  Alpha.range(List.of("Razak",89,3,10,false),1,5);
	}
}