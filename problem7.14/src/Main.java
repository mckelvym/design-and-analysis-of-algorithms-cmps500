/**
 * 
 */

/**
 * @author mark
 *
 */
public class Main {

	/**
	 * 
	 */
	public Main() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) {
	}
	
	
	public static final int empty = -1;
	
//	8	10	12	15	89	90	1	2	8	78	79	91
//	1	10	12	15	89	90	8	2	8	78	79	91
//	1	2	12	15	89	90	8	10	8	78	79	91
//	1	2	8	15	89	90	8	10	12	78	79	91
//	1	2	8	8	89	90	15	10	12	78	79	91
//	1	2	8	8	10	90	15	89	12	78	79	91
//	1	2	8	8	10	12	15	89	90	78	79	91
//	1	2	8	8	10	12	15	78	79	89	90	91
	
//	2	3	4	5	1	2	3	4
//	1	3	4	5	2	2	3	4
//	1	2	4	5	2	3	3	4
//	1	2	3	5	2	3	4	4
//	1	2	3	4	2	3	4	5
	
	public static boolean sort(int[] T){
		int n = T.length - 1;
		int i = 1;
		int j = n/2+1;
		while (i <= n){
			Main.print(T);
			System.out.println("T[" + i + "]=" + T[i] + " T[" + j + "]=" + T[j]);
			if (T[i] > T[j] && i < j){
				System.out.println("C1");
				Main.swap(T, i, j);
				j++;
			}
			else if (i <= n/2){
				System.out.println("C2");
				j = n/2+1;
				if (T[i] > T[j]){
					Main.swap(T, i, j);	
					j++;
				}
			}
			else if (i == n && T[i] < T[i-1]){
				
				System.out.println("C3");
				Main.swap(T, i, i-1);
			}
			i++;
		}
		Main.print(T);
		
		int val = 0;
		for (int i1 = 0; i1 < T.length; i1++){
			if (val <= T[i1])
				val = T[i1];
			else
				return false;
		}
		return true;
	}
	
	public static void swap(int[] T, int i, int j){
		int x = T[i];
		T[i] = T[j];
		T[j] = x;
	}
	
	public static void print(int[] T){
		for (int i = 1; i < T.length; i++){
			System.out.print(T[i] + "\t");
		}
		System.out.println("");
	}	
}




