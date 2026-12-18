package com.main;

import com.controller.AuthController;
import com.dao.AuthDao;
import com.dao.impl.AuthDaoImpl;
import com.enums.Role;
import com.exception.InvalidCredentialsException;

import java.util.Scanner;

public class MainLMS {
    void main(){
        Scanner sc=new Scanner(System.in);

        AuthController authController=new AuthController();
        while(true){
            authController.displayMenu();
             int input=sc.nextInt();
            sc.nextLine();
            if(input==0) break;
            switch(input){
                    case 1 ->{
                        authController.login();
                    }
                    case 2->{
                        authController.signUp();
                    }
                    case 3->{
                        authController.getProductReviewDetails();
                    }
                    default ->{
                    }

            }

        }
        IO.println("----------------");
        sc.close();
    }
}
