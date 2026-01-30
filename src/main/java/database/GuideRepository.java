//package database;

//public class GuideRepository {
//    public List<Guide> initializeGuide() throws SQLException {
//        List<Guide> Guides = new ArrayList<Guide>();
//        String sql = "SELECT * FROM ????";
//
//
//        try(Connection conn = databasecon.getConnection()) {
//            PreparedStatement ps = conn.prepareStatement(sql);
//            ResultSet rs = ps.executeQuery();
//
//            while (rs.next()) {
//                Guide guide = createGuideFromResultset(rs);
//                if (guide != null) {
//                    Guides.add(guide);
//                }
//            }
//        }catch(SQLException e) {
//            throw new RuntimeException("failed to initialize guide");
//        }
//        return guides;
//    }
//    private Guide createGuideFromResultset(ResultSet rs) throws SQLException {
//        String name = rs.getString("name");
//        String ID = rs.getString("ID");
//        String specialty = rs.getString("specialty");
//    }
//    return Guide;
//}

