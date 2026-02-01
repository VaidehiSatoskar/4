class IfDemo{
	public static void main(String[] args){
		float x=62.23f;
		if(x>=85)
			System.out.println("medical");
		else if(x<85 && x>=75)
			System.out.println("engineering");
		else
			System.out.println("pharmacy");
	}
}
