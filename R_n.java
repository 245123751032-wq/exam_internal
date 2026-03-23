import java.util.*;

class R_n{
	public static void main(String args[]){
		int n=Integer.parseInt(args[0]),res=0;
		while(n>0){
			res=res*10+n%10;
			n=n/10;
		}
		System.out.println("Reverse: "+res);
	}
}
