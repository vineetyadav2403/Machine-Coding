package repository;

import entity.Order;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class OrderRepository {

    private static volatile OrderRepository instance;

    private OrderRepository() {}

    public static OrderRepository getInstance() {
        if (instance == null) {
            synchronized (OrderRepository.class) {
                if (instance == null) {
                    instance = new OrderRepository();
                }
            }
        }
        return instance;
    }

    private Map<Integer, Order> orderMap = new HashMap<>();
    private Integer id = 0;

    public synchronized void order(Order order) {
        orderMap.put(id++, order);
    }

    public List<Order> getOrder(String userId) {
        return orderMap.values().stream()
                .filter(o->o.getUserId().equals(userId)).toList();
    }
}
