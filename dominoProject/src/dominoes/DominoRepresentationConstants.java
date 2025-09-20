package dominoes;

import java.util.Arrays;
import java.util.List;

//This is not good programming style. Do not emulate.
//Doing this solely for the evaluation of student programs.
public class DominoRepresentationConstants
{
	private DominoRepresentationConstants()
	{
		assert false : "DO NOT INSTANTIATE!";
	}
	
	//I WILL CHANGE THESE POST-SUBMISSION
	//So, use MAXIMUM_PIP_COUNT rather than a literal (e.g., 0)
	//I PROMISE THAT 0 <= MINIMUM_PIP_COUNT <= MAXIMUM_PIP_COUNT <= 6
	public static final int MINIMUM_PIP_COUNT = 2;
	public static final int MAXIMUM_PIP_COUNT = 4;

	//I WILL CHANGE THESE POST-SUBMISSION
	//So, use HIGH_LOW_STRING_SEPARATOR rather than a literal (e.g., ':')
	public static final char HIGH_LOW_STRING_SEPARATOR = ':';
	public static final char SUM_DIFFERENCE_DELIMITER = ',';
	public static final char LOW_DIFFERENCE_DELIMITER = '*';
	
	//I PROMISE NOT TO CHANGE THIS LIST:
	private static final List<Character> DELIMITERS = Arrays.asList(new Character[] {':', ',', '*', '\\', '$', '^'});
	
	//THESE ARE GUARANTEED TO PASS EVEN AFTER CHANGING HIGH_LOW_STRING_SEPARATOR, SUM_DIFFERENCE_DELIMITER, and LOW_DIFFERENCE_DELIMITER
	static
	{
		assert DELIMITERS.contains(HIGH_LOW_STRING_SEPARATOR) : Arrays.toString(DELIMITERS.toArray()) + " doesn't contain \'" + HIGH_LOW_STRING_SEPARATOR + "\'";
		assert DELIMITERS.contains(SUM_DIFFERENCE_DELIMITER) : Arrays.toString(DELIMITERS.toArray()) + " doesn't contain \'" + SUM_DIFFERENCE_DELIMITER + "\'";
		assert DELIMITERS.contains(LOW_DIFFERENCE_DELIMITER) : Arrays.toString(DELIMITERS.toArray()) + " doesn't contain \'" + LOW_DIFFERENCE_DELIMITER + "\'";
	}
	
	public static void main(String[] args)
	{
		System.out.println("START");
	}
}
