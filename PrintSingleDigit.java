import java.util.Scanner;
class Main
{
	public static void main(String args[])
	{
		Scanner mp=new Scanner(System.in);
		System.out.print("Enter a number : ");
		int n=mp.nextInt();
		int count=0,t=n;
		while(n>0)
		{
			count++;
			n=n/10;
		}
		int a=1,d,c;
		for(int i=1;i<count;i++)
		{
			a=a*10;
		}		
		while(a>0)
		{
			d=t/a;
			c=d%10;
			System.out.println(c);
			a=a/10;
		}

	}
}