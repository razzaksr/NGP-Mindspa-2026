import java.util.Arrays;
// sealed, non-sealed or final modifiers classes alone can inherite sealed parent
// permits only specified derived class
sealed class Markup permits Browse{
	protected String[] games={"bgmi","gta 6","cod","gow","nfs","god hand","burn out","wwe 2k26","Free Fire"};
}
final class Browse extends Markup{
	public void viewAll(){ System.out.println(Arrays.toString(games)); }
}
non-sealed class Rating extends Markup{
	public void rate(){
		Arrays.sort(games,(g1,g2)->g2.compareTo(g1));
		System.out.println(Arrays.toString(games));
	}
}
public class DemoSealed{
	public static void main(String[] arr){
		Browse bro = new Browse(); bro.viewAll();
		Rating rating = new Rating();rating.rate();
	}
}