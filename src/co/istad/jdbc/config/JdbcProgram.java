package co.istad.jdbc.config;

import java.sql.Connection;
import java.sql.SQLException;

public class JdbcProgram {
    public static void main(String[] args) {
        DbConfig.init();
        Connection conn = DbConfig.getInstance();
        System.out.println(conn);

        DbConfig.init();
        Connection conn2 = DbConfig.getInstance();
        System.out.println(conn2);

        DbConfig.init();
        Connection conn3 = DbConfig.getInstance();
        System.out.println(conn3);
        try{
            System.out.println(conn.getSchema());
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
