import java.util.Scanner;

public class Loops {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    long  factorial = 1;
    for (int i = 1; i<=n; i++){
    factorial = i*factorial;
  }
  System.out.println(factorial);
}
}