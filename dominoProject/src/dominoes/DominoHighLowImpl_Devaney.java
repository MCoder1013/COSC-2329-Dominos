package dominoes;

import java.util.Iterator;
import java.util.Set;

public class DominoHighLowImpl_Devaney implements Domino
{
	private int highPipCount;
	private int lowPipCount;
	
	public DominoHighLowImpl_Devaney (int highPipCount, int lowPipCount)
	{
		boolean highPipInRange = MINIMUM_PIP_COUNT <= highPipCount && highPipCount <= MAXIMUM_PIP_COUNT;
		boolean lowPipInRange = MINIMUM_PIP_COUNT <= lowPipCount && lowPipCount <= MAXIMUM_PIP_COUNT;
		
		assert highPipInRange && lowPipInRange: "One of the pip counts is not in range"; 
		
		assert highPipCount >= lowPipCount : "lowPipCount is greater than highPipCount";
		
		this.highPipCount = highPipCount; 
		this.lowPipCount = lowPipCount;
	}
	
	public static final char HIGH_LOW_STRING_SEPARATOR = DominoRepresentationConstants.HIGH_LOW_STRING_SEPARATOR;
	
	
	public static boolean isHighLowString(String str)
	{
		boolean ishighLowString = false; 
		
		if(str != null) 
		{
			
			int seperatorIndex = str.indexOf(HIGH_LOW_STRING_SEPARATOR);  // gets index of seperator 
			boolean containsSeperator = seperatorIndex >= 0; // makes sure the seperator is there 
		
			if(containsSeperator) // runs if it does contain the seperator
			{
				String highValueString = str.substring(0,seperatorIndex); // uses the substring
				String lowValueString = str.substring(seperatorIndex + 1); // 
			
				int highValue = Integer.parseInt(highValueString);
				int lowValue = Integer.parseInt(lowValueString);
			
			
				boolean lessThanSixGreaterThanZero = (highValue <= 6 && lowValue >= 0);
				boolean highGreaterThanLow = highValue >= lowValue;
			
				if(lessThanSixGreaterThanZero && highGreaterThanLow) // fi the high is greater than the low and they are in range
				{
				ishighLowString = true;
				}
			
			}
		}
		return ishighLowString;
	}
	
	
	public DominoHighLowImpl_Devaney(String highLowString)
	{
		assert isHighLowString(highLowString) : highLowString + "is not a valid highLowString!";
		
		int seperatorIndex = highLowString.indexOf(HIGH_LOW_STRING_SEPARATOR); 
		
		String highValueString = highLowString.substring(0,seperatorIndex);
		String lowValueString = highLowString.substring(seperatorIndex + 1);
		
		int highValue = Integer.parseInt(highValueString);
		int lowValue = Integer.parseInt(lowValueString);
		
		assert highValue <= MAXIMUM_PIP_COUNT && lowValue >= MINIMUM_PIP_COUNT : "The pip count values are out of range";
		
		this.highPipCount = highValue; 
		this.lowPipCount = lowValue;
		
		
	}
	
	
	public static final int INDEX_OF_SUM = 0;
	public static final int INDEX_OF_DIFFERENCE = 1;
	
	// helper method to check if sum difference values are in range
	public boolean isSumDifferenceInRange(int[] sumDifference) {
		boolean isSumDifference = false; 
		
		if(sumDifference != null) 
		{
			int[] possiblePips = {0,1, 2, 3, 4, 5, 6};
			
			
			for(int i = MINIMUM_PIP_COUNT; i <= MAXIMUM_PIP_COUNT; i++)
			{
				for(int j = MINIMUM_PIP_COUNT; j <= MAXIMUM_PIP_COUNT; j++)
				{
					int stableValue = possiblePips[i];
					int calculationValue = possiblePips[j];
					boolean sumTrue = (stableValue + calculationValue) == sumDifference[INDEX_OF_SUM];
					boolean differenceTrue = (stableValue - calculationValue) == sumDifference[INDEX_OF_DIFFERENCE]; 
					
					
					if(sumTrue && differenceTrue)
					{
						isSumDifference = true; 
					} 
				}
			}
			
		}
		
		return isSumDifference; 
	}
	
	//part of pre: sumDifference.length == 2
	//part of pre: sumDifference[INDEX_OF_SUM] >=
	// sumDifference[INDEX_OF_DIFFERENCE]
	public DominoHighLowImpl_Devaney(int[] sumDifference)
	{
		assert isSumDifferenceInRange(sumDifference) : sumDifference + " is not in range1";
		assert sumDifference.length == 2 : sumDifference + " has a length greater than 2"; 
		assert sumDifference[INDEX_OF_SUM] >= sumDifference[INDEX_OF_DIFFERENCE] : sumDifference + " has a smaller sum than difference";
		
		
		
		int[] possiblePips = {0,1, 2, 3, 4, 5, 6};
		int highPipCount = 0; 
		int lowPipCount = 0; 
		
		
		
		for(int i = MINIMUM_PIP_COUNT; i <= MAXIMUM_PIP_COUNT; i++)
		{
			for(int j = MINIMUM_PIP_COUNT; j <= MAXIMUM_PIP_COUNT; j++)
			{
				int stableValue = possiblePips[i];
				int calculationValue = possiblePips[j];
				boolean sumTrue = (stableValue + calculationValue) == sumDifference[INDEX_OF_SUM];
				boolean differenceTrue = (stableValue - calculationValue) == sumDifference[INDEX_OF_DIFFERENCE]; 
				
				
				if(sumTrue && differenceTrue)
				{
					highPipCount = stableValue; 
					lowPipCount = calculationValue;
					
					this.highPipCount = highPipCount; 
					this.lowPipCount = lowPipCount; 
					return;
				} 
			}
			
		}
		
	}
	
	
	//part of pre: 1<= highLowSet.size() <= 2
	//part of pre: ! highLowSet.contains(null)
	public DominoHighLowImpl_Devaney(Set<Integer> highLowSet)
	{
		assert highLowSet != null : "highLowSet cannot be null";
		assert 1 <= highLowSet.size() && highLowSet.size() <= 2 : highLowSet.size() + " is out of range for the size of the set!";
		assert !highLowSet.contains(null) : highLowSet + " contains null!";
		
		for (int pip : highLowSet) {
	        assert pip >= MINIMUM_PIP_COUNT && pip <= MAXIMUM_PIP_COUNT :
	            "Pip count out of range: " + pip;
	    }

		
		int highPipCount = 0; 
		int lowPipCount = 0; 
		
		if(highLowSet.size() == 1)
		{
			for(int value : highLowSet)
			{
				highPipCount = value; 
				lowPipCount = highPipCount; 
			}
			
		} else {
			Iterator<Integer> iterator = highLowSet.iterator();
			
			int valueOne = iterator.next();
			int valueTwo = iterator.next();
			
			highPipCount = Math.max(valueOne, valueTwo);
			lowPipCount = Math.min(valueOne, valueTwo);
		}
		
		
		
		this.highPipCount = highPipCount;
		this.lowPipCount = lowPipCount; 
	}
	
	
	@Override
	public int getHighPipCount() {
		// TODO Auto-generated method stub
		return highPipCount;
	}
	
	@Override
	public int getLowPipCount() {
		// TODO Auto-generated method stub
		return lowPipCount;
	}
}
