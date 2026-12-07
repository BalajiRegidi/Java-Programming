import java.util.Scanner;
class Armstrong 
{
	int count(int x){
		if(x==0)
			return 1;
		int number =x;
		int count =(int) (Math.log(number)/Math.log(10))+1;
		return count;
	}
	
	int isArmstrong(int number,int power){
		int sum=0;
		while(number>0){
				int reminder =number%10;
				number=number/10;
				 sum=(int)( sum+ Math.pow(reminder,power));
		}
		return sum;
	}

	public static void main(String[] args) 
	{	
		int number,power;
		
		Scanner sc =new Scanner(System.in);
		Armstrong obj = new Armstrong();
		do{
		
		System.out.print("Enter a number :  ");
		number = sc.nextInt();
		power = obj.count(number);
		//System.out.println("Count is "+ power);
		int updated = obj.isArmstrong(number,power);
		if(number == updated){
			System.out.println(number +" is armstrong number");
		}
		else{
				System.out.println(number +" is not an armstrong number");
		}
		
		}while(number!=0);
		System.out.println("Thank you for using me");
		System.out.println();
	}
}
