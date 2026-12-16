import java.util.*;
public class qn3{
  public static void main(String[]args){
    Scanner sc= new Scanner(System.in);    
//     If D is 5 or less, it costs 2 energy. 
//      If D is more than 5, it costs D / 2 energy (whole numbers only). 
//      Take away the energy after each blow. If energy goes below 0, 
//      Charmander gets tired and stops. Tell the river where he stops, 
//      or if he finishes all, say how much energy is left.
    
    
    System.out.println("Energy");
   int E=sc.nextInt();
   
   System.out.println("Number of river");
    int N=sc.nextInt();
    
    int leftE=0;
    int burnE;
   //D = distance of river
   for(int i =1;i<=N;i++){
   System.out.println("Enter River Distance D"+i+":");
   int D=sc.nextInt();
   
  if(D<=5){
   burnE=2;
   }
   else if(D>5){
     burnE = D/2;
     E=E-burnE;
   }
   if (E < 0) {
   System.out.println("Tired at River " + i);
   isTired = true;
   break;
   }
   if (!isTired) {
   System.out.println("All Done");
   System.out.println(E + " energy Left");
   
   System.out.println(leftE);
   
  
    
   }}}}