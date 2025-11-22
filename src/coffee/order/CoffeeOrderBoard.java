package coffee.order;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

public class CoffeeOrderBoard {
    private static final Logger logger = LoggerFactory.getLogger(CoffeeOrderBoard.class);

    private final List<Order> orders = new LinkedList<>();
    private int lastOrderNumber = 0;

    public void add(String customerName) {
        lastOrderNumber++;
        Order newOrder = new Order(lastOrderNumber, customerName);
        orders.add(newOrder);
        logger.info("New order added: {}", newOrder);
    }

    public Order deliver() {
        if (orders.isEmpty()) {
            logger.warn("No orders to deliver.");
            return null;
        }
        Order firstOrder = orders.remove(0);
        logger.info("Delivered order: {}", firstOrder);
        return firstOrder;
    }

    public Order deliver(int orderNumber) {
        Optional<Order> orderToDeliver = orders.stream()
                .filter(o -> o.getNumber() == orderNumber)
                .findFirst();

        if (orderToDeliver.isPresent()) {
            orders.remove(orderToDeliver.get());
            logger.info("Delivered specific order: {}", orderToDeliver.get());
            return orderToDeliver.get();
        } else {
            logger.error("Order with number {} not found!", orderNumber);
            return null;
        }
    }

    public void draw() {
        System.out.println("Num | Name");
        for (Order o : orders) {
            System.out.println(o);
        }
        logger.debug("Queue displayed with {} orders.", orders.size());
    }
}
