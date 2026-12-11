class ToLowerByChar{
public static void main(String[] ar) {
	String s="Hello";
        //String result = "";
        for(int index=0;index<s.length();index++){
            char og = s.charAt(index);
            if(og>=65&&og<=90){
                char temp=(char)(og+32);
		System.out.println(og+" "+temp);
                s=s.replace(String.valueOf(og),String.valueOf(temp));
            }
            //result+=String.valueOf(temp);
        }
        //return result;
	System.out.println(s);
    }
}


/*

public String toLowerCase(String s) {
        //String result = "";
        for(int index=0;index<s.length();index++){
            char og = s.charAt(index);
            if(og>=65&&og<=90){
                char temp=(char)(og+32);
                s=s.replace(String.valueOf(og),String.valueOf(temp));
            }
            //result+=String.valueOf(temp);
        }
        //return result;
        return s;
    }


*/