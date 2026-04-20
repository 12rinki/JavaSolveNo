package solveAnyNo;

public class AutomorphicNo {

	public static void main(String[] args) {

//		int n=25,m=n;
//		int flag=0, q=n*n;
//		
//		while(n!=0) {
//			int d=n%10;
//			int d1=q%10;
//			
//			if(d!=d1)
//				flag=1;
//			
//			n=n/10;
//			q=q/10;
//		}
//		if(flag==0)
//			System.out.println("yes");
//		else
//			System.out.println("no");
		
		int n=8208;
		int m=n;
		int sum=0;
		
		int digit=(int)Math.log10(n)+1;
		
		while(n!=0) {
			int rem=n%10;
			sum=sum+(int)Math.pow(rem, digit);
			n=n/10;
			
		}
		if(m==sum) {
			System.out.println("ArmStrong");
		}
		else {
			System.out.println("Not");
		}
	}

}
