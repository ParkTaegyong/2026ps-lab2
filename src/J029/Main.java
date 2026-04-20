package J029;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Main main = new Main();
        main.j029();

    }
    public void j029() {
        int[] number = new int[10];
        int count;
        Scanner s = new Scanner(System.in);

        for (int i = 0; i < number.length; i++) {
            System.out.print("Enter #" + (i+1) + "number > ");
            number[i] = s.nextInt();
            //기존에 있던 값인지 확인
            for(int j=0; j < i; j++){
                if(number[i] == number[j]){
                    System.out.println("Duplicated! Retry");
                    i--;
                    break;
                }
            }
        }
        //출력
        System.out.print("Numbers : ");
        for(int i=0; i<number.length; i++){
            System.out.print(number[i] + " ");
        }
    }

}

