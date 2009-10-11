import junit.framework.TestCase;

/**
 * 
 */

/**
 * @author mark
 *
 */
public class MainTest extends TestCase {

	public void test1(){
		int[] T = {0,2,3,4,5,1,2,3,4};
//		int[] T = {0,1,2,3,4,2,3,4,5};
		assertTrue(Main.sort(T));		
	}
	
	public void test2(){
		int[] T = {0,1,1,3,4,5,2,3,5,6,9};
		assertTrue(Main.sort(T));
	}
	
	public void test3(){
		int[] T = {0,8,10,12,15,89,90,1,2,8,78,79,91};
		assertTrue(Main.sort(T));
	}
	
	public void test4(){
		int[] T = {0,8,10,12,15,89,90,1,2,8,78,79,89};
		assertTrue(Main.sort(T));
	}
}
