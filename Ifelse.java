
public class Ifelse {
	public static void main(String[] args) {
		//1. Write a program that checks if a persons age is greater than 18, then print "Adult".
		int personAge = 18;
		
		if(personAge >= 18) {
			System.out.println("Adult");
			
			
    	//2. Write a program to check whether a number is divisible by 10
		
     	int  num = 20;
     	
     	 if (num % 20 == 0) {
             System.out.println(num + " is divisible by 10");
         } else {
             System.out.println(num + " is not divisible by 10");
         }
		 
     	//3. Write a program to check whether a temperature is above 30Â°C, then print "Hot Day".
     	  
     	int temprature = 30;
     	if(temprature >= 34) {
     		System.out.println("Not a Hot Day");
     	}else {
     		System.out.println("Hot Day");
     	}
     	 

	}
}
}