//package database;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.util.ArrayList;
//
//public class TimeperiodeRepository {
//    public List<Timeperiode> initializeTimeperiod() throws SQLException {
//        List<Timeperiode> Timeperiodes = new ArrayList<>();
//        String sql = "SELECT * FROM ????";
//
//
//        try (Connection conn = databasecon.getConnection()) {
//            PreparedStatement stmt = conn.prepareStatement(sql);
//            ResultSet rs = stmt.executeQuery();
//
//
//            while (rs.next()) {
//                Timeperiode timeperiode = createTimeperiodeFromResultset(rs);
//                if (timeperiode != null) {
//                    timeperiodes.add(timeperiode);
//                }
//            }
//        } catch (SQLException e) {
//            throw new RuntimeException("failed to initialize timeperiode");
//        }
//        return timeperiodes;
//    }
//    private Timeperiode createTimeperiodeFromResultset(ResultSet rs) throws SQLException {
//        String name = rs.getString("periodename");
//        String description = rs.getString("description");
//        Integer ID = rs.getInt("ID");
//    }
//
//}
