package HowOldAPP;
import java.util.Scanner;
public class HowOldAPP {
	static Scanner userinput = new Scanner(System.in);
	public static void main(String[] args) {
		 
		// initialize variables
		int s;
		int ss;

		// get user input
        System.out.print("How old are you?");

        s = userinput.nextInt();

        // calculate and display results
        ss = s+5;

        System.out.println("In 5 years you will be " + ss + " years old.");

        System.out.println("It is " + ((s < 20) && (s > 12)) +" that you are a teenager");

        System.out.println("I am such a smart computer.");



	}

}
