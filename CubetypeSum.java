import java.util.Scanner;
class CubetypeSum 
{
	static boolean isCorrect(int cube,int number){
		int sum=0,digit;
		int x=cube;
		while(cube>0){
			digit=cube%10;
			sum+=digit;
			cube/=10;
		}
		if(sum==number)
			return true;
		else
			return false;
		
	}
	public static void main(String[] args) 
	{
			Scanner sc =new Scanner(System.in);
			CubetypeSum  obj = new CubetypeSum ();
			int number,cube;
			//System.out.print("Enter a number:  ");
			//number = sc.nextInt();
			for(int i=1;i<=1000;i++){
				number = i;
					cube =(int) Math.pow(number,3);
			if(isCorrect(cube,number))
				System.out.println(i + " Success");
			else
				System.out.println(i+ " Fail");
			}
		

	}
}
