public class OrderService {
    public double discount(String customerType, double price) {
        if ("VIP".equals(customerType)) {
            return price * 0.9;
        }
        return price;
    }

    public int average(int total, int count) {
        if (count == 0) {
            throw new IllegalArgumentException("Count must not be zero");
        }
        return total / count;
    }

    public String createLabels(int count) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < count; i++) {
            result.append("Item ").append(i).append(' ');
        }
        return result.toString();
    }

    public String customerName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Name must not be null");
        }
        return name.trim();
    }
}
