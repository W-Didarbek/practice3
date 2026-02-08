import java.util.ArrayList;
import java.util.List;

class Order {
    static class OrderItem {
        String product;
        int quantity;
        double price;

        OrderItem(String product, int quantity, double price) {
            this.product = product;
            this.quantity = quantity;
            this.price = price;
        }
    }

    private List<OrderItem> items = new ArrayList<>();
    private IPayment paymentMethod;
    private IDelivery deliveryMethod;

    public void addItem(String product, int quantity, double price) {
        items.add(new OrderItem(product, quantity, price));
    }

    public void setPaymentMethod(IPayment paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setDeliveryMethod(IDelivery deliveryMethod) {
        this.deliveryMethod = deliveryMethod;
    }

    public double calculateTotal(DiscountCalculator discountCalculator) {
        double total = 0;
        for (OrderItem item : items) {
            total += item.quantity * item.price;
        }
        return discountCalculator.applyDiscount(total);
    }

    public void processOrder() {
        double total = calculateTotal(new DiscountCalculator());
        if (paymentMethod != null) {
            paymentMethod.processPayment(total);
        }
        if (deliveryMethod != null) {
            deliveryMethod.deliverOrder(this);
        }
    }
}

interface IPayment {
    void processPayment(double amount);
}

class CreditCardPayment implements IPayment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Credit card payment: " + amount);
    }
}

class PayPalPayment implements IPayment {
    @Override
    public void processPayment(double amount) {
        System.out.println("PayPal payment: " + amount);
    }
}

class BankTransferPayment implements IPayment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Bank transfer: " + amount);
    }
}

interface IDelivery {
    void deliverOrder(Order order);
}

class CourierDelivery implements IDelivery {
    @Override
    public void deliverOrder(Order order) {
        System.out.println("Courier delivery");
    }
}

class PostDelivery implements IDelivery {
    @Override
    public void deliverOrder(Order order) {
        System.out.println("Post delivery");
    }
}

class PickUpPointDelivery implements IDelivery {
    @Override
    public void deliverOrder(Order order) {
        System.out.println("Pickup point delivery");
    }
}

interface INotification {
    void sendNotification(String message);
}

class EmailNotification implements INotification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Email: " + message);
    }
}

class SmsNotification implements INotification {
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS: " + message);
    }
}

class DiscountCalculator {
    public double applyDiscount(double total) {
        if (total > 5000) {
            return total * 0.9;
        }
        return total;
    }
}

public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        order.addItem("Laptop", 1, 50000);
        order.addItem("Mouse", 2, 1500);

        order.setPaymentMethod(new CreditCardPayment());
        order.setDeliveryMethod(new CourierDelivery());

        DiscountCalculator discountCalculator = new DiscountCalculator();
        double total = order.calculateTotal(discountCalculator);
        System.out.println("Total: " + total);

        order.processOrder();

        INotification notification = new EmailNotification();
        notification.sendNotification("Order completed!");
    }
}