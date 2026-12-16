class DemoCap{
	public static void main(String[] ar){
		Profile pro1 = new Profile();
		pro1.setUsername("razzaksr");
		pro1.setPassword("mohamed");
		pro1.setContactNo(98765456789L);
		Profile pro2 = new Profile("sabari","nathan",98766789L);
		System.out.println(pro2.getContactNo());
		System.out.println(pro1);
	}
}
class Profile{
	private String username, password;
	private long contactNo;
	// encapsulated since setters getters for private members
	public void setUsername(String username){
		this.username = username;// this.class = local
	}
	public void setPassword(String password){
		this.password = password;// this.class = local
	}
	public void setContactNo(long contactNo){
		this.contactNo = contactNo;// this.class = local
	}
	public String getUsername(){return username;}
	public String getPassword(){return password;}
	public long getContactNo(){return contactNo;}
	public Profile(){}
	public Profile(String username,String password, long contactNo){
		this.username = username;this.password=password;
		this.contactNo = contactNo;
	}
	public String toString(){
		return username+" "+password+" "+contactNo+"\n";
	}
}