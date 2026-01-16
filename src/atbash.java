public class atbash {

    public atbash (){}

    public String encrypt(String input){
        char[] cast = input.toCharArray();
        for ( int i =0; i< cast.length; i++) {
            // case for Upper 65-90
            if ( cast[i] < 91 && cast[i] > 64){
                double mid = 77.5;
                double ascii = cast[i] - mid;
                cast[i] = (char) (mid - ascii);
            }
            //case for Lower 97-122
            else if ( cast[i] > 96 && cast[i] < 123){
                double mid = 109.5;
                double ascii = cast[i] -mid;
                cast[i] = (char) (mid - ascii);

            }
        }

        return new String(cast);
    }

    public String decrypt (String input){
       return encrypt(input);
    }
}
