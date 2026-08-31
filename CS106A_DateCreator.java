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
		//pause(3000);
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
				println("correct format");
				createDateString(tokenizedString);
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
		while (tokenizedStr.hasMoreTokens()){
			
			String currentToken = tokenizedStr.nextToken();
			println("currenttoken = " + currentToken);
			
			try { 
				Integer.parseInt(currentToken);
			} catch (NumberFormatException e) { 
				return false;
			}
			/**
			if (tokenizedStr.countTokens() == 2) println("3");
			if (tokenizedStr.countTokens() == 1) println("2");
			if (tokenizedStr.countTokens() == 0) println("1");
			**/
			
			
			
			
			if ((tokenizedStr.countTokens() == 2
					|| tokenizedStr.countTokens() == 1)
					&& currentToken.length() != 2) return false;
		
			if (tokenizedStr.countTokens() == 0 
					&& currentToken.length() != 4) return false;
			
		}
		return true;
	}
	
	
	private void createDateString(StringTokenizer tokenizedDate)
	{
		while (tokenizedDate.hasMoreTokens()){
			String currentToken = tokenizedDate.nextToken();
			if (tokenizedDate.countTokens() == 3){ 
				finalDateStr += currentToken + "-";
			} else if (tokenizedDate.countTokens() == 2) {
				finalDateStr = determineMonth(currentToken) + "-";
			} else { 
				finalDateStr += currentToken.substring(2);
			}
		}
	}
	
	
	private String determineMonth(String m)
	{
		int i = Integer.parseInt(m);
		Month month = Month.fromValue(i);
		return month.toString();
	}
	
	/** Instance Variables */
	String finalDateStr;
}