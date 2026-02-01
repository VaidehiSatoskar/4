//program to check oxygen levels of a patient

import java.util.*;
class Oxygen{
        public static void main(String[] args){
                Scanner sc=new Scanner(System.in);
                System.out.println("Enter patients oxygen level");
                int Oxy=sc.nextInt();
                if(Oxy>=95){
                        System.out.println("Perfect");

                }else if(Oxy<95 && Oxy>=90){
                        System.out.println("Requires attention");

                }else if(Oxy<90){
                        System.out.println("immediate oxygen required");
                }
        }
}
