import java.util.Scanner;
class HappyNumber 
{
	static int happy(int x){
		int sum=0;
		
			while(x>0){
				int reminder= x%10;
				sum=(int)(sum+Math.pow(reminder,2));
				x=x/10;

			}
			return sum;
	}

	static int isHappy(int x){
		int slow = x;
		int fast = x;

	}
	public static void main(String[] args) 
	{
			Scanner sc =new Scanner(System.in);
			HappyNumber obj = new HappyNumber();
			int number;
			System.out.print("Enter any number: ");
			number = sc.nextInt();
			if(isHappy(number)){
				System.out.println("Happy number");
							}
			else{
				System.out.println("Unhappy number");
			}
	}
}
