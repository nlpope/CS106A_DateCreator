
public class PSDate 
{
	public enum Month {
		Jan(1), Feb(2), Mar(3), Apr(4), May(5), Jun(6),
		Jul(7), Aug(8), Sep(9), Oct(10), Nov(11), Dec(12);
		
		private int value;
		
		Month(int value)
		{
			this.value = value;
		}
	}
	
	
	public static Month fromValue(int value)
	{
		for (Month month : Month.values()){
			if (month.value == value) return month;
		}
		throw new IllegalArgumentException("No month with value " + value);
	}
	
	
	public PSDate(Month month)
	{
		this.month = month;
	}
	
	
	public String toString()
	{
		return "" + this.month;
	}
	
	public Month month;
}
