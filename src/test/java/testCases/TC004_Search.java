package testCases;

import org.testng.annotations.Test;

public class TC004_Search {
	
	
	@Test
	public void int getMax() {
		int n1 = 52;
		int n2 = 62;
		int max=0;
		if(n1>n2) {
			max = n1;
		}
		else if(n2>n1){
			max= n2;
		}
		else {
			max=n1;
		}
		System.out.println("Maximum : " + max);
	}
	
	
	@Test
	public void printDigit(int num) {
		System.out.println("Printing number from 1 to "+ num);
		for(int i=1; i<=num; i++) {
			System.out.println(i);
		}
	}

}
