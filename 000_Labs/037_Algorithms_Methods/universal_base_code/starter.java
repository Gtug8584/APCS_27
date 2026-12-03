/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void toStringArray(int[] a){
		for(int i=0;i<a.length;i++){
		System.out.print(a[i]+", ");
		}
	}
	public static int getArrayAverage(int[] a){
		int y=0;
		for(int i=0;i<a.length;i++){
			
			y=y+a[i];
			
		}
		return(y/a.length);
	}
	public static int getArrayMax(int[] a){
		int y=0;
		for(int i=0;i<a.length;i++){
			y=Math.max(a[i],y);
		}
		return y;
	}
	public static int getArrayMin(int[] a){
		int y=0;
		for(int i=0;i<a.length;i++){
			y=Math.min(a[i],y);
		}
		return y;
	}
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();
		int [] arr= new int[100];
		for(int i=0;i<100;i++){
			arr[i]=(int)(Math.random()*100)+1;
		if(i==99){
		toStringArray(arr);
		System.out.println(getArrayAverage(arr));
		System.out.println(getArrayMax(arr));
		System.out.println(getArrayMin(arr));
		}
		}

		
	}
}
