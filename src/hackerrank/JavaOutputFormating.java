package hackerrank;

import java.util.Scanner;

/* in ra kết quả đúng định dạng
* ================================
java           100
cpp            065
python         050
================================
* */

public class JavaOutputFormating {

    public static int checkLength(int num){
        if(num < 10){
            return 1;
        }
        if(num < 100){
            return 2;
        }
        return 3;
    }

    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("================================");
        for(int i = 0;i < 3; i++){
            String s1 = sc.next();
            int x = sc.nextInt();
            System.out.print(s1);
            for(int j = 0; j < 15 - s1.length(); j++){
                System.out.print(" ");
            }
            if(checkLength(x) == 1){
                System.out.println("00" + x);
            }
            else if (checkLength(x) == 2){
                System.out.println("0" + x);
            }
            else System.out.println(x);

        }
        System.out.println("================================");

    }
}




