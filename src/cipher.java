//ceaser

import java.util.Random;
public class cipher {
    private int key;
    private Random r = new Random();



    public cipher (){
        this.key = r.nextInt(1000);
    }

    public void regenKey ( ){
        this.key = r.nextInt (1000);
    }


    public String encrypt(String input){
        char[] cast = input.toCharArray();
        for ( int i = 0; i < cast.length; i++){

            //given each character i need to cast
            int ascii = cast[i];
            //given ascii i need to  increment
            ascii = (ascii + this.key) % 128;

            // given new ascii i need to replace
            cast[i] = (char) ascii;

        }

        return new String (cast);
    }

    public String decrypt (String input){
        char[] cast = input.toCharArray();

        for (int i = 0; i< cast.length ; i++){
            int ascii = cast[i];
            ascii= (ascii - this.key) % 128;
            if ( ascii < 0){
                ascii += 128;
            }

            cast[i] = (char) ascii;
        }

        return new String(cast);
    }
}

