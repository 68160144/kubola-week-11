public class Fullname2 {
    private String firstname;
    private String lastname;

    public Fullname2(String firstname, String lastname){
        this.firstname = firstname;
        this.lastname = lastname;
    }
    public String getFirstname(String jane) {
        return firstname;
    }
    public String getLastname(String smith) {
        return lastname;
    }

    public void display() {
        System.out.print(firstname + " " + lastname);
    }

    public static class Employee2 {
        private int id;
        private Fullname2 name;
        private double salary;

        public Employee2(int id, Fullname2 name, double salary){
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        public int getId() {
            return id;
        }

        public Fullname2 getName() {
            return name;
        }

        public double getSalary() {
            return salary;
        }

        public void display() {
            System.out.print(id + " ");
            name.display();
            System.out.println(" " + salary);
        }
    }

    public static class Customer2 {
        private int id;
        private Fullname2 name;
        private String tel;

        public Customer2(int id, Fullname2 name, String tel){
            this.id = id;
            this.name = name;
            this.tel = tel;
        }

        public int getId() {
            return id;
        }

        public Fullname2 getName() {
            return name;
        }

        public String getTel() {
            return tel;
        }

        public void display() {
            System.out.print(id + " ");
            name.display();
            System.out.println(" " + tel);
        }
    }

    public static class Test2 {
        public static void main(String[] args) {
            Fullname2 f1 = new Fullname2("Jane", "Smith");
            Fullname2 f2 = new Fullname2("Robert", "Peterson");

            Employee2 e1 = new Employee2(111, f2, 20000);
            Customer2 c1 = new Customer2(101, f1, "0879208767");

            c1.display();
            e1.display();
        }
    }
}



