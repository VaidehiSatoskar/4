class IfDemo{
	public static void main(String[] args){
		int a=2;
		int b=2;
		int c=2;
		if((a*a)+(b*b)==(c*c)||(a*a)+(c*c)==(b*b)||(c*c)+(b*b)==(a*a))
			System.out.println("pythagorus");
		else System.out.println("not pythagorus");
	}
}
