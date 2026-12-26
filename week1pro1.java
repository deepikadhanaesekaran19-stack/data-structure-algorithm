import java.util.Scanner;
class main{
   public static void main(String[] args){
      Scanner scan = new Scanner(System.in);
      
      int num = scan.nextInt();
      String name = scan.next();
     char letter = scan.next().charAt(0);
      
      System.out.println(num);
      System.out.println(name);
      System.out.println(letter);
         
      
   }
}
