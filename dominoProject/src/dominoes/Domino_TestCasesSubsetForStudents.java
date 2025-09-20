package dominoes;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.Test;

import dominoes.Domino;
import dominoes.DominoHighLowImpl_Skeleton;
import dominoes.DominoHighLowSetImpl_Skeleton;
import dominoes.DominoLowDifferenceStringImpl_Skeleton;
import dominoes.DominoRepresentationConstants;

/**
 * @author kart
 *
 */
public class Domino_TestCasesSubsetForStudents
{	
	public static final String PACKAGE_NAME = "dominoes";
	public static final String PREFIX_HIGH_LOW = "DominoHighLow";
	public static final String PREFIX_HIGH_LOW_SET = "DominoHighLowSet";
	public static final String PREFIX_LOW_DIFFERENCE_STRING = "DominoLowDifferenceString";
	public static final String SUFFIX = "";
	protected Domino domino_STUDENT;
	protected static String TEST_GOAL_MESSAGE;
	
	protected static final int MINIMUM_PIP_COUNT = Domino.MINIMUM_PIP_COUNT;
	protected static final int MAXIMUM_PIP_COUNT = Domino.MAXIMUM_PIP_COUNT;
	
	protected static final char HIGH_LOW_STRING_SEPARATOR = DominoRepresentationConstants.HIGH_LOW_STRING_SEPARATOR;
	protected static final char SUM_DIFFERENCE_DELIMITER = DominoRepresentationConstants.SUM_DIFFERENCE_DELIMITER;
	protected static final char LOW_DIFFERENCE_DELIMITER = DominoRepresentationConstants.LOW_DIFFERENCE_DELIMITER;
	
	protected void setHighLowImpl_STUDENT(int highPipCount, int lowPipCount)
	{
		domino_STUDENT = new DominoHighLowImpl_Devaney(highPipCount, lowPipCount);
	}
	
	protected void setHighLowImpl_STUDENT(String highLowString)
	{
		domino_STUDENT = new DominoHighLowImpl_Devaney(highLowString);
	}
	
	protected void setHighLowImpl_STUDENT(int[] sumDifference)
	{
		domino_STUDENT = new DominoHighLowImpl_Devaney(sumDifference);
	}
	
	protected void setHighLowImpl_STUDENT(Set<Integer> highLowSet)
	{
		domino_STUDENT = new DominoHighLowImpl_Devaney(highLowSet);
	}
	
	protected void setHighLowSetImpl_STUDENT(int highPipCount, int lowPipCount)
	{
		domino_STUDENT = new DominoHighLowSetImpl_Devaney(highPipCount, lowPipCount);
	}
	
	protected void setHighLowSetImpl_STUDENT(String sumDifferenceString)
	{
		domino_STUDENT = new DominoHighLowSetImpl_Devaney(sumDifferenceString);
	}
	
	protected void setHighLowSetImpl_STUDENT(int lowPlus8TimesHigh)
	{
		domino_STUDENT = new DominoHighLowSetImpl_Devaney(lowPlus8TimesHigh);
	}
	
	protected void setLowDifferenceStringImpl_STUDENT(int lowPlus8TimesHigh)
	{
		domino_STUDENT = new DominoLowDifferenceStringImpl_Devaney(lowPlus8TimesHigh);
	}
	
	protected void setLowDifferenceStringImpl_STUDENT(List<Integer> highSum)
	{
		domino_STUDENT = new DominoLowDifferenceStringImpl_Devaney(highSum);
	}
	
////	@Points(value=8)
//	@Test
//	public void testHighLowImpl_High5Low3() // CHECK 
//	{
//		final int HIGH_CANDIDATE = 5;
//		final int LOW_CANDIDATE = 1;
//		TEST_GOAL_MESSAGE = "Get getHighPipCount() and getLowPipCount() correct or throw an AssertionError if HIGH_CANDIDATE = " + HIGH_CANDIDATE + " and LOW_CANDIDATE = " + LOW_CANDIDATE + " are no good.";
//		boolean isHighCandidateInRange = (MINIMUM_PIP_COUNT <= HIGH_CANDIDATE) && (HIGH_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateInRange = (MINIMUM_PIP_COUNT <= LOW_CANDIDATE) && (LOW_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateLessThanHighCandidate = (LOW_CANDIDATE <= HIGH_CANDIDATE);
//		
//		if(isHighCandidateInRange && isLowCandidateInRange && isLowCandidateLessThanHighCandidate)
//		{
//			final int HIGH = HIGH_CANDIDATE;
//			final int LOW = LOW_CANDIDATE;
//			setHighLowImpl_STUDENT(HIGH, LOW);
//			assertEquals(HIGH_CANDIDATE, domino_STUDENT.getHighPipCount());
//			assertEquals(LOW_CANDIDATE, domino_STUDENT.getLowPipCount());
//		}
//		else
//		{
//			try
//			{
//				setHighLowImpl_STUDENT(HIGH_CANDIDATE, LOW_CANDIDATE);
//				throw new RuntimeException("AssertionError was not thrown: " + domino_STUDENT);
//			}
//			catch(AssertionError ae)
//			{
//				System.out.println("AssertionError CAUGHT highLowIMPL");
//				//THIS IS CORRECT BEHAVIOR
//			}
//		}
//	}
	
//	@Points(value=7)
//	@Test
//	public void testHighLowImpl_High5Low3String() // CHECK 
//	{
//		final int HIGH_CANDIDATE = 6;
//		final int LOW_CANDIDATE = 3;
//		TEST_GOAL_MESSAGE = "Get getHighPipCount() and getLowPipCount() correct or throw an AssertionError if HIGH_CANDIDATE = " + HIGH_CANDIDATE + " and LOW_CANDIDATE = " + LOW_CANDIDATE + " are no good.";
//		boolean isHighCandidateInRange = (MINIMUM_PIP_COUNT <= HIGH_CANDIDATE) && (HIGH_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateInRange = (MINIMUM_PIP_COUNT <= LOW_CANDIDATE) && (LOW_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateLessThanHighCandidate = (LOW_CANDIDATE <= HIGH_CANDIDATE);
//		
//		if(isHighCandidateInRange && isLowCandidateInRange && isLowCandidateLessThanHighCandidate)
//		{
//			final int HIGH = HIGH_CANDIDATE;
//			final int LOW = LOW_CANDIDATE;
//			String highLowString = "" + HIGH + DominoRepresentationConstants.HIGH_LOW_STRING_SEPARATOR + LOW;
//			setHighLowImpl_STUDENT(highLowString);
//			assertEquals(HIGH_CANDIDATE, domino_STUDENT.getHighPipCount());
//			assertEquals(LOW_CANDIDATE, domino_STUDENT.getLowPipCount());
//		}
//		else
//		{
//			try
//			{
//				String highLowString = "" + HIGH_CANDIDATE + DominoRepresentationConstants.HIGH_LOW_STRING_SEPARATOR + LOW_CANDIDATE;
//				setHighLowImpl_STUDENT(highLowString);
//				throw new RuntimeException("AssertionError was not thrown: " + domino_STUDENT);
//			}
//			catch(AssertionError ae)
//			{
//				System.out.println("AssertionError CAUGHT HIGHLOWSTRING");
//				//THIS IS CORRECT BEHAVIOR
//			}
//		}
//	}
	
//	@Points(value=7)
//	@Test
//	public void testHighLowImpl_Sum6Difference2String() // CHECK 
//	{
//		final int SUM_CANDIDATE = 10;
//		final int DIFFERENCE_CANDIDATE = 2;
//		TEST_GOAL_MESSAGE = "Get getHighPipCount() and getLowPipCount() correct or throw an AssertionError if SUM_CANDIDATE = " + SUM_CANDIDATE + " and DIFFERENCE_CANDIDATE = " + DIFFERENCE_CANDIDATE + " are no good.";
//		final int HIGH_CANDIDATE = 6;
//		final int LOW_CANDIDATE = 4;
//		boolean isHighCandidateInRange = (MINIMUM_PIP_COUNT <= HIGH_CANDIDATE) && (HIGH_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateInRange = (MINIMUM_PIP_COUNT <= LOW_CANDIDATE) && (LOW_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateLessThanHighCandidate = (LOW_CANDIDATE <= HIGH_CANDIDATE);
//		
//		if(isHighCandidateInRange && isLowCandidateInRange && isLowCandidateLessThanHighCandidate)
//		{
//			final int HIGH = HIGH_CANDIDATE;
//			final int LOW = LOW_CANDIDATE;
//			int[] sumDifference = new int[]{SUM_CANDIDATE, DIFFERENCE_CANDIDATE};
//			setHighLowImpl_STUDENT(sumDifference);
//			assertEquals(HIGH_CANDIDATE, domino_STUDENT.getHighPipCount());
//			assertEquals(LOW_CANDIDATE, domino_STUDENT.getLowPipCount());
//		}
//		else
//		{
//			try
//			{
//				int[] sumDifference = new int[]{SUM_CANDIDATE, DIFFERENCE_CANDIDATE};
//				setHighLowImpl_STUDENT(sumDifference);
//				throw new RuntimeException("AssertionError was not thrown: " + domino_STUDENT);
//			}
//			catch(AssertionError ae)
//			{
//				System.out.println("AssertionError CAUGHT SUMDIFFERENCESTRING");
//				//THIS IS CORRECT BEHAVIOR
//			}
//		}
//	}
//	
//	@Points(value=7)
//	@Test
//	public void testHighLowImpl_High5Low0Set()  // CHECK
//	{
//		final int HIGH_CANDIDATE = 6;
//		final int LOW_CANDIDATE = 1;
//		TEST_GOAL_MESSAGE = "Get getHighPipCount() and getLowPipCount() correct or throw an AssertionError if HIGH_CANDIDATE = " + HIGH_CANDIDATE + " and LOW_CANDIDATE = " + LOW_CANDIDATE + " are no good.";
//		boolean isHighCandidateInRange = (MINIMUM_PIP_COUNT <= HIGH_CANDIDATE) && (HIGH_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateInRange = (MINIMUM_PIP_COUNT <= LOW_CANDIDATE) && (LOW_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateLessThanHighCandidate = (LOW_CANDIDATE <= HIGH_CANDIDATE);
//		
//		if(isHighCandidateInRange && isLowCandidateInRange && isLowCandidateLessThanHighCandidate)
//		{
//			final int HIGH = HIGH_CANDIDATE;
//			final int LOW = LOW_CANDIDATE;
//			Set<Integer> highLowSet = new HashSet<Integer>(Arrays.asList(new Integer[]{HIGH, LOW}));
//			setHighLowImpl_STUDENT(highLowSet);
//			assertEquals(HIGH, domino_STUDENT.getHighPipCount());
//			assertEquals(LOW, domino_STUDENT.getLowPipCount());
//		}
//		else
//		{
//			try
//			{
//				Set<Integer> highLowSet = new HashSet<Integer>(Arrays.asList(new Integer[]{HIGH_CANDIDATE, LOW_CANDIDATE}));
//				setHighLowImpl_STUDENT(highLowSet);
//				throw new RuntimeException("AssertionError was not thrown: " + domino_STUDENT);
//			}
//			catch(AssertionError ae)
//			{
//				System.out.println("AssertionError CAUGHT HIGHLOWSET");
//				//THIS IS CORRECT BEHAVIOR
//			}
//		}
//	}
	
//	@Points(value=7)
//	@Test
//	public void testHighLowSetImpl_High6Low1() // CHECK 
//	{
//		final int HIGH_CANDIDATE = 5;
//		final int LOW_CANDIDATE = 0;
//		TEST_GOAL_MESSAGE = "Get getHighPipCount() and getLowPipCount() correct or throw an AssertionError if HIGH_CANDIDATE = " + HIGH_CANDIDATE + " and LOW_CANDIDATE = " + LOW_CANDIDATE + " are no good.";
//		boolean isHighCandidateInRange = (MINIMUM_PIP_COUNT <= HIGH_CANDIDATE) && (HIGH_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateInRange = (MINIMUM_PIP_COUNT <= LOW_CANDIDATE) && (LOW_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateLessThanHighCandidate = (LOW_CANDIDATE <= HIGH_CANDIDATE);
//		
//		if(isHighCandidateInRange && isLowCandidateInRange && isLowCandidateLessThanHighCandidate)
//		{
//			final int HIGH = HIGH_CANDIDATE;
//			final int LOW = LOW_CANDIDATE;
//			setHighLowSetImpl_STUDENT(HIGH, LOW);
//			assertEquals(HIGH_CANDIDATE, domino_STUDENT.getHighPipCount());
//			assertEquals(LOW_CANDIDATE, domino_STUDENT.getLowPipCount());
//		}
//		else
//		{
//			try
//			{
//				setHighLowSetImpl_STUDENT(HIGH_CANDIDATE, LOW_CANDIDATE);
//				throw new RuntimeException("AssertionError was not thrown: " + domino_STUDENT);
//			}
//			catch(AssertionError ae)
//			{
//				System.out.println("AssertionError CAUGHT HIGHLOW SET IMPL");
//				//THIS IS CORRECT BEHAVIOR
//			}
//		}
//	}
//	
//	@Points(value=7)
//	@Test
//	public void testHighLowSetImpl_Sum7Difference1() // CHECK
//	{
//		final int SUM_CANDIDATE = 8;
//		final int DIFFERENCE_CANDIDATE = 4;
//		TEST_GOAL_MESSAGE = "Get getHighPipCount() and getLowPipCount() correct or throw an AssertionError if SUM_CANDIDATE = " + SUM_CANDIDATE + " and DIFFERENCE_CANDIDATE = " + DIFFERENCE_CANDIDATE + " are no good.";
//		final int HIGH_CANDIDATE = 6;
//		final int LOW_CANDIDATE = 2;
//		boolean isHighCandidateInRange = (MINIMUM_PIP_COUNT <= HIGH_CANDIDATE) && (HIGH_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateInRange = (MINIMUM_PIP_COUNT <= LOW_CANDIDATE) && (LOW_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateLessThanHighCandidate = (LOW_CANDIDATE <= HIGH_CANDIDATE);
//		
//		if(isHighCandidateInRange && isLowCandidateInRange && isLowCandidateLessThanHighCandidate)
//		{
//			final int HIGH = HIGH_CANDIDATE;
//			final int LOW = LOW_CANDIDATE;
//			final int SUM = SUM_CANDIDATE;
//			final int DIFFERENCE = DIFFERENCE_CANDIDATE;
//			String sumDifferenceString = "" + SUM + DominoRepresentationConstants.SUM_DIFFERENCE_DELIMITER + DIFFERENCE;
//			setHighLowSetImpl_STUDENT(sumDifferenceString);
//			assertEquals(HIGH, domino_STUDENT.getHighPipCount());
//			assertEquals(LOW, domino_STUDENT.getLowPipCount());
//		}
//		else
//		{
//			try
//			{
//				String sumDifferenceString = "" + SUM_CANDIDATE + DominoRepresentationConstants.SUM_DIFFERENCE_DELIMITER + DIFFERENCE_CANDIDATE;
//				setHighLowSetImpl_STUDENT(sumDifferenceString);
//				throw new RuntimeException("AssertionError was not thrown: " + domino_STUDENT);
//			}
//			catch(AssertionError ae)
//			{
//				System.out.println("AssertionError CAUGHT SUM DIFFERENCE SET");
//				//THIS IS CORRECT BEHAVIOR
//			}
//		}
//	}
	
//	@Points(value=7)
//	@Test
//	public void testHighLowSetImpl_LowPlus8TimesHigh42() // CHECK 
//	{
//		final int LOW_PLUS_8_TIMES_HIGH_CANDIDATE = 45;
//		TEST_GOAL_MESSAGE = "Get getHighPipCount() and getLowPipCount() correct or throw an AssertionError if LOW_PLUS_8_TIMES_HIGH = " + LOW_PLUS_8_TIMES_HIGH_CANDIDATE + " is no good.";
//		final int HIGH_CANDIDATE = 6;
//		final int LOW_CANDIDATE = 2;
//		boolean isHighCandidateInRange = (MINIMUM_PIP_COUNT <= HIGH_CANDIDATE) && (HIGH_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateInRange = (MINIMUM_PIP_COUNT <= LOW_CANDIDATE) && (LOW_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateLessThanHighCandidate = (LOW_CANDIDATE <= HIGH_CANDIDATE);
//		
//		if(isHighCandidateInRange && isLowCandidateInRange && isLowCandidateLessThanHighCandidate)
//		{
//			final int HIGH = HIGH_CANDIDATE;
//			final int LOW = LOW_CANDIDATE;
//			final int LOW_PLUS_8_TIMES_HIGH = LOW_PLUS_8_TIMES_HIGH_CANDIDATE;
//			setHighLowSetImpl_STUDENT(LOW_PLUS_8_TIMES_HIGH);
//			assertEquals(HIGH, domino_STUDENT.getHighPipCount());
//			assertEquals(LOW, domino_STUDENT.getLowPipCount());
//		}
//		else
//		{
//			try
//			{
//				setHighLowSetImpl_STUDENT(LOW_PLUS_8_TIMES_HIGH_CANDIDATE);
//				throw new RuntimeException("AssertionError was not thrown: " + domino_STUDENT);
//			}
//			catch(AssertionError ae)
//			{
//				System.out.println("AssertionError CAUGHT LOWPLUS*TIMESHIGH SET IMPL");
//				//THIS IS CORRECT BEHAVIOR
//			}
//		}
//	}
	
//	@Points(value=7)
//	@Test
//	public void testLowDifferenceStringImpl_LowPlus8TimesHigh0()
//	{
//		final int LOW_PLUS_8_TIMES_HIGH_CANDIDATE = 100;
//		TEST_GOAL_MESSAGE = "Get getHighPipCount() and getLowPipCount() correct or throw an AssertionError if LOW_PLUS_8_TIMES_HIGH = " + LOW_PLUS_8_TIMES_HIGH_CANDIDATE + " is no good.";
//		final int HIGH_CANDIDATE = 4;
//		final int LOW_CANDIDATE = 2;
//		boolean isHighCandidateInRange = (MINIMUM_PIP_COUNT <= HIGH_CANDIDATE) && (HIGH_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateInRange = (MINIMUM_PIP_COUNT <= LOW_CANDIDATE) && (LOW_CANDIDATE <= MAXIMUM_PIP_COUNT);
//		boolean isLowCandidateLessThanHighCandidate = (LOW_CANDIDATE <= HIGH_CANDIDATE);
//		
//		if(isHighCandidateInRange && isLowCandidateInRange && isLowCandidateLessThanHighCandidate)
//		{
//			final int HIGH = HIGH_CANDIDATE;
//			final int LOW = LOW_CANDIDATE;
//			final int LOW_PLUS_8_TIMES_HIGH = LOW_PLUS_8_TIMES_HIGH_CANDIDATE;
//			setHighLowSetImpl_STUDENT(LOW_PLUS_8_TIMES_HIGH);
//			assertEquals(HIGH, domino_STUDENT.getHighPipCount());
//			assertEquals(LOW, domino_STUDENT.getLowPipCount());
//		}
//		else
//		{
//			try
//			{
//				setHighLowSetImpl_STUDENT(LOW_PLUS_8_TIMES_HIGH_CANDIDATE);
//				throw new RuntimeException("AssertionError was not thrown: " + domino_STUDENT);
//			}
//			catch(AssertionError ae)
//			{
//				System.out.println("AssertionError CAUGHT LOW PLUS * TIMES HIGH STRING IMPL");
//				//THIS IS CORRECT BEHAVIOR
//			}
//		}
//	}
//	
	@Points(value=7)
	@Test
	public void testLowDifferenceStringImpl_high3Sum3()
	{
		final int HIGH_CANDIDATE = 6;
		final int SUM_CANDIDATE = 8;
		TEST_GOAL_MESSAGE = "Get getHighPipCount() and getLowPipCount() correct or throw an AssertionError if HIGH_CANDIDATE = " + HIGH_CANDIDATE + " and SUM_CANDIDATE = " + SUM_CANDIDATE + " are no good.";
		final int LOW_CANDIDATE = 2;
		boolean isHighCandidateInRange = (MINIMUM_PIP_COUNT <= HIGH_CANDIDATE) && (HIGH_CANDIDATE <= MAXIMUM_PIP_COUNT);
		boolean isLowCandidateInRange = (MINIMUM_PIP_COUNT <= LOW_CANDIDATE) && (LOW_CANDIDATE <= MAXIMUM_PIP_COUNT);
		boolean isLowCandidateLessThanHighCandidate = (LOW_CANDIDATE <= HIGH_CANDIDATE);
		
		if(isHighCandidateInRange && isLowCandidateInRange && isLowCandidateLessThanHighCandidate)
		{
			final int HIGH = HIGH_CANDIDATE;
			final int SUM = SUM_CANDIDATE;
			final int LOW = LOW_CANDIDATE;
			List<Integer> highSumList = Arrays.asList(new Integer[]{HIGH, SUM});
			setLowDifferenceStringImpl_STUDENT(highSumList);
			assertEquals(HIGH_CANDIDATE, domino_STUDENT.getHighPipCount());
			assertEquals(LOW_CANDIDATE, domino_STUDENT.getLowPipCount());
		}
		else
		{
			try
			{
				List<Integer> highSumList = Arrays.asList(new Integer[]{HIGH_CANDIDATE, SUM_CANDIDATE});
				setLowDifferenceStringImpl_STUDENT(highSumList);
				throw new RuntimeException("AssertionError was not thrown: " + domino_STUDENT);
			}
			catch(AssertionError ae)
			{
				System.out.println("AssertionError CAUGHT HIGHSUM STRING IMPL");
				//THIS IS CORRECT BEHAVIOR
			}
		}
	}
}