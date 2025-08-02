package dinesh;
import java.util.*;
public class Primenumber{
	public static void main (String[]args) {
		Scanner sd=new Scanner(System.in);
		int a=sd.nextInt();
		int count =0 , fact=0;
		for(int i=2;i<=1000;i++) {
			fact=0;
			for (int j=2; j<=i/2;j++) {
				if (i%j==0) fact++;
				
			}
			if (fact==0) count++;
			if (count==a) {
				System.out.println(i);
				break;
			}
			
		}
				
	}
}
