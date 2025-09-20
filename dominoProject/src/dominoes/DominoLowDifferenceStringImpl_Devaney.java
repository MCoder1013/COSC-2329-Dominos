package dominoes;

import java.util.List;

public class DominoLowDifferenceStringImpl_Devaney implements Domino
{
	private String lowDifferenceString;
	private static final char LOW_DIFFERENCE_DELIMITER = DominoRepresentationConstants.LOW_DIFFERENCE_DELIMITER;
	//pre: left to student
	//post: left to student
	public DominoLowDifferenceStringImpl_Devaney(int lowPlus8TimesHigh)
	{
		assert lowPlus8TimesHigh <= ((MAXIMUM_PIP_COUNT * 8) + MINIMUM_PIP_COUNT) : lowPlus8TimesHigh + " is too big"; 
		assert DominoHighLowSetImpl_Devaney.isLowPlus8TimesHighInteger(lowPlus8TimesHigh) : lowPlus8TimesHigh + " is not a valid lowPlus8TimesHighInteger";
		
		String lowDifferenceString = null; 
		int lowPipCount = 0; 
		int difference = 0; 
		int[] possiblePips = {0,1, 2, 3, 4, 5, 6}; 
		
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
					lowPipCount = minValue;
					difference = (maxValue - minValue);
					lowDifferenceString = Integer.toString(lowPipCount) + LOW_DIFFERENCE_DELIMITER + Integer.toString(difference);
				}
			}
		}
		this.lowDifferenceString = lowDifferenceString;
	}
	
	
	
	public static final int INDEX_OF_HIGH = 0;
	public static final int INDEX_OF_SUM = 1;
	
	
	public boolean isLowDifferenceList(List<Integer> highSum) {
		
		boolean isLowDifferenceList = false; 
		
		if(highSum != null)
		{
			int highPipCount = highSum.get(INDEX_OF_HIGH);
			int lowPipCount = (highSum.get(INDEX_OF_SUM) - highPipCount); // subtracts highPipCount from Sum to get the lowPipCount
			
			
			if(highPipCount <= MAXIMUM_PIP_COUNT && lowPipCount >= MINIMUM_PIP_COUNT)
			{
				isLowDifferenceList = true;
			}
			
		}
		return isLowDifferenceList; 
	}
	
	//pre: left to student
	//post: left to student
	public DominoLowDifferenceStringImpl_Devaney(List<Integer> highSum)
	{
			assert isLowDifferenceList(highSum) : highSum + " is not a valid lowDifferenceList";
		
			int highPipCount = highSum.get(INDEX_OF_HIGH);
			int lowPipCount = (highSum.get(INDEX_OF_SUM) - highPipCount); // subtracts highPipCount from Sum to get the lowPipCount
			int difference = (highPipCount - lowPipCount);
			String lowDifferenceString = null; 
			
			lowDifferenceString = Integer.toString(lowPipCount) + LOW_DIFFERENCE_DELIMITER + Integer.toString(difference);
			this.lowDifferenceString = lowDifferenceString; 
	}
	@Override
	public int getHighPipCount() {
		// TODO Auto-generated method stub
		
		int delimiterIndex = lowDifferenceString.indexOf(LOW_DIFFERENCE_DELIMITER); // aquires delimiter index to use for substrings later
		String lowPipCountString = lowDifferenceString.substring(0, delimiterIndex); // using delimiter index gets the lowPip in string form 
		String differenceString = lowDifferenceString.substring(delimiterIndex + 1, lowDifferenceString.length()); // using delimiter index gets the difference in string form 
		int lowPipCount = Integer.parseInt(lowPipCountString); // turns strings into ints
		int difference = Integer.parseInt(differenceString);
		
		int highPipCount = difference + lowPipCount; // calculates highPipcount
		
		
		return highPipCount;
	}
	@Override
	public int getLowPipCount() {
		// TODO Auto-generated method stub
		
		int delimiterIndex = lowDifferenceString.indexOf(LOW_DIFFERENCE_DELIMITER);
		String lowPipCountString = lowDifferenceString.substring(0, delimiterIndex);
		int lowPipCount = Integer.parseInt(lowPipCountString);
		
		return lowPipCount;
	}
}