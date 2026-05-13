package com.rikkei.ecommerce.service;

import com.rikkei.ecommerce.entity.Order;
import com.rikkei.ecommerce.entity.Product;
import com.rikkei.ecommerce.util.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class OrderCancelService {
    public void cancelOrder(Long orderId) {
        Transaction tx = null;

        try (Session session = HibernateUtils.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            Order order = session.get(Order.class, orderId);
            if (order == null) {
                throw new IllegalArgumentException("Don hang khong ton tai!");
            }
            if (order.getProductId() == null) {
                throw new IllegalStateException("Don hang khong co ma san pham de hoan kho!");
            }

            Product product = session.get(Product.class, order.getProductId());
            if (product == null) {
                throw new IllegalStateException("San pham trong don hang khong ton tai!");
            }

            order.setStatus("CANCELLED");
            product.setStock(product.getStock() + order.getQuantity());

            session.merge(order);
            session.merge(product);
            tx.commit();
        } catch (Exception e) {
            rollbackQuietly(tx);
            System.out.println("Huy don that bai: " + e.getMessage());
        }
    }

    private void rollbackQuietly(Transaction tx) {
        try {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
        } catch (Exception ignored) {
        }
    }
}
