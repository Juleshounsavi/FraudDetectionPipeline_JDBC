package com.frauddetection.rules;

import com.frauddetection.model.Alert;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ForeignCountryRule implements FraudRule{

    @Override
    public List<Alert> check(Connection conn) throws SQLException{
        String sql = "SELECT t.id, t.pays_origine, c.pays " +
                "FROM transactions t " +
                "JOIN compte co ON t.compte_id = co.id " +
                "JOIN clients c ON co.client_id = c.id " +
                "WHERE t.pays_origine != c.pays";
        List<Alert> liste = new ArrayList<>();

        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Alert a = new Alert();
                a.setTransactionId(rs.getInt("id"));
                a.setReason("Transaction venant d'un pays etranger");
                liste.add(a);

            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return liste;
    }
}
