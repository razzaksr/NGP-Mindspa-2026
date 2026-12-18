class HandsOnVariants{
	public static void main(String[] arr){
		VariantDispatch load = new VariantDispatch();
		DynamicDispatch dispatch = load.initialize();
		System.out.println(dispatch.getClass().getSimpleName());;
	}
}
class VariantLoading{
	HandsOnLoading initialize(){return new HandsOnLoading();}
}
class VariantDispatch extends VariantLoading{
	DynamicDispatch initialize(){return new DynamicDispatch();} 
}