//package database;
//
//import model.Customer;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//import java.util.List;
//
//public class CustomerRepository {
//    public List<Customer> initializeCustomer() throws SQLException {
//        List<Customer> Customers = new ArrayList<>();
//        String sql = "SELECT * FROM ????";
//
//        try(Connection conn = databasecon.getConnection()) {
//            PreparedStatement stmt = conn.prepareStatement(sql);
//            ResultSet rs = stmt.executeQuery();
//
//            while(rs.next()) {
//                Customer customer = createCustomerFromResultSet(rs);
//                if(customer != null) {
//                    customers.add(customer);
//                }
//            }
//        }catch(SQLException e){
//            throw new RuntimeException("failed to initialize customers");
//        }
//        return customers;
//    }
//    private Customer createCustomerFromResultSet(ResultSet rs) throws SQLException {
//        String name = rs.getString("name");
//        String email = rs.getString("email");
//        Integer ID = rs.getInt("ID");
//    }
//}
//w
//}
