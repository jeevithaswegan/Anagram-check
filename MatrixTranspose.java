package javapractice;

public class MatrixTranspose {

	public static void main(String[] args) {
		 int arr[][] = {
	                {4,5,6},
	                {7,8,9}
	        };

	        int row = 2;
	        int col = 3;

	        int trans[][] = new int[col][row];

	        for(int i=0;i<row;i++) {
	            for(int j=0;j<col;j++) {
	                trans[j][i] = arr[i][j];
	            }
	        }

	        for(int i=0;i<col;i++) {
	            for(int j=0;j<row;j++) {
	                System.out.print(trans[i][j] + " ");
	            }
	            System.out.println();
	        }
	    }
	}