package com.linkcode.inheritance;

public class Amazon extends company {
	
	String founder;
	int noofEmps;
	String category;
	
	public void sell() {
		System.out.println("Working on sales");
	}
	
	public void display() {

		System.out.println("Company type:"+this.ctype);
		System.out.println("Founder:"+this.founder);
		System.out.println("No Of Employees:"+this.noofEmps);
		System.out.println("Turnover:"+this.turnover);
		
}
	
	public static void main(String[] args) {
		
		Amazon amazon=new Amazon();
		amazon.noofEmps=20000;
		amazon.ctype="E-Commerce";
		amazon.founder="Jeff Bezos";
		amazon.turnover=5000000;
		amazon.display();
		amazon.sell();
		amazon.service();
	}
}
