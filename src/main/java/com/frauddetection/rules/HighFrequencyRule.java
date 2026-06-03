package com.frauddetection.rules;

import com.frauddetection.model.Alert;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HighFrequencyRule implements FraudRule{

    @Override
    public List<Alert> check(Connection conn) throws SQLException{
        String sql = "SELECT compte_id, MIN(id) as first_id " +
                "FROM transactions " +
                "WHERE timestamp_t >= NOW() - INTERVAL 10 MINUTE " +
                "GROUP BY compte_id " +
                "HAVING COUNT(*) > 5";

        List<Alert> liste = new ArrayList<>();

        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Alert a = new Alert();
                a.setTransactionId(rs.getInt("first_id"));
                a.setReason("Grand nombre de transactions");
                liste.add(a);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return liste;
    }
}
