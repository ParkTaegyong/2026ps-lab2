package J042.model;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Lotto {
    // 멤버변수
    private int[] numbers;
    private Random random = new Random();
    //생성자
    public Lotto(){
        numbers = new int[6];
        remakeAuto();
    }

    //멤버 메소드
    public void printNumbers(){
        Arrays.sort(numbers);
        for(int i =0; i< numbers.length; i++){
            System.out.println(numbers[i] + " ");
        }
        System.out.println();
    }

    public void remakeAuto(){
        // 로토번호 : 1~46
        for(int i=0; i<numbers.length;i++) {
            numbers[i] = random.nextInt(45) + 1;
            //중복제거
            for(int j=0; j<i; j++){
                if(numbers[i] == numbers[j]) {
                    i--;
                    break;
                }
            }
        }
    }

    public void remake(){
        Scanner sc = new Scanner(System.in);
        for(int i=0; i< numbers.length; i++){
            numbers[i] = sc.nextInt();
            for(int j=0; j<i; j++){
                if(numbers[i] == numbers[j]) {
                    i--;
                    System.out.println("중복된 숫자입니다");
                    break;
                }
            }
        }
    }
}
