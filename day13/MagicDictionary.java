class MagicDictionary {
    Set<String> dict;
    public MagicDictionary() {
        dict = new HashSet<String>();
    }
    public void buildDict(String[] dictionary) {
        for(String each:dictionary){ dict.add(each); }
    }
    public boolean search(String searchWord) {
        char[] tmpArr = searchWord.toCharArray();
        for(int ind=0;ind<tmpArr.length;ind++){
            char og = tmpArr[ind];
            for(char ch='a';ch<='z';ch++){
                if(ch==og) continue;
                tmpArr[ind]=ch;
                if(dict.contains(new String(tmpArr))) return true;
            }
            tmpArr[ind]=og;//revert
        }
        return false;
    }
}