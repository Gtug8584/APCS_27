/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		System.out.println("type the full name including middle");
		Scanner sc=new Scanner(System.in);
		String answer=sc.nextLine();
		System.out.println("the last name is "+(answer.substring(answer.indexOf(" ")).substring(answer.indexOf(" "))));
		
	}
}
