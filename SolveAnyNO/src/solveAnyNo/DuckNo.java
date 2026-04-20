package solveAnyNo;

public class DuckNo {

	public static void main(String[] args) {

		int n=43,m=n;
		int count=0;
		
		while(n!=0) {
			int d=n%10;
			
			if(d==0)
				count++;
			n=n/10;
		}
		if(count>0)
			System.out.println("yes");
		else
			System.out.println("No"); 
		
		
	}

}
