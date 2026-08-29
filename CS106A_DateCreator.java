//CS106A_DateCreator
/**
 * File: CS106A_DateCreator.java
 * -----------------------------------
 * The CS106A_DateCreator.java class constructs a 
 * date in the DD-MMM-YY format. Where MMM is the
 * first three letters of month.
 * 
 */

import acm.program.*;
import java.util.*;

public class CS106A_DateCreator extends ConsoleProgram
{
	/** Named constants */
	private static final String SENTINEL = "exit";
	private static final String 
	DELIMITERS = "!@#$%^&*()_-+={[}]:;\"'<,>.?/~`/\\ ";
	
	
	public void run()
	{
		//in while loop...(w sentinel
		//read date input from user
		//check format (i.e. check for DD,MM,YYYY; delimiters 
		//...don't matter, reject if wrong then redo loop
		
		//OR...
		
		//tokenize it in whatever format
		//println(send input to createDateString())
		
	}
	
	
	private String createDateString(String m, String d, String y)
	{
		return "";
	}
	
	/** Instance Variables */
	private static StringTokenizer tokenizer;
}