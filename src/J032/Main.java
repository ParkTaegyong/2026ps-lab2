package J032;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Main main = new Main();
        main.j032();
    }

    void j032(){
        String str;
        String reverse;

        Scanner s = new Scanner(System.in);
        str = s.nextLine();

        StringBuilder sb = new StringBuilder(str);
        reverse = sb.reverse().toString();
        System.out.println(reverse);
    }
}
