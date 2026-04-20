package J053.model;

import java.util.Scanner;

public class Score {
    int count;                  //학생 인원 수
    int[][] jumsu;              // 점수를 저장하고 있는 2차원 배열
    int[] sum_student;          // 학생별 총점
    double[] average_student;   // 학생별 평균
    char[] grade;

    // 생성자 (파라미터로 학생 인원수 지정, 초기화 진행)
    public Score(int count) {
        this.count = count;
        jumsu = new int[count][3];
        sum_student = new int[count];
        average_student = new double[count];
        grade = new char[count];
    }

    // 점수 입력 및 총점과 평균 계산
    public void getScore() {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < count; i++) {
            for (int j = 0; j < 3; j++) {
                jumsu[i][j] = sc.nextInt();
                sum_student[i] += jumsu[i][j];
            }
            average_student[i] = (double) sum_student[i] / 3;
        }
        getGrade();
    }

    // 학생들의 등급 판별
    public void getGrade() {
        for (int i = 0; i < count; i++) {
            if (average_student[i] >= 90)
                grade[i] = 'A';
            else if (average_student[i] >= 80)
                grade[i] = 'B';
            else if (average_student[i] >= 70)
                grade[i] = 'C';
            else if (average_student[i] >= 60)
                grade[i] = 'D';
            else
                grade[i] = 'F';
        }
    }

    // 학생들의 점수 출력
    public void printScore() {
        System.out.println("학생의 점수");
        for (int i = 0; i < count; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(jumsu[i][j] + " ");
            }
            System.out.println();
            System.out.printf("총점: %d 평균: %.1f %c\n", sum_student[i], average_student[i], grade[i]);
        }
    }
    // 점수를 출력하는 메소드
    public void printScore(int num){
        int newNum = num -1;
        System.out.println("해당 학생의 점수");
        for(int i =0; i<3; i++){
            System.out.print(jumsu[newNum][i] + " ");
        }
        System.out.println();
        System.out.printf("총점: %d 평균: %.1f %c\n", sum_student[newNum], average_student[newNum], grade[newNum]);
    }

}
