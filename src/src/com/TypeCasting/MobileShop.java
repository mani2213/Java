package src.com.TypeCasting;

 class MobileShop extends Mobile{
	 
	public static void main(String[] args) {
		Mobile Mb = new Mobile();
		Mb.Details();
		
		Mobile ad = new Android();
		Customer1.display(ad);
		
		Mobile ap = new Apple();
		Customer1.display(ap);
	}
}
 
 class Customer1{
		public static void display(Mobile obj) {
			obj.Details();
		}
	}