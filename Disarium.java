import java.util.Scanner;
import java.lang.Math;
class Disarium 
{
	int count(int x){
		int result = 0;
		while(x!=0){
					result++;
					x/=10;
		}
		return result;
	}
	void disarium(int number,int totalDigit){
		int remainder,sum=0;
			int original = number;
			while(number>0){
					remainder = number%10;
					sum = (int)(sum+ Math.pow(remainder,totalDigit));
					totalDigit--;
					number/=10;
			}
		if(original == sum)
			System.out.println("It is a disarium number");
		System.out.println("It is not a disarium number");
	}
	public static void main(String[] args) 
	{
			Scanner sc =new Scanner(System.in);
			Disarium obj = new Disarium();
			System.out.print("Enter a number :  ");
			int number = sc.nextInt();
			int totalDigits = obj.count(number);
			//System.out.println("Total "+totalDigits);
			obj.disarium(number,totalDigits);
	}
}
