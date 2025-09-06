package Com.Marksheet;

import java.util.Scanner;

public class Marksheet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
	
		System.out.println("Enter Your Name:");
		String name=scanner.nextLine();
		System.out.println("Enter Your PRN:");
			String PRN=scanner.nextLine();
			System.out.println("Enter Your English Mark:");
			int englishmarks=scanner.nextInt();
			scanner.nextLine();
			System.out.println("Enter Your Marathi Mark:");
			int marathimarks=scanner.nextInt();
			scanner.nextLine();
			System.out.println("Enter Your Hindi Mark:");
			int hindimarks=scanner.nextInt();
			scanner.nextLine();
			System.out.println("Enter Your Math Mark:");
			int mathmarks=scanner.nextInt();
			scanner.nextLine();
			
			System.out.println("\n MarksSheet:");
			System.out.println(" Name:"+name);
			System.out.println(" PRN:"+PRN);
			System.out.println(" English Mark:"+englishmarks);
			System.out.println(" Marathi Mark:"+marathimarks);
			System.out.println(" Hindi Mark:"+hindimarks);
			System.out.println(" Math Mark:"+mathmarks);
			
			int totalobtsmarks=englishmarks+marathimarks+hindimarks+mathmarks;
			int totalmarks=400;
			float percentage=totalobtsmarks*100/totalmarks;
			System.out.println(" Total Obtaning Marks:"+totalobtsmarks);
			System.out.println(" Total Marks:"+totalmarks);
			System.out.println(" Total Percentage:"+percentage);
			scanner.close();
	}

}
