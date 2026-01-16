import java.util.ArrayList;
import java.util.List;
import java.util.Random;
public class transposition {
    private int [] key = new int [4];
    List<Integer> selection = new ArrayList<>();
    Random  r = new Random();

    public transposition() {
        selection.add(1);
        selection.add(2);
        selection.add(3);
        selection.add(0);
        int i = 0;
        while (!selection.isEmpty()){
            int x = r.nextInt(selection.size());
            key[i] = selection.get(x);
            selection.remove(x);
            i++;
        }

    }

    public int[] getKey() {
        return key;
    }



    public char[][] encrypt(String input ){
        // given string is input "Hello my name is alex" and key [3,2,0,1]
        /*
        [l,e,H,l]
        [m, ,o,y]
        [a,n, ,m]
        [i, ,e,s]
        [l,a, ,e]
        [ , ,x, ]
        */
        char [][] res = new char[(input.length()/4+1)][4];
        int keyI = 0;

        for ( int i = 0; i < res.length; i++){
            for ( int j= 0; j< res[i].length;j++){
                if ((4*i)+j>input.length()-1) break;
                res[i][key[keyI%4]] = input.charAt((4*i)+j);
                keyI++;
            }

        }
        return res;
    }

    public String decrypt (int[] key, char[][] crypted){
        //given a [][] of chars, follow key
        StringBuilder sb = new StringBuilder();
        int KeyI =0;
        for (char[] chars : crypted) {
            for (int j = 0; j < chars.length; j++) {
                if (chars[key[KeyI % 4]] == 0) break;
                sb.append(chars[key[KeyI % 4]]);
                KeyI++;

            }
        }
        return sb.toString();
    }

}
