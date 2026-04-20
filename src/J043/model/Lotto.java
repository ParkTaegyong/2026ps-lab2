package J043.model;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;


public class Lotto {
    // 멤버변수
    private int[] numbers;
    private Random random = new Random();
    Scanner sc = new Scanner(System.in);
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
        System.out.println("로또 번호를 입력해주세요");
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
    public void checkWin(){
        System.out.println("금주의 로또번호 6개를 입력해주세요");
        int count =  checkLotto(getCheck());
        if(count==6)
            System.out.println("당첨되셨습니다!!");
        else
            System.out.println("당첨되지않으셨습니다");
    }


    public int[] getCheck() {
        int[] checks = new int[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            checks[i] = sc.nextInt();
            for (int j = 0; j < i; j++) {
                if (numbers[i] == numbers[j]) {
                    i--;
                    System.out.println("중복된 숫자입니다");
                    break;
                }
            }
        }
        return checks;
    }
    public int checkLotto(int[] check){
        int count =0;
        for(int i=0; i < numbers.length; i++){
            if(numbers[i] == check[i])
                count++;
        }
        return  count;
    }
}
