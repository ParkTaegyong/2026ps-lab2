package J055;

import J055.model.BmiCalculator;

import java.util.Scanner;

public class Main {
    int height, weight;
    String name;
    // 데이터를 입력 받는 메소드
    public void getData() {
        Scanner sc = new Scanner(System.in);
        System.out.print("이름을 입력하세요: ");
        name = sc.nextLine();

        System.out.print("신장(cm)을 입력하세요: ");
        height = sc.nextInt();

        System.out.print("체중(kg)을 입력하세요: ");
        weight = sc.nextInt();
    }

    public static void main(String[] args) {
        Main main = new Main();
        BmiCalculator bc = new BmiCalculator();
        main.getData();
        bc.getHW(main.name,main.height, main.weight);
        bc.printBMI();
    }
}
