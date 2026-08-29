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
		//check format (i.e. check for DD,MM,YYYY; delimiters 
		//...don't matter, reject if wrong then redo loop
		//tokenize the userinput
		//println(send input to createDateString())
		while (true){
			userInput = readLine("Enter a date. You may choose whatever separators, " +
			"you'd like, but you MUST enter the digits in MM,DD, and YYYY format: ");
	
			if (userInput.equals(SENTINEL)) {
				println("Goodbye! Have a beautiful time!");
				break;
			}
			//IM A BIT CONFUSED ON WHERE TO TOKENIZE THE STRING
			//..AND WHERE/HOW TO CHECK THE TOKEN FOR THE MMDDYYY FORMAT
			//...LENGTH()== 2?
			println(createDateString(userInput));
			
			tokenizedStr = tokenizeString(userInput);
			if (checkUserInput(userInput)) {
				
				createDateString(userInput);
			}
		}
		
	}
	
	
	private Boolean checkUserInput(String input)
	{
		return true;
	}
	
	
	private void tokenizeString(String input)
	{
		tokenizedString = new StringTokenizer(
				input, 
				DELIMITERS, 
				true
		);
	}
	
	
	private String createDateString(String m, String d, String y)
	{
		return "";
	}
	
	/** Instance Variables */
	private static StringTokenizer tokenizedString;
	private String month;
	private String date;
	private String year;
	private String userInput;
}