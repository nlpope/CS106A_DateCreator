import acm.program.*;
import java.util.*;

public enum Month 
{
	Jan(1), Feb(2), Mar(3), Apr(4), May(5), Jun(6),
	Jul(7), Aug(8), Sep(9), Oct(10), Nov(11), Dec(12),
	NAM(13);
	
	private int value;
	
	Month(int value)
	{
		this.value = value;
	}
	
	public static Month fromValue(int value)
	{
		try{
			for (Month month : Month.values()){
				if (month.value == value) return month;
			}
		} catch (IllegalArgumentException e){
			e.printStackTrace();
			throw e;
		}
		return NAM;
	}
}
