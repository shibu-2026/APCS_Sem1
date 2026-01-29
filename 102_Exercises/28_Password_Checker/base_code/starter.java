import java.util.*;
import java.io.*;

class starter {
     public static boolean isStrongLevelOne(String password) {
          if (password.length() > 8) {
              return true;
        }
        
     }
    public static boolean isStrongLevelTwo(String password) {
if (password.contains("!") ||password.contains("@") ||password.contains("#") ||password.contains("$") ||password.contains("%") ||    password.contains("^") ||password.contains("&") ||password.contains("*")) {
    return true;
    
}

    }    
        
    
        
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
		int s1,s2,s3 = 0;
		
            for(i =0; i<passwords.length(); i++){
                String p = passwords[i];
                if(password.contains("!") ||password.contains("@") ||password.contains("#") ||password.contains("$") ||password.contains("%") ||    password.contains("^") ||password.contains("&") ||password.contains("*"))) {
                    s3++;
                }
                else if(p.length() >+ 8) {
                    s1++;
                }else if (password.contains("!") ||password.contains("@") ||password.contains("#") ||password.contains("$") ||password.contains("%") ||    password.contains("^") ||password.contains("&") ||password.contains("*")) {
                    
                }
                
            }
	}
}
