class DecodeString {
    public String decodeString(String s) {
        Stack<Integer> nStack = new Stack();
        Stack<StringBuilder> aStack = new Stack();
        StringBuilder cur = new StringBuilder();
        int number = 0;
        char[] items = s.toCharArray();
        for(char ch:items){
            if(Character.isDigit(ch))
                number = number*10+(ch-'0');
            else if(ch=='['){
                nStack.push(number);
                aStack.push(cur);
                number=0;cur=new StringBuilder();
            }else if(ch==']'){
                int repeat = nStack.pop();
                StringBuilder exists = aStack.pop();
                for(int times=1;times<=repeat;times++)
                    exists.append(cur);
                cur = exists;
            }
            else cur.append(ch);
        }
        return cur.toString();
    }
}