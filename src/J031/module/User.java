package J031.module;

import java.util.Scanner;

public class User {
    String userid;  //입력받은 ID
    String password;
    String name;

    //
    public User(){
        getData();
    }

    public void getData(){
        Scanner s = new Scanner(System.in);
        userid = s.nextLine();
        password = s.nextLine();
        name = s.nextLine();
    }

    public boolean isAvailable(){
        return (password.length()>=3);
    }

    //출력
    public void printData(){
        if(isAvailable()){
            System.out.println("User Id : " + userid);
            String newPassword = password.substring(0,2);
            System.out.println(newPassword + "**");
            System.out.println("User Name: " + name);

        }
        else{
            System.out.println("Error! password is too short.");
        }
    }


}
