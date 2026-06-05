package com.bankingsystem;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccDAO {

    public void createAccount(String name,
                              double balance,
                              String type) {

        String sql =
                "INSERT INTO accounts(name,balance,type) VALUES(?,?,?)";

        try (
                Connection con = DBcon.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, name);
            ps.setDouble(2, balance);
            ps.setString(3, type);

            ps.executeUpdate();

            System.out.println("Account Created Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Acc> getAllAccounts() {

        List<Acc> accounts =
                new ArrayList<>();

        String sql =
                "SELECT * FROM accounts";

        try (
                Connection con = DBcon.getConnection();
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            while (rs.next()) {

                Acc account =
                        new Acc(
                                rs.getInt("id"),
                                rs.getString("name"),
                                rs.getDouble("balance"),
                                rs.getString("type")
                        );

                accounts.add(account);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return accounts;
    }
    public void deposit(int accountId,
                        double amount) {

        String sql =
                "UPDATE accounts " +
                        "SET balance = balance + ? " +
                        "WHERE id = ?";

        try (
                Connection con =
                        DBcon.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);

            int rows =
                    ps.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Deposit Successful!"
                );

            } else {

                System.out.println(
                        "Account Not Found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    public void withdraw(int accountId,
                         double amount) {

        try (
                Connection con =
                        DBcon.getConnection()
        ) {

            String checkSql =
                    "SELECT balance FROM accounts WHERE id=?";

            PreparedStatement checkPs =
                    con.prepareStatement(checkSql);

            checkPs.setInt(1, accountId);

            ResultSet rs =
                    checkPs.executeQuery();

            if (rs.next()) {

                double balance =
                        rs.getDouble("balance");

                if (balance >= amount) {

                    String updateSql =
                            "UPDATE accounts " +
                                    "SET balance = balance - ? " +
                                    "WHERE id=?";

                    PreparedStatement updatePs =
                            con.prepareStatement(updateSql);

                    updatePs.setDouble(1, amount);
                    updatePs.setInt(2, accountId);

                    updatePs.executeUpdate();

                    System.out.println(
                            "Withdrawal Successful!"
                    );

                } else {

                    System.out.println(
                            "Insufficient Balance!"
                    );
                }

            } else {

                System.out.println(
                        "Account Not Found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
    public void checkBalance(int accountId) {

        String sql =
                "SELECT balance FROM accounts WHERE id=?";

        try (
                Connection con =
                        DBcon.getConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql)
        ) {

            ps.setInt(1, accountId);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "Current Balance = " +
                                rs.getDouble("balance")
                );

            } else {

                System.out.println(
                        "Account Not Found!"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}