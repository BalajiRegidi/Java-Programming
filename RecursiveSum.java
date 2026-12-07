class RecursiveSum 
{
	int multiply(int n){
		if(n==1)
					return 1;
			return  n * multiply(n-1);
		
	}
	public static void main(String[] args) 
	{
		int n=5;
		RecursiveSum obj = new RecursiveSum();
		System.out.println(obj.multiply(n));
	}
}
