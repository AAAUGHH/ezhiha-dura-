public class Main {
    public static void main(String[] args) {
        OrderService service = new OrderService();
        System.out.println(service.discount("VIP", 100.0));
        System.out.println(service.average(120, 3));
        System.out.println(service.createLabels(3));
        System.out.println(service.customerName(" Customer "));
    }
}
