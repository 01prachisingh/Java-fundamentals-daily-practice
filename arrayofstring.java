import java.util.*;
public class arrayofstring {
    //here we are taking an array of strings 
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the size =");
    int size = sc.nextInt();
    String[] name = new String[size];
    int totallen = 0;
    for(int i = 0; i<size ; i++){
        name[i] = sc.next();
        totallen += name[i].length();
    }
    System.out.println("Total length of all strings entered is = " + totallen);
    
  }
}
