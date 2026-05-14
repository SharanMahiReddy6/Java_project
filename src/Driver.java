import model.Customer;
public class Driver {
    public static void main(String[] args) {
        Customer cus1 = new Customer("Jack","Henry", "jack@domain.com");
        System.out.println(cus1);

        Customer bemail = new Customer("william","Alex", "invalidEmail"); // should throw exception
    }
}
