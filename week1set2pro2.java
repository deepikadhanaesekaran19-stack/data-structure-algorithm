import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String firstname = scan.next();
         String lastname = scan.next();
         int a = scan.nextInt();
        for( int i=0;i<=a;i++){
            System.out.println(firstname + lastname);
        }
        }
}
