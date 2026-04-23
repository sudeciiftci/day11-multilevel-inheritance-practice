class Employee{
    private String name;
    private double salary;

    public Employee(String name, double salary){
        this.name = name;
        this.salary = salary;
    }

    void showInfo(){
        System.out.println("Name: "+  this.name + " Salary: " + this.salary);
    }
}

class Developer extends Employee{

    private String programmingLanguage;

    public Developer(String name, double salary, String programmingLanguage){
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    void showDeveloper(){
        System.out.println("Programming Language: " + this.programmingLanguage);
    }
}

class SeniorDeveloper extends Developer{

    private int experience;

    public SeniorDeveloper(String name, double salary, String programmingLanguage, int experience){
        super(name, salary, programmingLanguage);
        this.experience = experience;
    }

    void showSenior(){
        System.out.println("Experience: " + this.experience);
    }
}

public class multiInher{
    public static void main(String[] args) {
        SeniorDeveloper seniorDeveloper = new SeniorDeveloper("Ali", 30000, "Java", 5);
        seniorDeveloper.showInfo();
        seniorDeveloper.showDeveloper();
        seniorDeveloper.showSenior();
    }
}