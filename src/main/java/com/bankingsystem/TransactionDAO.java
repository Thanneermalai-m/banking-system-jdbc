package com.bankingsystem;

import java.sql.*;

public class TransactionDAO {

    public void transferMoney(int fromId,
                              int toId,
                              double amount) {

        Connection con = null;

        try {

            con = DBcon.getConnection();

            con.setAutoCommit(false);

            String checkSql =
                    "SELECT balance FROM accounts WHERE id=?";

            PreparedStatement checkPs =
                    con.prepareStatement(checkSql);

            checkPs.setInt(1, fromId);

            ResultSet rs =
                    checkPs.executeQuery();

            if (!rs.next()) {

                System.out.println("Sender Account Not Found");

                return;
            }

            double balance =
                    rs.getDouble("balance");

            if (balance < amount) {

                System.out.println("Insufficient Balance");

                return;
            }

            String withdrawSql =
                    "UPDATE accounts " +
                            "SET balance=balance-? " +
                            "WHERE id=?";

            PreparedStatement withdrawPs =
                    con.prepareStatement(withdrawSql);

            withdrawPs.setDouble(1, amount);
            withdrawPs.setInt(2, fromId);

            withdrawPs.executeUpdate();

            String depositSql =
                    "UPDATE accounts " +
                            "SET balance=balance+? " +
                            "WHERE id=?";

            PreparedStatement depositPs =
                    con.prepareStatement(depositSql);

            depositPs.setDouble(1, amount);
            depositPs.setInt(2, toId);

            depositPs.executeUpdate();

            String transactionSql =
                    "INSERT INTO transactions" +
                            "(from_acc,to_acc,amount) " +
                            "VALUES(?,?,?)";

            PreparedStatement transactionPs =
                    con.prepareStatement(transactionSql);

            transactionPs.setInt(1, fromId);
            transactionPs.setInt(2, toId);
            transactionPs.setDouble(3, amount);

            transactionPs.executeUpdate();

            con.commit();

            System.out.println(
                    "Transfer Successful!"
            );

        } catch (Exception e) {

            try {

                if (con != null) {

                    con.rollback();
                }

            } catch (Exception ex) {

                ex.printStackTrace();
            }

            e.printStackTrace();

        } finally {

            try {

                if (con != null) {

                    con.setAutoCommit(true);

                    con.close();
                }

            } catch (Exception e) {

                e.printStackTrace();
            }
        }
    }

    public void showTransactions() {

        String sql =
                "SELECT * FROM transactions";

        try (
                Connection con =
                        DBcon.getConnection();

                Statement st =
                        con.createStatement();

                ResultSet rs =
                        st.executeQuery(sql)
        ) {

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("id")
                                + " From: " + rs.getInt("from_acc")
                                + " To: " + rs.getInt("to_acc")
                                + " Amount: " + rs.getDouble("amount")
                                + " Date: " + rs.getTimestamp("transaction_date")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}