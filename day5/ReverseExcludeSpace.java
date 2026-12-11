class ReverseExcludeSpace{
		public String reverseWords(String s) {
	        String[] items=s.trim().split("\\s+");
		StringBuilder build=new StringBuilder();
        	int size=items.length;
	        for(int index=size-1;index>=0;index--){
			build.append(items[index]);
			if(index>0) build.append(" ");
        	}
        	return build.toString();
    	}
	/*public String reverseWords(String s) {
        String[] items=s.trim().split("\\s+");
        int size=items.length;s="";
        for(int index=size-1;index>=0;index--){
            s+=items[index];
            if(index>0)s+=" ";
        }
        return s;
    }*/
}