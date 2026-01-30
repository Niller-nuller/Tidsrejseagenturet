package database;

//public class BookingRepository {
    //    public List<Booking> initializeBooking() throws SQLException {
//        Líst<Booking> Bookings = new ArrayList<>();
//        String sql = "SELECT * FROM ????";
//
//
//        try (Connection conn = databasecon.getConnection()) {
//            PreparedStatement ps = conn.prepareStatement(sql);
//            ResultSet rs = ps.executeQuery();
//
//            while (rs.next()) {
//                Boking booking = createBookingFromResult(rs);
//                if (booking != null) {
//                    Bookings.add(booking);
//                }
//            }
//        }catch(SQLException e) {
//            throw new RuntimeException("failed to initialize booking");
//        }
//        return booking;
//    }
//    private Booking createBookingFromResult(ResultSet rs) throws SQLException {
//        Integer ID = rs.getInt("ID");
//        Integer customerID = rs.getInt("CUSTOMER_ID");
//        Integer timeMachineID = rs.getInt("TIME_MACHINE_ID");
//        Integer timePeriodID = rs.getInt("TIME_PERIOD");
//        Integer guideID = rs.getInt("GUIDE_ID");
//    }
//}

