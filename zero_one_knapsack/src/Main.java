
public class Main {

	/**
	 * @param args
	 * @throws Exception 
	 */
	public static void main(String[] args) throws Exception {
		new Main();
	}
	
	public Main() throws Exception{
//		int w[] = {1,2,5,6,7};
//		int v[] = {1,6,18,22,28};
//		int c = 11;

		int w[] = {8, 8, 9, 10, 15, 15};
		int v[] = {16, 15, 15, 15, 20, 18};
		int c = 46;

		int V[][] = this.dynamicProgrammingKnapsack(w, v, c);
		
		this.printKnapsack(V, v.length, 0, c);
		System.out.println("");
		
		this.printKnapsack(V, v.length, 0, 14);
		System.out.println("");
		this.printKnapsack(V, v.length, 15, 29);
		System.out.println("");
		this.printKnapsack(V, v.length, 30, 45);
		System.out.println("");
	}
	
	public void printKnapsack(int knapsack[][], int numberOfObjects, int lowerBoundCost, int upperBoundCost){
		for (int i = 0; i < numberOfObjects; i++){
			for (int j = lowerBoundCost; j <= upperBoundCost; j++){
				System.out.print(knapsack[i][j] + ",");
			}
			System.out.println("");
		}
	}
	
	public void printKnapsack(int knapsack[][], int numberOfObjects, int maxCost){
		this.printKnapsack(knapsack, numberOfObjects, 0, maxCost);
	}
	
	public int[][] dynamicProgrammingKnapsack(int weights[], int values[], int maxCost) throws Exception{
		if (weights.length != values.length || maxCost <= 0)
			throw new Exception("Invalid arguments. Failed test 'weights.length != values.length || maxCost <= 0'");
		int V[][] = new int[values.length][maxCost+1];
		
		for (int i = 0; i < values.length; i++){
			for (int j = 0; j <= maxCost; j++){
				if (j == 0){
					V[i][j] = 0;
					continue;
				}
				else if (i == 0){
					V[i][j] = 1;
					continue;
				}
				
				if (j-weights[i] < 0){
					V[i][j] = V[i-1][j];
				}
				else{
					V[i][j] = Math.max(V[i-1][j], V[i-1][j-weights[i]] + values[i]);
				}
			}
		}
		
		return V;
	}

}
