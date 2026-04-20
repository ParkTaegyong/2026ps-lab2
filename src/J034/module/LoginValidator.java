package J034.module;

import java.util.Scanner;

public class LoginValidator {
    private String[] usernames = {"kim", "lee", "park", "hong", "choi"};
    private String[] passwords = {"1111","1234","3456","7777"};

    private String inputID;
    private String inputPwd;

    public LoginValidator(){
        getData();
    }

    public void getData(){
        Scanner s = new Scanner(System.in);
        inputID = s.nextLine();
        inputPwd = s.nextLine();
    }
    public int isIDAvailable(){
        int userIndex = 0;
        boolean findID;
        for(int i=0; i<usernames.length; i++){
            // ID가 있는 경우
            if(inputID.equals(usernames[i])) {
                return i;
            }
        }
        return -1;
    }

    public void printResult(){
        int index = isIDAvailable();
        if(index == -1){
            System.out.println("No user!");
        }
        else {
            if(inputPwd.equals(passwords[index])) {
                System.out.println("Login OK");
            }
            else
                System.out.println("Incorrect password!");
        }

    }

}
