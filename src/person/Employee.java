package person;

public class Employee extends Person{
    String company;
    public Employee() {
    }
    public Employee( String name, int ID,String company) {
        super(name, ID);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }
    public void setCompany(String company) {
        this.company = company;
    }

    @Override
    public void print(){
        super.print();
        System.out.println("Company: " + company);
    }
}
