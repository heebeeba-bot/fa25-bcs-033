public class LabDemo{

public static void main(String[] args){

Lab l1=new Lab();
Lab l2=new Lab("FAST-NU");
Lab l3=new Lab("NUST","EE");
Lab l4=new Lab("COMSATS","SE","A");
Lab l5=new Lab("PUCIT","CS","B","C-2",50,30,new Date(20,03,2026));
Lab l6=new Lab(l5);

l4.bookComputers(5); //booking comps
        l4.cancelBooking(3); //cancel

        System.out.println("Lab4 equals Lab5: " + l4.equals(l5)); 



System.out.println(l1);
System.out.println(l2);
System.out.println(l3);
System.out.println(l4);
System.out.println(l5);
System.out.println(l6);

System.out.println("Total Labs Created: " + Lab.getlabcount());




}

}