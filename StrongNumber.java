import java.util.Scanner;
class StrongNumber 
{
	int digitFact(int digit){
		int factorial=1;
		for(int i=1;i<=digit; i++){
			factorial*=i;
		}	
		return factorial;
	}
	public static void main(String[] args) 
	{
			Scanner sc =new Scanner(System.in);
			StrongNumber obj = new StrongNumber();
			int lastDigit,sum=0,digitFactorial;
			System.out.print("Enter a number :  ");
			int number = sc.nextInt();
			int original = number;
			while(number>0){
				lastDigit = number %10;
				digitFactorial =obj.digitFact(lastDigit);
				sum = sum+ digitFactorial;
				number=number/10;
			}
			String result = (original==sum)? "strong number":"Not a strong number";
			System.out.println(result);
	}
}
