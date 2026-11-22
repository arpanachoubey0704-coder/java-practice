import java.util.Scanner;

public class Function{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int income  = sc. nextInt();
    if (income <500000){
      System.out.println("0%tax");
    }
    else if (income >= 500000 && income <=1000000) {
      System.out.println("20% tax you have to pay");
    }
    else{
      System.out.println("30% tax you have to pay");
    }
    sc.close();
  }
}