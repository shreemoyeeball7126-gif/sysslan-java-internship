import java.util.*;
public class NumberGrid {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int [][]arr=new int[3][3];
		System.out.println("Enter 9 numbers: ");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("Enter a number to search: ");
		int a=sc.nextInt();
		boolean ans=false;
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				if(arr[i][j]==a) {
					ans=true;
				}
			}
		}
		if(ans==false) {
			System.out.println(a+" Does not exist in the grid");
		}
		else {
			System.out.println(a+" exists in the grid");
		}

	}

}
