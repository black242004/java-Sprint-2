package sprint2;

import java.util.Scanner;

public class aquariumPhChecker {

    public static String checkPhStatus(int phLevel){
        if (phLevel<7){
            return "pH value is low, partial water change required";
        }
        else if (phLevel>=7 && phLevel<=8){
            return "pH value is fine";
        }
        else {
            return "pH value is high, partial water change required";
        }
    }


public static void displayResult(String message){
    System.out.println(message);
}

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter phLevel : ");
    int phLevel = sc.nextInt();

    String result = checkPhStatus(phLevel);
    displayResult(result);

    sc.close();
}
}