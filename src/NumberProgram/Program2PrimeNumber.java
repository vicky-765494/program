package NumberProgram;

import java.util.Scanner;

public class Program2PrimeNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int num=sc.nextInt();
        if(isPrime(num)){
            System.out.println(num+" is prime number");
        }
        else{
            System.out.println(num+" is not prime number");
        }
    }
    public static boolean isPrime(int num){
        if(num<1){
            return false;
        }
        else if (num==2 || num==3) {
            return true;
        }
        else if (num%2==0) {
            return false;
        }
        for(int i=2;i<=num/2;i++){
            if(num%i==0)
                return false;
        }
        return true;
    }
}
