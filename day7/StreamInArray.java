import java.util.Arrays;
class StreamInArray{
	public static void main(String[] term){
		String[] roles = {
			"backend developer",
			"app developer",
			"data analyst","ui developer","data engineer"
		};
	Arrays.stream(roles).map(data->
	data=data.replace("developer","engineer")
	).forEach(each->System.out.println(each));
		Arrays.stream(roles).forEach(
			val->System.out.println(val)
		);
	}
}