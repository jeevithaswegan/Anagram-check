package javapractice;

public class RemoveDuplicates {

	 
		    public static void main(String[] args) {
		        int arr[] = {6,6,7,7,7,8,9,9,10};

		        System.out.print("Output: ");
		        System.out.print(arr[0] + " ");

		        for(int i=1;i<arr.length;i++) {
		            if(arr[i] != arr[i-1]) {
		                System.out.print(arr[i] + " ");
		            }
		        }
		    }
		}