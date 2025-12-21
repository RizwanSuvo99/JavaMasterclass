public class FirstClass {
    public static void main(String[] args) {
        Customer customer = new Customer();
        System.out.println(customer.getCustomerName());
        Customer customer1 = new Customer("Rizwan Suvo",5000,"rizwanshuvo@gmail.com");
        System.out.println(customer1.getCustomerName());
        Customer customer2 = new Customer("Osman Hadi","hadi@bangladesh.com");
        System.out.println(customer2.getCreditLimit());
    }
}
