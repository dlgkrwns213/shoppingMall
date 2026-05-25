package com.leehk.shoppingMall.order.repository;

import com.leehk.shoppingMall.global.db.DbConnectionInfo;
import com.leehk.shoppingMall.global.db.DbConnectionInfoParser;
import com.leehk.shoppingMall.order.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class OrderRepositoryImpl implements OrderRepository {

    private final DbConnectionInfoParser dbConnectionInfoParser;

    @Override
    public List<Order> saveAll(String orderDbConn, List<Order> orders) {
        DbConnectionInfo connectionInfo =
                dbConnectionInfoParser.parse(orderDbConn);

        String sql = """
                INSERT INTO ORDER_TB (
                    ORDER_ID,
                    APPLICANT_KEY,
                    USER_ID,
                    ITEM_ID,
                    NAME,
                    ADDRESS,
                    ITEM_NAME,
                    PRICE,
                    STATUS
                ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (
                Connection connection = DriverManager.getConnection(
                        connectionInfo.url(),
                        connectionInfo.username(),
                        connectionInfo.password()
                );
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            for (Order order : orders) {
                statement.setString(1, order.getOrderId());
                statement.setString(2, order.getApplicantKey());
                statement.setString(3, order.getUserId());
                statement.setString(4, order.getItemId());
                statement.setString(5, order.getName());
                statement.setString(6, order.getAddress());
                statement.setString(7, order.getItemName());
                statement.setString(8, order.getPrice());
                statement.setString(9, order.getStatus());

                statement.addBatch();
            }

            statement.executeBatch();
            return orders;

        } catch (Exception e) {
            throw new IllegalStateException("ORDER_TB 저장 실패", e);
        }
    }

    @Override
    public List<Order> findPendingOrders(String orderDbConn) {
        DbConnectionInfo connectionInfo =
                dbConnectionInfoParser.parse(orderDbConn);

        String sql = """
            SELECT
                ORDER_ID,
                APPLICANT_KEY,
                USER_ID,
                ITEM_ID,
                NAME,
                ADDRESS,
                ITEM_NAME,
                PRICE,
                STATUS
            FROM ORDER_TB
            WHERE STATUS = 'N'
            """;

        try (
                Connection connection = DriverManager.getConnection(
                        connectionInfo.url(),
                        connectionInfo.username(),
                        connectionInfo.password()
                );
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {
            ResultSet resultSet = statement.executeQuery();

            List<Order> orders = new ArrayList<>();

            while (resultSet.next()) {
                orders.add(Order.fromDb(
                        resultSet.getString("ORDER_ID"),
                        resultSet.getString("APPLICANT_KEY"),
                        resultSet.getString("USER_ID"),
                        resultSet.getString("ITEM_ID"),
                        resultSet.getString("NAME"),
                        resultSet.getString("ADDRESS"),
                        resultSet.getString("ITEM_NAME"),
                        resultSet.getString("PRICE"),
                        resultSet.getString("STATUS")
                ));
            }

            return orders;

        } catch (Exception e) {
            throw new IllegalStateException(
                    "미처리 주문 조회 실패",
                    e
            );
        }
    }

    @Override
    public void updateStatusLoaded(String orderDbConn, List<Order> orders) {
        DbConnectionInfo connectionInfo = dbConnectionInfoParser.parse(orderDbConn);

        String sql = """
            UPDATE ORDER_TB
            SET STATUS = 'Y'
            WHERE ORDER_ID = ?
            AND APPLICANT_KEY = ?
            """;

        try (
                Connection connection = DriverManager.getConnection(
                        connectionInfo.url(),
                        connectionInfo.username(),
                        connectionInfo.password()
                );
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            for (Order order : orders) {
                order.load();

                statement.setString(1, order.getOrderId());
                statement.setString(2, order.getApplicantKey());
                statement.addBatch();
            }

            statement.executeBatch();

        } catch (Exception e) {
            throw new IllegalStateException("주문 상태 변경 실패", e);
        }
    }
}