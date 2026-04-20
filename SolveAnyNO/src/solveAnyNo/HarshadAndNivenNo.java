package solveAnyNo;

public class HarshadAndNivenNo {

	public static void main(String[] args) {

		int n=146,m=n;
		int sum=0;
		
		while(n!=0) {
			int d=n%10;
			sum=sum+d;
			n=n/10;
			}
		if(m%sum==0)
			System.out.println("yes");
		else
			System.out.println("No");
	}

}
