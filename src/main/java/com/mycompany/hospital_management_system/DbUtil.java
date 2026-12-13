package com.mycompany.hospital_management_system;

import java.awt.Component;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Small helpers shared by the panels, so the database code lives in one place.
 */
public final class DbUtil {

    private static final Logger LOGGER = Logger.getLogger(DbUtil.class.getName());

    private DbUtil() {
    }

    /** Runs a SELECT and fills the table. The query must return the same columns the table shows. */
    public static void loadTable(Component parent, JTable table, String sql, Object... params) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
        try (Connection conn = DatabaseConnection.getConnection()) {
            if (conn == null) {
                return;
            }
            try (PreparedStatement pst = prepare(conn, sql, params);
                 ResultSet rs = pst.executeQuery()) {
                int cols = rs.getMetaData().getColumnCount();
                while (rs.next()) {
                    Object[] row = new Object[cols];
                    for (int i = 0; i < cols; i++) {
                        Object value = rs.getObject(i + 1);
                        row[i] = value == null ? "" : value.toString();
                    }
                    model.addRow(row);
                }
            }
        } catch (SQLException e) {
            showError(parent, "Loading data", e);
        }
    }

    /** True if the SELECT returns at least one row. */
    public static boolean exists(Connection conn, String sql, Object... params) throws SQLException {
        try (PreparedStatement pst = prepare(conn, sql, params);
             ResultSet rs = pst.executeQuery()) {
            return rs.next();
        }
    }

    /** Runs an INSERT, UPDATE or DELETE and returns the number of rows changed. */
    public static int execute(Connection conn, String sql, Object... params) throws SQLException {
        try (PreparedStatement pst = prepare(conn, sql, params)) {
            return pst.executeUpdate();
        }
    }

    private static PreparedStatement prepare(Connection conn, String sql, Object... params) throws SQLException {
        PreparedStatement pst = conn.prepareStatement(sql);
        for (int i = 0; i < params.length; i++) {
            pst.setObject(i + 1, params[i]);
        }
        return pst;
    }

    /** Logs the full error (see the NetBeans Output window) and shows a short message to the user. */
    public static void showError(Component parent, String action, Exception e) {
        LOGGER.log(Level.SEVERE, action + " failed", e);
        JOptionPane.showMessageDialog(parent, action + " failed. Check the details and try again.");
    }

    /** Converts a date spinner's value to a SQL date. */
    public static java.sql.Date toSqlDate(Object spinnerValue) {
        return new java.sql.Date(((java.util.Date) spinnerValue).getTime());
    }

    /** Converts a time spinner's value to a SQL time with the seconds set to zero. */
    public static java.sql.Time toSqlTime(Object spinnerValue) {
        String hhmm = new SimpleDateFormat("HH:mm").format((java.util.Date) spinnerValue);
        return java.sql.Time.valueOf(hhmm + ":00");
    }

    /** Null-safe toString. */
    public static String str(Object o) {
        return o == null ? "" : o.toString();
    }
}
