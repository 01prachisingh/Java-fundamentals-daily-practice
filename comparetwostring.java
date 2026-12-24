import java.util.*;
public class comparetwostring {
    //here the comparison in words sizes are based on ASCII value and not the sum of all alphabet only the ASCII value of 1st alphabet is compared
    public static void main(String args[]){
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter your 1st word =");
    String word1 = sc.nextLine();
    System.out.print("Enter your 2nd word =");
    String word2 = sc.nextLine();
    if(word1.compareTo(word2) == 0){
        System.out.println("both words size are same");
    }
    else if(word1.compareTo(word2)>0){
        System.out.println("word1 size is greater than word2");
    }
    else if(word1.compareTo(word2)<0){
        System.out.println("word1 size is smaller than word2");
    }
    }
}
