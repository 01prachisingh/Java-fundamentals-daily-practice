public class parseintstr {
    public static void main(String args[]){
        //converts a string number into interger where we can add sub multi no.s to it
        //string number behaves as a word if we do +10 output is 1234510 just glue it
        String str = "12345";
        System.out.println(str + 10);
        int num = Integer.parseInt(str);
        System.out.println(num + 10);
        //for converting actual integer number to string we use .toString
        int numb = 123;
        System.out.println(numb+10);
        String string = Integer.toString(numb);
        System.out.println(string + 10);
        System.out.println(string);
    }
}
