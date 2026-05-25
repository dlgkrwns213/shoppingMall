package com.leehk.shoppingMall.shipment.repository;

import com.leehk.shoppingMall.global.db.DbConnectionInfo;
import com.leehk.shoppingMall.global.db.DbConnectionInfoParser;
import com.leehk.shoppingMall.shipment.Shipment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ShipmentRepositoryImpl implements ShipmentRepository {

    private final DbConnectionInfoParser dbConnectionInfoParser;

    @Override
    public void saveAll(String shipmentDbConn, List<Shipment> shipments) {
        DbConnectionInfo connectionInfo =
                dbConnectionInfoParser.parse(shipmentDbConn);

        String sql = """
                INSERT INTO SHIPMENT_TB (
                    SHIPMENT_ID,
                    APPLICANT_KEY,
                    ORDER_ID,
                    ITEM_ID,
                    ADDRESS
                ) VALUES (?, ?, ?, ?, ?)
                """;

        try (
                Connection connection = DriverManager.getConnection(
                        connectionInfo.url(),
                        connectionInfo.username(),
                        connectionInfo.password()
                );
                PreparedStatement statement = connection.prepareStatement(sql)
        ) {
            for (Shipment shipment: shipments) {
                statement.setString(1, shipment.getShipmentId());
                statement.setString(2, shipment.getApplicantKey());
                statement.setString(3, shipment.getOrderId());
                statement.setString(4, shipment.getItemId());
                statement.setString(5, shipment.getAddress());
                statement.addBatch();
            }

            statement.executeBatch();

        } catch (Exception e) {
            throw new IllegalStateException("SHIPMENT_TB 저장 실패", e);
        }
    }
}
