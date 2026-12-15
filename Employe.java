package javaders;

public class Employe {
	public String name;
	public double salary; //maaş
	public double workHours; //çalıştığı saat
	public double hireYear;// işe giriş yılı
	
	public Employe(String name,double salary,double workHours,double hireYear) {
		this.name=name;
		this.salary=salary;
		this.workHours=workHours;
		this.hireYear=hireYear;
	}
	public double tax(double taxing) {
		if (this.salary<=1000) {
			return 0;
		
		}
		else {
			taxing=this.salary*3/100;
			return taxing;
		}
	}
	public double bonus(double bonusshell) {
		if(workHours<=40) {
			return 0;
			
		}
		else {
			bonusshell=(this.workHours-40)*30;
			return bonusshell;
		}
		
	}
	public double raiseSalary(double salarys) {
		double workyear=2015-this.hireYear;
		if(workyear<10) {
			salarys=this.salary*5/100;
			
		}
		else if (10<=workyear && workyear<20) {
			salarys=this.salary*10/100;
			
		}
		else {
			salarys=this.salary*15/100;
			
		}
		return salarys;
	}
	@Override
	public String toString() {
		return "NAME:" +this.name +"\n"+
	    "SALARY:" +this.salary+"\n"+
		"WORK HOURS:" +this.workHours+"\n"+
		"HİRE DATE:" +this.hireYear+"\n"+
		"TAX:" +tax(0)+"\n"+
		"BONUS:" +bonus(0)+"\n"+
		"RAİSE OF SALARY:" +raiseSalary(0);
		
		
	}
	
	
	
	

}
