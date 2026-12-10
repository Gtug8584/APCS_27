import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  
        
		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
    int b=0;
    int c=0;
    int d=0;
    int e=0;
for(int g=0;g<passwords.length;g++){
    int a=check(passwords[g]);
    


    if(a==1){
        b++;
    }
    if(a==2){
        c++;
    }
    if(a==3){
        d++;
    }
    if(a==0){
    e++;
    }


}
System.out.println(b+" with a just a symbol, "+c+" with 8 or more and no symbol and, "+d+" with both, and "+e+" with none.");


    }
    public static int check(String passwords){
        boolean issymbol= false;
        if(passwords.contains("!")||passwords.contains("@")||passwords.contains("#")||passwords.contains("$")||passwords.contains("%")||passwords.contains("^")||passwords.contains("&")||passwords.contains("*")){
            issymbol=true;
        }
        if((passwords.length()>=8)&&(issymbol==true)){
            return 3;
        }
        else if(issymbol==true){
            return 1;
        }
        else if(passwords.length()>=8){
            return 2;
        }
        return 0;
    }
		
	
}
