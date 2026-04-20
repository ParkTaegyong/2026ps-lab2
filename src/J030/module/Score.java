package J030.module;

import java.util.Scanner;

public class Score {
    String[] names = {"James", "David", "Simon","Peter", "Jason"};
    private static final int STUDENT_COUNT = 5;
    private static final int QUESTION_COUNT = 10;

    private final int[][] sheet = new int[STUDENT_COUNT][QUESTION_COUNT];
    private final int[] answer = {1,2,3,4,1,2,3,4,3,2};
    private int[] studentCorrect = new int[STUDENT_COUNT]; // 학생별 정답문제 갯수
    private int[] grade = new int[STUDENT_COUNT];

    // 생성자
    public void setSheet(){
        Scanner s = new Scanner(System.in);
        for(int i=0; i<STUDENT_COUNT; i++){
            for(int j=0; j<QUESTION_COUNT; j++){
                sheet[i][j] = s.nextInt();
            }
        }
        correctSheet();
        calGrade();
    }
    // 정답확인 메소드
    public void correctSheet(){
        for(int i=0; i<STUDENT_COUNT; i++){
            studentCorrect[i] =0;
            for(int j=0; j<QUESTION_COUNT; j++){
                if(sheet[i][j] == answer[j]){
                    studentCorrect[i] += 1;
                }
            }
        }
    }
    // 학생별 등급 구하는 메소드
    public void calGrade(){
        for(int i=0; i< STUDENT_COUNT; i++){
            if(studentCorrect[i] >= 9)
                grade[i] = 1;
            else if (studentCorrect[i] >=7)
                grade[i] = 2;
            else
                grade[i] = 3;   //fail
        }
    }
    // 출력
    public void printScore(){
        String[] labels = {"1st", "2nd", "Fail"};
        int[] targetGrades = {1,2,3};

        for(int i=0; i<labels.length; i++){
            findGradeGroup(labels[i],targetGrades[i]);
        }

    }
    // printScore를 위한 private 메소드 생성
    private void findGradeGroup(String label, int targetGroup){
        StringBuilder students= new StringBuilder();
        int count = 0;
        // 학생의 grade가 targetGroup랑 같은 경우에 문자열을 추가한다.
        for(int i=0; i<STUDENT_COUNT; i++){
            if(grade[i] == targetGroup) {
                students.append(names[i]).append(" ");
                count++;
            }
        }
        System.out.printf("%s : %s(%d)\n",label,students.toString(),count);


    }
}
