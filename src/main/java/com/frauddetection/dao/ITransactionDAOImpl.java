package com.frauddetection.dao;
import com.frauddetection.model.*;
import com.frauddetection.config.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class ITransactionDAOImpl implements ITransactionDAO{


    @Override
    public List<Transaction> findAll(){
        String sql = "SELECT * FROM transactions";
        List<Transaction> liste = new ArrayList<>();
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                Transaction t = new Transaction();
                t.setId(rs.getInt("id"));
                t.setAccountId(rs.getInt("compte_id"));
                t.setMontant(rs.getDouble("montant"));
                t.setType(rs.getString("type_t"));
                t.setTimestamp(rs.getTimestamp("timestamp_t").toLocalDateTime());
                t.setPaysOrigine(rs.getString("pays_origine"));
                liste.add(t);
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
    return liste;
    }



    @Override
    public List<Transaction> findByAccountId(int accountId){
        String sql = "SELECT * FROM transactions WHERE compte_id = ?";
        List<Transaction> liste = new ArrayList<>();
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,accountId);
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    Transaction t = new Transaction();
                    t.setId(rs.getInt("id"));
                    t.setAccountId(rs.getInt("compte_id"));
                    t.setMontant(rs.getDouble("montant"));
                    t.setType(rs.getString("type_t"));
                    t.setTimestamp(rs.getTimestamp("timestamp_t").toLocalDateTime());
                    t.setPaysOrigine(rs.getString("pays_origine"));
                    liste.add(t);
                }
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return liste;

    }
}
