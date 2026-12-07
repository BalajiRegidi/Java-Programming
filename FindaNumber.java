import java.util.Scanner;
class FindaNumber
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("How are you?");
		int number = 5 ;
		System.out.println("Enter the matrix for 3*4 matrix");
		int a [][] = new int [3][4];
		for(int i=0;i<3;i++){
			for(int j=0; j<4;j++){
				System.out.print("enter a["+ i +"][" + j+ "]number : ");
				a[i][j] = sc.nextInt();
			}
		}	
		for(int i=0;i<3;i++){
			for(int j=0; j<4;j++){
					System.out.print(a[i][j] + " ");
			}
			System.out.println();
		}	

	}
}
