package com.frauddetection.rules;

import com.frauddetection.model.Alert;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class LargeAmountRule implements FraudRule{

    @Override
    public List<Alert> check(Connection conn) throws SQLException{
        String sql = "SELECT * FROM transactions WHERE montant > 10000";
        List<Alert> liste = new ArrayList<>();
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Alert a = new Alert();
                a.setTransactionId(rs.getInt("id"));
                a.setReason("Montant superieur a 10 000");
                a.setTimestamp(rs.getTimestamp("timestamp_t").toLocalDateTime());
                liste.add(a);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return liste;
    }
}
