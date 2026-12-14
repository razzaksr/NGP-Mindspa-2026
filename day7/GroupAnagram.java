class GroupAnagram{
	public List<List<String>> groupAnagrams(String[] strs){
		HashMap<String,List<String>> map = new HashMap();
		for(String each:strs){
			char[] temp = each.toCharArray();
			Arrays.sort(temp);
			String str = new String(temp);
			map.putIfAbsent(key,new ArrayList<>());;
			map.put(key).add(each);
		}
		return new ArrayList<>(map.values());
	}
}