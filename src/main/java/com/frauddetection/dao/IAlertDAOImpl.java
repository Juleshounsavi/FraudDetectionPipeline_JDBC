package com.frauddetection.dao;
import com.frauddetection.model.*;
import java.sql.*;
import com.frauddetection.config.DBConnection;

import java.util.ArrayList;
import java.util.List;


public class IAlertDAOImpl implements IAlertDAO{


    @Override
    public void save(Alert alert){
        String sql = "INSERT INTO alerts(transaction_id, reason, timestamp_a) VALUES(?,?,?)";
        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,alert.getTransactionId());
            ps.setString(2,alert.getReason());
            ps.setTimestamp(3, Timestamp.valueOf(alert.getTimestamp()));
            ps.executeUpdate();
        } catch (SQLException e){
            e.printStackTrace();
        }
    }


    @Override
    public List<Alert> findAll(){
        List<Alert> liste = new ArrayList<>();
        String sql = "SELECT * FROM alerts";
        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                Alert a = new Alert();
                a.setId(rs.getInt("id"));
                a.setTransactionId(rs.getInt("transaction_id"));
                a.setReason(rs.getString("reason"));
                a.setTimestamp(rs.getTimestamp("timestamp_a").toLocalDateTime());
                liste.add(a);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
    return liste;
    }
}
