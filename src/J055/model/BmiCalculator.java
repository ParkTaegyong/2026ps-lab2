package J055.model;

public class BmiCalculator {
    int height, weight; // 신장과 체중
    double bmi; //비만도
    int level;  //비만도 등급(1~4)
    String name;    // 이름

    // 생성자
    public BmiCalculator() {
    }
    // 메인에서 이름, 신장, 체중을 받아와 bmi 계산
    public void getHW(String name, int height, int weight) {
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.bmi = weight / Math.pow(height * 0.01, 2);
        if (bmi < 18.5) {
            level = 1;  // Underweight
        } else if (bmi < 25) {
            level = 2;  // Healthy Weight
        } else if (bmi < 30) {
            level = 3;  // Overweight
        } else {
            level = 4;  // Obesity
        }
    }
    // 비만도 판단 후 출력
    public void printBMI() {
        String levelResult = "";
        switch (level) {
            case 1:
                levelResult = "Underweight";
                break;
            case 2:
                levelResult = "Healthy Weight";
                break;
            case 3:
                levelResult = "Overweight";
                break;
            case 4:
                levelResult = "Obesity";
                break;
        }
        System.out.println("이름: " + name);
        System.out.println("신장: " + height + "cm, 체중: " + weight + "kg");
        System.out.printf("비만도(BMI): %.2f\n", bmi);
        System.out.println("비만도 등급: " + levelResult + " (" + level + "등급)");
    }
}

