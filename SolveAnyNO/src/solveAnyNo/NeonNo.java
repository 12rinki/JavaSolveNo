package solveAnyNo;

public class NeonNo {

	public static void main(String[] args) {

		int n=234 ,m=n;
		int sum=0;
		n=n*n;
		
		while(n!=0) {
			int d=n%10;
			sum=sum+d;
			n=n/10;
			
		}
		if(sum==m) 
			System.out.println("yes");
		
			else 
				System.out.println("No");}
		}
	


