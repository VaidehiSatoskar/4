class IfDemo{
	public static void main(String[] args){
		char ch='D';
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
			System.out.println("is a vowel");

		}else if((ch>='a'&&ch<='z')||(ch>='A'&&ch<='Z')){
			System.out.println("is a consonent");
		}else{
			System.out.println("enter valid input");
		}
	}
}
		
