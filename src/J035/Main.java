package J035;

import java.util.Scanner;

public class Main {
    public void main(String[] args){
        Main main = new Main();
        main.printResult(main.makeNumber());
    }

    int makeNumber(){
        Scanner s = new Scanner(System.in);
        String birthday = s.nextLine();
        int result = 0;
        for(int i =0; i<4; i++){
            String year = birthday.substring(i,i+1);
            int number = Integer.parseInt(year);
            result += number;
        }
        String month = birthday.substring(4,6);
        String day = birthday.substring(6,8);

        int monthNumber = Integer.parseInt(month);
        int dayNumber = Integer.parseInt(day);
        result += (monthNumber+dayNumber);

        return result;
    }
    void printResult(int result){
        System.out.println(result);
    }
}
