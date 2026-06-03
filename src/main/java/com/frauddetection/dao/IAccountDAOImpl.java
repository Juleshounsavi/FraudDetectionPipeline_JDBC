package com.frauddetection.dao;
import com.frauddetection.model.Account;

import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import com.frauddetection.config.DBConnection;
import com.frauddetection.model.CurrentAccount;
import com.frauddetection.model.SavingsAccount;


public class IAccountDAOImpl implements IAccountDAO{

    @Override
    public void createCA(CurrentAccount ca){
        String sql1 = "INSERT INTO compte(client_id,solde,devise) VALUES(?,?,?)";
        String sql2 = "INSERT INTO compte_courant(compte_id, decouvert) VALUES(?,?)";

        try(Connection conn = DBConnection.getConnection()){
            conn.setAutoCommit(false);

            PreparedStatement ps1 = conn.prepareStatement(sql1, Statement.RETURN_GENERATED_KEYS);
            ps1.setInt(1,ca.getClientId());
            ps1.setDouble(2,ca.getSolde());
            ps1.setString(3,ca.getDevise());
            ps1.executeUpdate();

            ResultSet rs = ps1.getGeneratedKeys();

            if(rs.next()){
                int compte_id = rs.getInt(1);
                PreparedStatement ps2 = conn.prepareStatement(sql2);
                ps2.setInt(1,compte_id);
                ps2.setDouble(2,ca.getDecouvert());
                ps2.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e){

        }

    }

    @Override
    public void createSA(SavingsAccount sa){
        String sql1 = "INSERT INTO compte(client_id,solde,devise) VALUES(?,?,?)";
        String sql2 = "INSERT INTO compte_epargne(compte_id, taux_interet,limite_retrait) VALUES(?,?,?)";
        try(Connection conn = DBConnection.getConnection()){
            conn.setAutoCommit(false);


            PreparedStatement ps1 = conn.prepareStatement(sql1, Statement.RETURN_GENERATED_KEYS);
            ps1.setInt(1,sa.getClientId());
            ps1.setDouble(2,sa.getSolde());
            ps1.setString(3,sa.getDevise());
            ps1.executeUpdate();

            ResultSet rs = ps1.getGeneratedKeys();
            if(rs.next()){
                int compte_id = rs.getInt(1);
                PreparedStatement ps2 = conn.prepareStatement(sql2);
                ps2.setInt(1,compte_id);
                ps2.setDouble(2,sa.getTauxInteret());
                ps2.setDouble(3,sa.getLimiteRetrait());
                ps2.executeUpdate();
            }

            conn.commit();
        } catch (SQLException e){
            e.printStackTrace();
        }
    }


    @Override
    public List<Account> findAll(){
        List<Account> liste = new ArrayList<>();

        String sql = "SELECT c.id, c.client_id, c.devise, c.solde, cc.decouvert, ce.taux_interet, ce.limite_retrait " +
                "FROM compte c " +
                "LEFT JOIN compte_courant cc ON c.id = cc.compte_id " +
                "LEFT JOIN compte_epargne ce ON c.id = ce.compte_id";

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                int id = rs.getInt("id");
                int clientId = rs.getInt("client_id");
                String devise = rs.getString("devise");
                double solde = rs.getDouble("solde");

                Object decouvertObj = rs.getObject("decouvert");
                Object tauxObj = rs.getObject("taux_interet");
                Object limiteObj = rs.getObject("limite_retrait");

                if(decouvertObj != null){
                    double decouvert = (Double) decouvertObj;
                    CurrentAccount ca = new CurrentAccount(id, clientId, solde, devise, decouvert);
                    liste.add(ca);
                } else if(tauxObj != null){
                    double taux_interet = (Double) tauxObj;
                    double limite_retrait = (Double) limiteObj;
                    SavingsAccount sa = new SavingsAccount(id, clientId, solde, devise, taux_interet, limite_retrait);
                    liste.add(sa);
                }
            }


        } catch (SQLException e){
            e.printStackTrace();
        }
        return liste;
    }



    @Override
    public Account findByAccountId(int id){
        String sql = "SELECT c.id, c.client_id, c.devise, c.solde, cc.decouvert, ce.taux_interet, ce.limite_retrait " +
                "FROM compte c " +
                "LEFT JOIN compte_courant cc ON c.id = cc.compte_id " +
                "LEFT JOIN compte_epargne ce ON c.id = ce.compte_id " +
                "WHERE c.id = ?";


        CurrentAccount ca = null;
        SavingsAccount sa = null;
        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                int clientId = rs.getInt("client_id");
                String devise = rs.getString("devise");
                double solde = rs.getDouble("solde");
                double decouvert = rs.getDouble("decouvert");
                double taux_interet = rs.getDouble("taux_interet");
                double limite_retrait = rs.getDouble("limite_retrait");

                if(rs.getObject("decouvert")!=null){
                    ca = new CurrentAccount(id, clientId, solde, devise, decouvert);
                    return ca;
                } else if(rs.getObject("taux_interet")!=null){
                    sa = new SavingsAccount(id, clientId, solde, devise, taux_interet, limite_retrait);
                    return sa;
                }
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }



}
