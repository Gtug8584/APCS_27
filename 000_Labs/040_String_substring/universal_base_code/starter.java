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
		System.out.println("type a word");
		Scanner sc=new Scanner(System.in);
		String answer=sc.nextLine();
		for(int i=0;i<answer.length();i++){
			System.out.println(answer.substring(i,i+1));
		}

		
	}
}
