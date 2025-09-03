import java.util.*;
class Example{
	public static void main(String args[]){
		Scanner input=new Scanner(System.in);
			System.out.println("-----------------------------------------------------------------");
			System.out.printf("%1s%18s%26s%19s%1s\n","|"," ", "SALARY INFORMATION SYSTEM", " ","|");
			System.out.println("-----------------------------------------------------------------");
			System.out.println();
			System.out.printf("%12s%-35s\n"," ","[1] Calculate Income Tax");
			System.out.printf("%12s%-35s\n"," ","[2] Calculate Annual Bonus");
			System.out.printf("%12s%-35s\n"," ","[3] Calculate Loan amount");
			System.out.println();
			System.out.print("Enter an option to continue >");
			int choice=input.nextInt();
	
	if(choice==1){
						//Income tax 
					System.out.println("-----------------------------------------------------------------");
					System.out.printf("%1s%18s%26s%19s%1s\n","|"," ", "Calculate Income Tax", " ","|");
					System.out.println("-----------------------------------------------------------------");
					System.out.println();
					System.out.print("Input Employee Name-");
					String name=input.nextLine();
					input.nextLine();
					System.out.print("Input Employee salary-");
					double salary=input.nextDouble();
					System.out.println();
						//calculations
					double tax,t1;
				if(salary>=308333){
					tax=salary-308333;
					tax*=0.36;
					t1=41667*0.90;
					tax+=t1;
					System.out.println("you have to pay Income Tax per month:"+(int)tax);
				}else if(salary>=266667){
					
					tax=salary-266667;
					tax*=0.30;
					t1=41667*0.60;
					tax+=t1;
					System.out.println("you have to pay Income Tax per month:"+(int)tax);
				}else if(salary>=225000){
					tax=salary-225000;
					tax*=0.24;
					t1=41667*0.36;
					tax+=t1;
					System.out.println("you have to pay Income Tax per month:"+(int)tax);
				}else if(salary>=183333){
					tax=salary-183333;
					tax*=0.18;
					t1=41667*0.18;
					tax+=t1;
					System.out.println("you have to pay Income Tax per month:"+(int)tax);
				}else if(salary>=141667){
				
					tax=salary-141667;
					tax*=0.12;
					t1=41667*0.06;
					tax+=t1;
					System.out.println("you have to pay Income Tax per month:"+(int)tax);
				}else if(salary>100000){
					tax=salary-100000;
					tax*=0.06;
					System.out.println("you have to pay Income Tax per month:"+(int)tax);
				}else {

					System.out.println("you are tax free person");
				}
					
	}else if(choice==2){
				//Annual bonus
				System.out.println("-----------------------------------------------------------------");
				System.out.printf("%1s%18s%26s%19s%1s\n","|"," ", "Calculate Annual Bonus", " ","|");
				System.out.println("-----------------------------------------------------------------");
				System.out.println();
				System.out.print("Input Employee Name-");
				String name=input.nextLine();
				input.nextLine();
				System.out.print("Input Employee salary-");
				double salary=input.nextDouble();
				System.out.println();
				//calculations
				double bonus;
				if (salary>=400000){
					salary*=0.35;
					System.out.println("Annual bonus:"+(int)salary);
				}else if(salary>=300000){
					salary*=0.20;
					System.out.println("Annual bonus:"+(int)salary);
				}else if(salary>=200000){
					salary*=0.15;
					System.out.println("Annual bonus:"+(int)salary);
				}else if(salary>=100000){
					salary*=0.10;
					System.out.println("Annual bonus:"+(int)salary);
				}else {
					salary=5000;
					System.out.println("Annual bonus:"+(int)salary);
				}
				
	}else if(choice==3) {
				//Loan amount
				System.out.println("-----------------------------------------------------------------");
				System.out.printf("%1s%18s%26s%19s%1s\n","|"," ", "Calculate Loan Amount", " ","|");
				System.out.println("-----------------------------------------------------------------");
				System.out.println();
				System.out.print("Input Employee Name-");
				String name=input.nextLine();
				input.nextLine();
				System.out.print("Input Employee salary-");
				double salary=input.nextDouble();
				//input.nextLine();
				System.out.print("Enter Number of years-");
				double years=input.nextDouble();
				System.out.println();
				
			
				if(salary>=50000 & years<=5){
						//calculations
						salary*=0.60;
						years*=12;
						/*//double loan=(salary*(1-((0.8/(1+r))))*years); 
						double month=(years*(years+1))/2;
						double loan=(salary*years)/(((0.0125/years)*month)+1);*/
						double monthrate=0.15/12;
						double loan=salary*((1-Math.pow(1+monthrate,-years))/monthrate);
						loan/=1000;
						System.out.println("You can get Loan Amount: Rs."+(int)loan*1000+".00");
				}
				else{
					System.out.println(years>5 ? "You can apply maximum 5 years only" :"you can not get a loan because your salary lessthan Rs.50 000");
				}
		
		
	}else {
		System.out.println("You entered Wrong Choice please check again");
		}

	
	
	}
}
