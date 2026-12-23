import java.time.LocalDate;
import java.util.List;
public class CompanyService{
	private final FileRepository repo = new FileRepository();
	public void schedule(Company com){
		List<Company> exists =  repo.load();
		if(isExists(com.visitId)){
			System.out.println(com.visitId+"already exists ");return;
		}
		exists.add(com);
		repo.save(exists);
		System.out.println(com.name+" scheduled on "+com.visitDate);
	}
	public void view(){
		List<Company> exists =  repo.load();
		exists.stream().forEach(each->System.out.println(each));
	}
	public void update(int id,int count){
		if(isExists(id)){
			List<Company> exists =  repo.load();
			for(int ind=0;ind<exists.size();ind++){
				if(exists.get(ind).visitId==id) {exists.get(ind).recruited=count;System.out.println("updated");}
			}
			repo.save(exists);
		} else System.out.println("Id doesn't exists");
	}
	public void cancel(int id){
		if(!isExists(id)) {System.out.println("Id doesn't exists");return;}
		List<Company> exists =  repo.load();
		for(int ind=0;ind<exists.size();ind++){
			if(exists.get(ind).visitId==id) {exists.remove(exists.get(ind));System.out.println("cancelled");}
		}
		repo.save(exists);
	}
	public boolean isExists(int id){
		List<Company> myList = repo.load();
		for(Company each:myList)
			if(each.visitId==id) return true;
		return false;
	}
}