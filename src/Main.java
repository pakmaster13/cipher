import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Main {
   public static void main(String[] args) {

//       /* success*/
//       cipher cipher = new cipher();
//       String input = "Hi this is my message";
//       System.out.println(input);
//        input = cipher.encrypt(input);
//       System.out.println(input);
//        input = cipher.decrypt(input);
//       System.out.println( input);

//       /* Success*/
//       atbash atbash = new atbash();
//       String input2= "ABCDEFGHIJKLMNOPQRSTUVWXYZ abcdefghijklmnopqrstuvwxyz";
//       input2 = atbash.encrypt(input2) ;
//       System.out.println( input2 );
//       input2 = atbash.decrypt(input2);
//       System.out.println(input2);
//    }


      transposition t = new transposition();

      String input3 ="go through moongate";
      String input2="go through the moongate for the individual oral please";
      char [][] c = t.encrypt(input2);
      System.out.println(Arrays.toString(t.getKey()));
      for ( int i =0; i < c.length; i++ ) {
            System.out.println(Arrays.toString(c[i]));
      }
   }
}