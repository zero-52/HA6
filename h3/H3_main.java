package h3;

public class H3_main {
	public static void main (String [] args) {
		int a [] = {1,2,8,4,5};
		int b [] = {2,8,4,5,1}; 
		System.out.println(compareArraysVal(a,b));
	}
	
	public static boolean compareArraysVal (int a [], int b []) {
		if (a.length != b.length) {
			return false;
		}
		int zaehlerA [] = new int [100];
		int zaehlerB [] = new int [100];
		
		for (int i = 0; i < a.length; i++) {
			zaehlerA[a[i]]++;
			zaehlerB[b[i]]++;
		}
		
		for (int i = 0; i < zaehlerA.length; i++) {
			if (zaehlerA[i] != zaehlerB[i]) {
				return false;
			}
		}
		
		return true;
		
		
		
	}

}
