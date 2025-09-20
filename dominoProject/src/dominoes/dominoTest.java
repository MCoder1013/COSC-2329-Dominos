package dominoes;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class dominoTest {

	public static void main(String[] args) {
//        test_constructorHighLow();
//        System.out.println();
        test_constructorSumDifference();
        System.out.println();
//        test_constructorLowPlus8TimesHigh();
//        System.out.println();
//        test_isLowPlus8TimesHighInteger();
//        System.out.println();
//        test_isSumDifferenceString();
		
//		testLowDifferenceString();
//		
//		
//        System.out.println();
//        test_constructorSumDifference2();
//        System.out.println();
//        
//        System.out.println();
//        test_isHighLowString();
//        System.out.println();
//        test_constructorFromSet();
//        
//        System.out.println();
//        test_constructorHighLow2();
//        
		
		
    }
    
    private static void test_constructorHighLow() {
        System.out.println("Testing Constructor with high and low values:");
        DominoHighLowSetImpl_Devaney domino1 = new DominoHighLowSetImpl_Devaney(7, 3);
        int high = domino1.getHighPipCount();
        int low = domino1.getLowPipCount();
        
        System.out.println("domino1.getHighPipCount() = " + high + ": should equal 5");
        System.out.println("domino1.getLowPipCount() = " + low + ": should equal 3");
    }
    
    private static void test_constructorSumDifference() {
        System.out.println("Testing Constructor with sum and difference string:");
        DominoHighLowSetImpl_Devaney domino2 = new DominoHighLowSetImpl_Devaney("10,3");
        int high = domino2.getHighPipCount();
        int low = domino2.getLowPipCount();
        
        System.out.println("domino2.getHighPipCount() = " + high + ": should equal 4");
        System.out.println("domino2.getLowPipCount() = " + low + ": should equal 3");
    }
    
    private static void test_constructorLowPlus8TimesHigh() {
        System.out.println("Testing Constructor with low + 8 * high:");
        DominoHighLowSetImpl_Devaney domino3 = new DominoHighLowSetImpl_Devaney(54);
        int high = domino3.getHighPipCount();
        int low = domino3.getLowPipCount();
        
        System.out.println("domino3.getHighPipCount() = " + high + ": should equal 2");
        System.out.println("domino3.getLowPipCount() = " + low + ": should equal 6");
    }
    
    private static void test_isLowPlus8TimesHighInteger() {
        System.out.println("Testing isLowPlus8TimesHighInteger method:");
        boolean result = DominoHighLowSetImpl_Devaney.isLowPlus8TimesHighInteger(56);
        System.out.println("isLowPlus8TimesHighInteger(6 + 8 * 2) = " + result + ": should equal true");
        
        result = DominoHighLowSetImpl_Devaney.isLowPlus8TimesHighInteger(99);
        System.out.println("isLowPlus8TimesHighInteger(99) = " + result + ": should equal false");
    }
    
    private static void test_isSumDifferenceString() {
        System.out.println("Testing isSumDifferenceString method:");
        boolean result = DominoHighLowSetImpl_Devaney.isSumDifferenceString("7,1");
        System.out.println("isSumDifferenceString(\"7,1\") = " + result + ": should equal true");
        
        result = DominoHighLowSetImpl_Devaney.isSumDifferenceString("10,2");
        System.out.println("isSumDifferenceString(\"10,2\") = " + result + ": should equal false");
    }
    
    private static void testLowDifferenceString() {
    	
    	List<Integer> myList = new ArrayList<>();
        myList.add(10);
        myList.add(12);
    	DominoLowDifferenceStringImpl_Devaney domino5 = new DominoLowDifferenceStringImpl_Devaney(myList);
    	int high = domino5.getHighPipCount();
        int low = domino5.getLowPipCount();
        
        System.out.println("domino3.getHighPipCount() = " + high + ": should equal 2");
        System.out.println("domino3.getLowPipCount() = " + low + ": should equal 6");
    }
    
    private static void test_constructorHighLow2() {
        System.out.println("Testing Constructor with high and low values:");
        DominoHighLowImpl_Devaney domino1 = new DominoHighLowImpl_Devaney(10, 3);
        int high = domino1.getHighPipCount();
        int low = domino1.getLowPipCount();

        System.out.println("domino1.getHighPipCount() = " + high + ": should equal 5");
        System.out.println("domino1.getLowPipCount() = " + low + ": should equal 3");
    }

    private static void test_constructorSumDifference2() {
        System.out.println("Testing Constructor with sum and difference:");
        int[] sumDifference = {7, 1}; // Sum = 7, Difference = 1
        DominoHighLowImpl_Devaney domino2 = new DominoHighLowImpl_Devaney(sumDifference);
        int high = domino2.getHighPipCount();
        int low = domino2.getLowPipCount();

        System.out.println("domino2.getHighPipCount() = " + high + ": should equal 4");
        System.out.println("domino2.getLowPipCount() = " + low + ": should equal 3");
    }

   

    private static void test_isHighLowString() {
        System.out.println("Testing isHighLowString:");
        String validString = "2:3";
        String invalidString = null;
        
        boolean isValid = DominoHighLowImpl_Devaney.isHighLowString(validString);
        boolean isInvalid = DominoHighLowImpl_Devaney.isHighLowString(invalidString);

        System.out.println("isHighLowString(validString) = " + isValid + ": should equal true");
        System.out.println("isHighLowString(invalidString) = " + isInvalid + ": should equal false");
    }

    private static void test_constructorFromSet() {
        System.out.println("Testing Constructor with Set:");
        Set<Integer> highLowSet1 = Set.of(5, 3);
        Set<Integer> highLowSet2 = Set.of(4); // A single value should duplicate it
        
        DominoHighLowImpl_Devaney domino4 = new DominoHighLowImpl_Devaney(highLowSet1);
        DominoHighLowImpl_Devaney domino5 = new DominoHighLowImpl_Devaney(highLowSet2);

        int high1 = domino4.getHighPipCount();
        int low1 = domino4.getLowPipCount();
        int high2 = domino5.getHighPipCount();
        int low2 = domino5.getLowPipCount();

        System.out.println("domino4.getHighPipCount() = " + high1 + ": should equal 5");
        System.out.println("domino4.getLowPipCount() = " + low1 + ": should equal 3");
        System.out.println("domino5.getHighPipCount() = " + high2 + ": should equal 4");
        System.out.println("domino5.getLowPipCount() = " + low2 + ": should equal 4");
    }
    
    
    
}
