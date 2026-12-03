/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Warrior [] x= new Warrior[100];
		for(int y=0;y<100;y++){
			x[y]= new Warrior();
		}
		Wizard [] a= new Wizard[100];
		for(int i=0;i<100;i++){
			a[i]= new Wizard();
		}
		int i=0;
		int y=0;
		while(i<99&&y<99){
			
			
			if(a[i].isDead()==true){
				i++;
			}
			else{
				x[y].attack(a[i]);
			}
			if(x[y].isDead()==true){
				y++;
			}
			else{
				a[i].attack(x[y]);
			}
		}
		if(y==99){
			System.out.println("Warriors win. they had "+(100-i)+" left");
		}
		if(i==99){
			System.out.println("Wizards win. they had "+(100-y)+" left");
		}


	}
}
