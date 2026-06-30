package kce.ac.in;
class Employee{
	String name;
	int id;
	public Employee(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
}
public class ArrayDemo {
	public static void main(String[]args) {
//		int n=2;
//		String []emp=new String[n];
//		emp[0]= "anisha";
//		emp[1]= "aishu";
//		for(int i=0;i<emp.length;i++) {
//			System.out.println(emp[i]);
		Employee[]employees=new Employee [2];
		employees[0]=new Employee("Anisha",101);
		employees[1]=new Employee("Aishu",102);
		for(Employee emp1:employees) {
			System.out.println(emp1.name+":"+emp1.id);
		}
		for(Employee e1:employees) {
			System.out.println(e1.getName()+":"+e1.getId());
		}
		//standard loop
		for(int i=0;i<employees.length;i++) {
			System.out.println(employees[i].name+" "+employees[i].id);
		}
		
		
	}
}

