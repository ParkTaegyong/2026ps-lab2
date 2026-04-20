package J033;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Main main = new Main();
        main.j033();

    }

    void j033(){
        int count;
        String[] name;

        Scanner s = new Scanner(System.in);
        count = s.nextInt();
        String str = s.nextLine(); // 버퍼 초기화
        name = new String[count];

        int longestIndex = 0;
        int shortestIndex = 0;


        for(int i=0; i < count; i++){
            name[i] = s.nextLine();
            // 초기화
            if(i==0) {
                continue;   // 바로 i=1인 경우로 넘어감
            }
            if(name[i].length()>name[longestIndex].length()){
                longestIndex = i;
            }
            if(name[i].length()<name[shortestIndex].length()){
                shortestIndex = i;
            }

        }

        System.out.println("Longest : " + name[longestIndex]);
        System.out.println("Shortest : " + name[shortestIndex]);
    }
}
