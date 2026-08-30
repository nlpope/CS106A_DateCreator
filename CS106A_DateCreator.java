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
		introduceApp();
		pause(3000);
		takeUserInput();
	}
	
	
	private void introduceApp()
	{
		println("The CS106A_DateCreator.java class constructs a " +
				"date in the DD-MMM-YY format. Where MMM is the " +
				"first three letters of month.You may choose whatever " +
				"separators, you'd like, but you MUST enter the digits in " +
				"MM, DD, and YYYY format.");
	}
	
	
	private void takeUserInput()
	{
		while (true){
			String userInput = readLine("Enter date to be converted: ");
	
			if (userInput.equals(SENTINEL)) {
				println("Goodbye! Have a beautiful time!");
				break;
			}
	
			StringTokenizer tokenizedString = tokenizeString(userInput);
			if (isCorrectFormat(tokenizedString)){
				println(createDateString(tokenizedString));
			} else { 
				println("incorrect format. Expected MMDDYYYY though " +
						"separators are your choice. Please try again.");
				pause(2500);
				takeUserInput();
			}
		}
	}
	
	
	private StringTokenizer tokenizeString(String userInput)
	{
		StringTokenizer tokenizedStr = new StringTokenizer(
				userInput, DELIMITERS, false		
		);
		return tokenizedStr;
	}
	
	
	private boolean isCorrectFormat(StringTokenizer tokenizedStr)
	{
		int i = 0;
		while (tokenizedStr.hasMoreTokens()){
			String token = tokenizedStr.nextToken();
			if ((i == 1 || i == 2) && token.length() != 2 ) return false;
			if(i == 3 && token.length() != 4) return false;
			i++;
		}
		return true;
	}
	
	
	private String createDateString(StringTokenizer tokenizedDate)
	{
		String finalDate = "";
		while (tokenizedDate.hasMoreTokens()){
			String token = tokenizedDate.nextToken();
			if (tokenizedDate.countTokens() == 1) {
				token = determineMonth(tokenizedDate.toString());
			} else { 
				token = tokenizedDate.toString();
			}
			finalDate += token;
		}
		return finalDate;
	}
	
	
	private String determineMonth(String m)
	{
		return "";
	}
	
	/** Instance Variables */

}