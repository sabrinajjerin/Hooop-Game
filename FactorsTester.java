import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Test;class FactorsTester {

    @Test
    void testPerfect1()
    {    
        // TEST 1: should throw the exception because the parameter value is less than 1
        assertThrows(IllegalArgumentException.class, () -> FactorsUtility.perfect(0));
    }
    
    @Test
    void testPerfect2()
    {    
        // TEST 2: should succeed because 1 is a valid parameter value, but is not a perfect number
        assertFalse(FactorsUtility.perfect(1));
    }
    
    @Test
    void testPerfect3()
    {    
        // TEST 3: should succeed because 6 is a valid parameter value, and is a perfect number
        assertTrue(FactorsUtility.perfect(6));
    }
    
    @Test
    void testPerfect4()
    {    
        // TEST 4: should succeed because 7 is a valid parameter value, but is not a perfect number
        // I've coded this using assertEquals to show that there's often more than one way to write a test 
        boolean expected = false;
        assertEquals(expected, FactorsUtility.perfect(7));
    }
    
    @Test
    void testGetFactors1() {
    	//Test 1: Should succeed because 1 is the only factor of 2 that isn't 2 itself
    	ArrayList<Integer> expected = new ArrayList<Integer>();
    	expected.add(1);
    	assertEquals(expected, FactorsUtility.getFactors(2));
    }
    
    @Test
    void testGetFactors2() {
    	//Test 2: Should succeed because there are no factors of 1 besides 1 itself
    	ArrayList<Integer> expected = new ArrayList<Integer>(); //Creates an empty list
    	assertEquals(expected, FactorsUtility.getFactors(1));
    }
    
    @Test
    void testGetFactors3() {
    	//Test 3: Should succeed because both arrayLists should be empty. 
    	//Since there are an infinite number of factors for 0, the arrayList will be empty because it's impossible to fully represent
    	ArrayList<Integer> expected = new ArrayList<Integer>(); //Creates an empty list
    	int expectedLength = expected.size();
    	ArrayList<Integer> results = FactorsUtility.getFactors(0);
    	int resultsLength = results.size();
    	assertEquals(expectedLength, resultsLength);
    }
    
    @Test
    void testGetFactors4() {
    	//Test 4: Should throw an exception because the parameter value is less than 0
    	assertThrows(IllegalArgumentException.class, () -> FactorsUtility.getFactors(-1));
    }
    
    @Test
    void testGetFactors5() {
    	//Test 5: Should succeed because the factors of 12 are 1, 2, 3, 4, and 6
    	ArrayList<Integer> expected = new ArrayList<Integer>();
    	expected.add(1);
    	expected.add(2);
    	expected.add(3);
    	expected.add(4);
    	expected.add(6);
    	assertEquals(expected, FactorsUtility.getFactors(12));
    }
    
    @Test
    void testFactor1() {
    	//Test 1: Should succeed because 50 is a factor of 100
    	assertTrue(FactorsUtility.factor(100, 50));
    }
    
    @Test
    void testFactor2() {
    	//Test 2: Should succeed because 51 is not a factor of 100
    	assertFalse(FactorsUtility.factor(100, 51));
    }
    
    @Test
    void testFactor3() {
    	//Test 3: Should throw an exception because parameter value b is less than 1
    	assertThrows(IllegalArgumentException.class, () -> FactorsUtility.factor(100, 0));
    }
    
    @Test
    void testFactor4() {
    	//Test 4: Should throw an exception because parameter value a is less than 0
    	assertThrows(IllegalArgumentException.class, () -> FactorsUtility.factor(-100, 1));
    }
    
    @Test
    void testFactor5() {
    	//Test 5: Should succeed because 1 is a factor of 0 (0 % 1 = 0)
    	assertTrue(FactorsUtility.factor(0, 1));
    }
    
    


}
