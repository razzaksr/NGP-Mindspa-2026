class LenLastWord{
public int lengthOfLastWord(String s) {
        String[] temp=s.split(" ");
        int size=temp.length;
        String last = temp[size-1];
        return last.length();
    }
public int lengthOfLastWord(String s) {
        int count=0;
        //int index = s.length()-1;
        // while(index>=0&&s.charAt(index)==' '){
        //     index--;
        // }
        s=s.trim();
        int index = s.length()-1;
        while(index>=0&&s.charAt(index)!=' '){
            count++;index--;
        }
        return count;
    }
}