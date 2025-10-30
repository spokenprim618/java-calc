//		https://screenrec.com/share/TqbynrFsdC
import java.util.Scanner;


public class MyCalculator{
	public static void main(String[] args) {

		boolean operating = true;
		Scanner scnr = new Scanner(System.in);
		
		while(operating) {
			String operationSci = "";
			String operationSt = "";
			System.out.println("Enter the calculator mode: Standard/Scientific?");
			String mode = scnr.next();
			
			while(!(mode.equals("Standard")||mode.equals("Scientific"))) {
				System.out.println("This isn't a valid mode");
				mode = scnr.next();
			}
			System.out.println("The calculator will operate in "+mode.toLowerCase()+" mode.");
			while (mode.equals("Standard")||mode.equals("Scientific")) {
				
				
				
				if(mode.equals("Standard")) {
					System.out.println("Enter '+' for addition, '-' for subtractions, '*' for multiplication, '/' for division");
					operationSt = scnr.next();
				}
				
				else if(mode.equals("Scientific")) {
					System.out.println("Enter '+' for addition, '-' for subtractions, '*' for multiplication, '/' for division, 'sin' for sin x, 'cos' for cos x, 'tan' for tan x:");
					 operationSci = scnr.next();
					
					 if(operationSci.equals("+") ||operationSci.equals("-") ||operationSci.equals("*") ||operationSci.equals("/")) {
						operationSt =operationSci;
					}
				}
				
				
				while(!(operationSt.equals("+") ||operationSt.equals("-") ||
						operationSt.equals("*") ||operationSt.equals("/"))&& mode.equals("Standard")) {
					System.out.println("Invalid operator "+operationSt);
					System.out.println("Enter '+' for addition, '-' for subtractions, '*' for multiplication, '/' for division");

					operationSt = scnr.next();
				}
				boolean isSciTrue = !(operationSci.equals("cos") || operationSci.equals("sin")||operationSci.equals("tan"))&&mode.equals("Scientific");
				while(isSciTrue){
					if (operationSt.equals(operationSci)) {
						isSciTrue = false;
					}else {
						System.out.println("Enter '+' for addition, '-' for subtractions, '*' for multiplication, '/' for division, 'sin' for sin x, 'cos' for cos x, 'tan' for tan x:");

						System.out.println("Invalid operator "+operationSci);
						operationSci = scnr.next();
					}
					
				}
				
				int numOpps;
				double totalSim;
				double totalCom;
				
				switch (operationSt) {
					
					case "+":	
						System.out.println("How many numbers do you want to add?");
						numOpps = scnr.nextInt()-1;
						System.out.println("Enter "+(numOpps+1)+ " numbers");
						totalSim =scnr.nextDouble();
						do {
							totalSim +=scnr.nextDouble();
							numOpps--;
						}
						while(numOpps>0);
						
						System.out.println("Result: "+ totalSim);
						break;
						
					case "-":
						
						System.out.println("How many numbers do you want to subtract?");
						numOpps = scnr.nextInt()-1;
						System.out.println("Enter "+(numOpps+1)+ " numbers");
						totalSim =scnr.nextDouble();
						do {
							totalSim -=scnr.nextDouble();
							numOpps--;
						}
						while(numOpps>0);
						System.out.println("Result: "+ totalSim);
						break;
					case "/":
						
						System.out.println("How many numbers do you want to divide?");
						numOpps = scnr.nextInt()-1;
						System.out.println("Enter "+(numOpps+1)+ " numbers");
						double divisionNum =scnr.nextDouble();
						totalCom = divisionNum;
						boolean ifInfinity = false;
						do {
							divisionNum=scnr.nextDouble();
							if ((totalCom != 0) && divisionNum ==0) {
								ifInfinity=true;
								break;
							}else {
								totalCom /=divisionNum;
								numOpps--;
							}
							
						}
						while(numOpps>0);
						if(!ifInfinity) {
							System.out.println("Result: "+ totalCom);

						}else {
							System.out.println("Result: Infinity");

						}
						break;
						
					case "*":
						
						System.out.println("How many numbers do you want to multiply?");
						numOpps = scnr.nextInt()-1;
						System.out.println("Enter "+(numOpps+1)+ " numbers");
						totalCom =scnr.nextDouble();
						do {
							totalCom *=scnr.nextDouble();
							numOpps--;
						}
						while(numOpps>0);
						System.out.println("Result: "+ totalCom);
						break;
				}
				switch (operationSci) {
				
				case "sin":	
					System.out.println("Enter a number in radians to find the sine");
				
					totalSim =Math.sin(scnr.nextDouble());
					
					System.out.println("Result: "+ totalSim);
					break;
					
				case "cos":
					
					System.out.println("Enter a number in radians to find the cosine");
					totalSim =Math.cos(scnr.nextDouble());
					System.out.println("Result: "+ totalSim);
					break;
				case "tan":
					
					System.out.println("Enter a number in radians to find the tangent");
					totalSim =Math.tan(scnr.nextDouble());
					System.out.println("Result: "+ totalSim);
					break;
				}
							break;
			}
			
			System.out.println("Do you want to start over? (Y/N)");
			char response = scnr.next().charAt(0);
			if(response =='Y') {
				mode = "none";
				
			}else if(response == 'N'){
				mode = "none";
				operating = false;
				System.out.println("Goodbye");
			}else {
				System.out.println("Not a response");
			}

		}
	}
}