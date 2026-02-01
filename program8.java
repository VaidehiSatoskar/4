class IfDemo{
	public static void main(String[] args){
		float x=60f;
		if(x>=85)
			System.out.println("distinction");
		else if(x<85 && x>=75)
			System.out.println("first class");
		else if(x<75 && x>=55)
			System.out.println("second class");
		else if(x<55 && x<=45)
			System.out.println("pass");
	}
}
