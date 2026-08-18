import java.util.Scanner;
class PrintFibonacci
{
	public static void main(String args[])
	{
		Scanner mp=new Scanner(System.in);
		System.out.print("Enter Any Positive Integer : ");
		int n=mp.nextInt();
		int a=0,b=1,sum=0;
		for(int i=3;i<=n;i++)
		{
			sum=a+b;
			a=b;
			b=sum;
		}
		System.out.print(n+"th Fibbonacci number is : ");
		if(n==1)
			System.out.print(a);
		else if(n==2)
				System.out.print(b);
			else
				System.out.print(sum);
	}
}