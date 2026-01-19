import java.util.Arrays;

public class Main {
   public static void main(String[] args) {

       /* 2/2 Caesar cipher success
        * ✅encrypt
        * ✅decrypt*/
       cipher cipher = new cipher();
       String input = "Hi this is my message";
       System.out.println(input);
        input = cipher.encrypt(input);
       System.out.println(input);
        input = cipher.decrypt(input);
       System.out.println( input);

       /* 2/2 Atbash cipher success
       * ✅encrypt
       * ✅decrypt*/
       System.out.println("-------------------------------------------------");
       atbash atbash = new atbash();
       String input2= "ABCDEFGHIJKLMNOPQRSTUVWXYZ abcdefghijklmnopqrstuvwxyz";
       input2 = atbash.encrypt(input2) ;
       System.out.println( input2 );
       input2 = atbash.decrypt(input2);
       System.out.println(input2);


    /* 2/2 Transposition cipher success
    * ✅encrypt
    * ✅decrypt */
      transposition t = new transposition();
      String input3="go through the moongate for the individual oral please";
      System.out.println("-------------------------------------------------");
      char [][] c = t.encrypt(input3);
      System.out.println(Arrays.toString(t.getKey()));
       for (char[] chars : c) {
           System.out.println(Arrays.toString(chars));
       }
       int[] key = t.getKey();
       System.out.println(t.decrypt(key, c));


       System.out.println("-------------------------------------------------");

   }
}