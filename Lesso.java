// Домашка

import java.util.Scanner;


public class Lesso{
    public static void main(String arg[]){
        int first = 5, second = 5;
        int [][] students = new int [first][second];
        String [] students_names = {"Bilalbek","Gulbayra","Yulduz","Baiymbek","Akylcan"};
        String [] info_std ={"vozrast: ","ves: ","rost: ","god: ", "dengi: "};
        Scanner sc = new Scanner(System.in);

        for(int i=0; i<first; i++){
            for(int j=0; j<second; j++){
                System.out.print(students_names[i]+ "'s" + " " + info_std[j]);
                students[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        for (int i=0; i<first; i++){
            System.out.print(students_names[i]+ ": ");
            for(int j=0; j<second; j++){
            System.out.print(" " + info_std[j] + students[i][j]);
            }
         System.out.println();
        }
    }
}