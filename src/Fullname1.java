public class Fullname1 {
    private String firstname;
    private String lastname;

    public Fullname1(String firstname, String lastname){
        this.firstname = firstname;
        this.lastname = lastname;
    }
    public String getFirstname(){
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public String getFullname1(){
        return firstname + " " + lastname;
    }

    public static class Employee1 {
        private int id;
        private Fullname1 name;
        private double salary;

        public Employee1(int id, Fullname1 name, double salary){
            this.id = id;
            this.name = name;
            this.salary = salary;
        }
        public int getId(){
            return id;
        }
        public Fullname1 getName() {
            return name;
        }
        public double getSalary() {
            return salary;
        }
    }

    public static class Customer1 {
        private int id;
        private Fullname1 name;
        private String tel;
        public Customer1(int id, Fullname1 name, String tel){
            this.id = id;
            this.name = name;
            this.tel = tel;
        }

        public int getId() {
            return id;
        }

        public Fullname1 getName() {
            return name;
        }

        public String getTel() {
            return tel;
        }
    }

    public static class Test1 {
        public static void main(String[] args) {
            Fullname1 f1 = new Fullname1("Jane", "Smith");
            Fullname1 f2 = new Fullname1("Robert", "Peterson");

            Employee1 e1 = new Employee1(111, f2, 20000);
            Customer1 c1 = new Customer1(101, f1, "0879208767");

            System.out.println(c1.getId() + " " + c1.getName().getFullname1() + " " + c1.getTel());
            System.out.println(e1.getId() + " " + e1.getName().getFullname1() + " " + e1.getSalary());
        }
    }
}



