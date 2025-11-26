package com.amagana.smartLibrary.orders;

import java.util.List;

public interface OrderService {

    Order addOrder(); //api/orders
    List<Order> getOrders(); //api/orders/user/{id}  → historique
}
