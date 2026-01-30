//package database;
//
//import java.sql.SQLException;
//
//public class TidsrejsemaskineRepository {
//    public List<Tidsrejsemaskine> initializeTidsrejsemaskine() throws SQLException;
//    List<Tidsrejsemaskine> Tidsrejsemaskiner = new ArrayList<>();
//    String sql = "SELECT * FROM ????";
//
//    try(Connection conn = databasecon.getConnection()) {
//        PreparedStatement stmt = conn.prepareStatement(sql);
//        ResultSet rs = stmt.executeQuery();
//
//        while (rs.next()) {
//            Tidsrejsemaskine tidsrejsemaskine = createCustomerFromResultset(rs);
//            if (tidsrejsemaskine != null) {
//                tidsrejsemaskiner.add(tidsrejsemaskine);
//            }
//        }
//    }catch(SQLException e) {
//        throw new RuntimeException("failed to initialize tidsrejsemaskiner");
//    }
//    return tidsrejsemaskiner;
//}
//private Tidsrejsemaskiner createTidsrejsemaskineFromResultSet(ResultSet rs) throws SQLException {
//    String name = rs.getString("name");
//    Integer capacitet = rs.getInt("capacitet");
//    String status = rs.getString("status");
//    Integer ID = rs.getString("ID");
//}