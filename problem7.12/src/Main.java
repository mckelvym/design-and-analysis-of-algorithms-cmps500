import java.util.Calendar;


public class Main {

	/**
	 * Let T be a sort array of distinct ints, some may be negative. 
	 * Give an alg that can find an index i s.t. i<=1<=n and T[i] = i, if it exists. It should take O(log(n)) in the worst case.

	 */
	public static void main(String[] args) {
		int T[] = {0, -1, 2, 6, 7, 9};
		//             1  2  3  4  5
		System.out.println("Found: " + Main.findIt(T, 1, T.length - 1));
	}
	
	public static int findIt(int T[], int start, int end){
		System.out.println("Start=" + start + " end=" + end);
		int i = (int) Math.floor((start+end)/2);
		System.out.println("Start=" + start + " end=" + end + " i=" + i);
		if (T[i] == i)
			return i;
		else if (start == end)
			return 0;
		else if (T[i] > i)
			return Main.findIt(T, start, i);
		else
			return findIt(T, i+1, end);
	}

}
