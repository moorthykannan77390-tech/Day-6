import java.util.Scanner;

public class Atm{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];
        int count =0;
for(int i=0;i<arr.length;i++){
System.out.println("Enter the transaction amount "+(i+1)+":");
arr[i] = sc.nextInt();
}
for(int i=0;i<arr.length;i++){
if(arr[i]>1000){
count+=1;
}
}
System.out.println(count+" 1000+ transactions");

}}