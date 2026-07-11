public class GettersAndSetters {
    public static void main(String[] args) {
        
        Employee  emp = new Employee();
        emp.setEmpId(101);
        emp.setName("Sajjad");
        emp.setSalary(100000);

        System.out.println("ID: " + emp.getEmpId());
        System.out.println("Name: " + emp.getName());
        System.out.println("Salary: " + emp.getSalary());
    }
}

 class Employee{

    //private variable (data hiding)
    private int empId;
    private String name;
    private double salary;

    //Getter for empId
    public int getEmpId(){
        return empId;
    }

    //Setter for empId
    public void setEmpId(int empId){
        this.empId = empId;
    }

    //Getter for name
    public String getName(){
        return name;
    }

    //Setter for name
    public void setName(String name){
        if(name != null && !name.isEmpty()){
            this.name = name;
        }
    }

    //Getter for salary
    public double getSalary(){
        return salary;
    }

    //Setter with business rule
    public void setSalary(double salary){
        if(salary > 0){
            this.salary = salary;
        }
    }
}



