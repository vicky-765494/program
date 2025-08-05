package NumberProgram;

import java.util.Scanner;

public class Program1EvenOddNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int number=sc.nextInt();
        evenOdd(number);

    }
    public static void evenOdd(int number){
            if(number%2==0){
                System.out.println(number+" is even number");
            }
            else{
                System.out.println(number+" is odd number");
            }
        }
    }

