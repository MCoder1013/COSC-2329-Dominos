package dominoes;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class DominoHighLowSetImpl_Devaney implements Domino
{
	private static final int[] possiblePips = {0,1, 2, 3, 4, 5, 6}; 
	
	private Set<Integer> highLowSet;
	
	public DominoHighLowSetImpl_Devaney(int highPipCount, int lowPipCount)
	{
		boolean highPipInRange = MINIMUM_PIP_COUNT <= highPipCount && highPipCount <= MAXIMUM_PIP_COUNT;
		boolean lowPipInRange = MINIMUM_PIP_COUNT <= lowPipCount && lowPipCount <= MAXIMUM_PIP_COUNT;
		
		assert highPipInRange && lowPipInRange: "One of the pip counts is not in range"; 
		assert highPipCount >= lowPipCount : "lowPipCount is greater than highPipCount";
		
		this.highLowSet = new HashSet<>(); // initializes the set
		this.highLowSet.add(highPipCount);
		this.highLowSet.add(lowPipCount);
	}
	
	
	public static final char SUM_DIFFERENCE_DELIMITER = DominoRepresentationConstants.SUM_DIFFERENCE_DELIMITER;
	public static boolean isSumDifferenceString(String str)
	{
		boolean isSumDifference = false; 
		if(str != null) 
		{
			
			int seperatorIndex = str.indexOf(SUM_DIFFERENCE_DELIMITER); 
			boolean containsSeperator = seperatorIndex >= 0;
		
		
			if(containsSeperator)
			{
				String sumString = str.substring(0,seperatorIndex);
				String differenceString= str.substring(seperatorIndex + 1);
			
				int sum = Integer.parseInt(sumString);
				int difference = Integer.parseInt(differenceString);
				boolean rangeOfValues = (sum >= (MINIMUM_PIP_COUNT + MINIMUM_PIP_COUNT) && sum <= (MAXIMUM_PIP_COUNT + MAXIMUM_PIP_COUNT)) && (difference >= 0 && difference <= (MAXIMUM_PIP_COUNT - MINIMUM_PIP_COUNT)); // checks to make sure the values are in range
			
				if(rangeOfValues)
				{
					for(int i = MINIMUM_PIP_COUNT; i <= MAXIMUM_PIP_COUNT; i++) // nested loop to iterate throught the array and change one value while keeping the otehr the same
					{
						for(int j = MINIMUM_PIP_COUNT; j <= MAXIMUM_PIP_COUNT; j++)
						{
							int stableValue = possiblePips[i];
							int calculationValue = possiblePips[j];
							boolean sumTrue = (stableValue + calculationValue) == sum;
							boolean differenceTrue = (stableValue - calculationValue) == difference;
					
							 
							if(sumTrue && differenceTrue)
							{
								
								isSumDifference = true; 
								break;
							} 
						}
						if(isSumDifference)
						{
							break;
						}
					}
				
				}
			}
		}
		return isSumDifference;
	}
	
	public DominoHighLowSetImpl_Devaney(String sumDifferenceString)
	{
		assert isSumDifferenceString(sumDifferenceString) : sumDifferenceString + " is not a valid sumDifferenceString!";
		
		int highPipCount = 0; 
		int lowPipCount = 0; 
		int seperatorIndex = sumDifferenceString.indexOf(SUM_DIFFERENCE_DELIMITER); // gets index fo seperator for substrings
		this.highLowSet = new HashSet<>(); // initializes the set
		
		String sumString = sumDifferenceString.substring(0,seperatorIndex);
		String differenceString= sumDifferenceString.substring(seperatorIndex + 1);
		
		int sum = Integer.parseInt(sumString);
		int difference = Integer.parseInt(differenceString);
		
		
		for(int i = MINIMUM_PIP_COUNT; i <= MAXIMUM_PIP_COUNT; i++)
		{
			for(int j = MINIMUM_PIP_COUNT; j <= MAXIMUM_PIP_COUNT; j++)
			{
				int stableValue = possiblePips[i]; // value that stays the same 
				int calculationValue = possiblePips[j]; // value that gets raised every tiem to check if there is a macth 
				boolean sumTrue = (stableValue + calculationValue) == sum; // checks if the calculation value + the stable value is equal to the sum
				boolean differenceTrue = (stableValue - calculationValue) == difference; // chekcs if stable value - calculation value = difference
				
				
				if(sumTrue && differenceTrue) // the sumTrue is true and the differenceTrue is true
				{

					highPipCount = stableValue; 
					lowPipCount = calculationValue;
					
					this.highLowSet.add(highPipCount);
					this.highLowSet.add(lowPipCount);
					return;
				} 
			}
			
		}
	}
	public static boolean isLowPlus8TimesHighInteger(int k)
	{
		boolean isLowPlus8TimesHighInteger = false; // sets boolean to false
		
		
		for(int i = MINIMUM_PIP_COUNT; i <= MAXIMUM_PIP_COUNT; i++)
		{
			for(int j = MINIMUM_PIP_COUNT; j <= MAXIMUM_PIP_COUNT; j++)
			{
				int stableValue = possiblePips[i]; // value that stays the same 
				int calculationValue = possiblePips[j]; // value that gets raised every tiem to check if there is a macth
				
				int maxValue = Math.max(calculationValue, stableValue); // gets max value
				int minValue = Math.min(calculationValue, stableValue); // gets minimum value
				
				boolean answerFound = ((maxValue * 8) + minValue) == k; 
				if(answerFound)
				{
					isLowPlus8TimesHighInteger = true;
				}
			}
		}
		return isLowPlus8TimesHighInteger;
		
	}
	
	public DominoHighLowSetImpl_Devaney(int lowPlus8TimesHigh) // low + (8 * high)
	{
		assert lowPlus8TimesHigh <= ((MAXIMUM_PIP_COUNT * 8) + MINIMUM_PIP_COUNT) : lowPlus8TimesHigh + " is too big"; 
		assert isLowPlus8TimesHighInteger(lowPlus8TimesHigh) : lowPlus8TimesHigh + " is not a valid lowPlus8TimesHigh integer!";
		
		
		this.highLowSet = new HashSet<>(); // initializes the set
		int highPipCount = 0; 
		int lowPipCount = 0; 
		
		for(int i = MINIMUM_PIP_COUNT; i <= MAXIMUM_PIP_COUNT; i++)
		{
			for(int j = MINIMUM_PIP_COUNT; j <= MAXIMUM_PIP_COUNT; j++)
			{
				int stableValue = possiblePips[i]; // value that stays the same 
				int calculationValue = possiblePips[j]; // value that gets raised every tiem to check if there is a macth
				
				
				int maxValue = Math.max(calculationValue, stableValue); // gets max value
				int minValue = Math.min(calculationValue, stableValue); // gets minimum value
				
				
				boolean answerFound = ((maxValue * 8) + minValue) == lowPlus8TimesHigh; 
				if(answerFound)
				{
					highPipCount = maxValue; 
					lowPipCount = minValue;
					
					this.highLowSet.add(highPipCount);
					this.highLowSet.add(lowPipCount);
					return;
				}
			}
		}
	}
	@Override
	public int getHighPipCount() {
		// TODO Auto-generated method stub
		
		int highPipCount = 0; 
		Iterator<Integer> iterator = highLowSet.iterator();// creates a iterator to iterate through teh set
		if(highLowSet.size() == 2) // chekcs size fo the set to make sure it iterates through the right number of times
		{
			int valueOne = iterator.next();
			int valueTwo = iterator.next();
			highPipCount = Math.max(valueOne, valueTwo); // gets the max 
		}else {
			highPipCount = iterator.next();
		}
		
		
		return highPipCount;
	}
	@Override
	public int getLowPipCount() {
		int lowPipCount = 0; 
		Iterator<Integer> iterator = highLowSet.iterator(); // creates a iterator to iterate through teh set
		if(highLowSet.size() == 2)
		{
			int valueOne = iterator.next();
			int valueTwo = iterator.next();
			lowPipCount = Math.min(valueOne, valueTwo); // gets the low form teh two values
		}else {
			lowPipCount = iterator.next();
		}
		
		
		
		return lowPipCount;
	}
}
