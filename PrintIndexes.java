import java.util.Scanner;
class Main
{	public static void main(String args[])
	{
		Scanner mp=new Scanner(System.in);
		System.out.print("Enter a number : ");
		int n=mp.nextInt();

		int count=0;
		int t=n;
		while(t>0)
		{	count++;
			t/=10;
		}
		int r=0,c=count;
		for(int i=1;i<=c;i++)
		{	int a=1;
			t=n;
			while(t>0)
			{
				int d=t%10;
				if(count==d)
				{	r=r*10+a;
					break;
				}
				else
				{
					a++;
				}
				t/=10;
			}
			count--;
		}
		System.out.print(r); 
	}
}