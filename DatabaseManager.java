import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/campus_wifi_db?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found in classpath!");
            e.printStackTrace();
        }
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }

    public static boolean validateLogin(String username, String password, boolean isAdmin) {
        String targetRole = isAdmin ? "ADMIN" : "USER";
        String query = "SELECT * FROM users WHERE LOWER(username) = LOWER(?) AND password = ? AND role = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, username.trim());
            stmt.setString(2, password.trim());
            stmt.setString(3, targetRole);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.err.println("Database error during login validation:");
            e.printStackTrace();
            return false;
        }
    }

    public static Object[][] getGuaranteedHubs() {
        String query = "SELECT location_name, vi_signal, airtel_signal, jio_signal, bsnl_signal FROM guaranteed_hubs";
        List<Object[]> rowList = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Object[] row = new Object[]{
                        rs.getString("location_name"),
                        rs.getString("vi_signal"),
                        rs.getString("airtel_signal"),
                        rs.getString("jio_signal"),
                        rs.getString("bsnl_signal")
                };
                rowList.add(row);
            }

        } catch (SQLException e) {
            System.err.println("Error fetching guaranteed hubs:");
            e.printStackTrace();
        }

        return rowList.toArray(new Object[0][]);
    }

    public static String getCoverageSpot(String blockName, String simName) {
        String query = "SELECT recommended_spot, signal_rating FROM coverage_spots WHERE block_name = ? AND sim_name = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, blockName);
            stmt.setString(2, simName);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String spot = rs.getString("recommended_spot");
                    String rating = rs.getString("signal_rating");
                    return "Optimal Spot (" + blockName + " - " + simName + "): " + spot + " [" + rating + "]";
                }
            }

        } catch (SQLException e) {
            System.err.println("Error querying coverage spots:");
            e.printStackTrace();
        }

        return "No specific data available for " + blockName + " on " + simName + ".";
    }

    public static boolean addCommunityHotspot(String location, String block, String floor, String sim, String reportType, String submittedBy) {
        String query = "INSERT INTO community_hotspots (location_name, block_number, floor_number, sim_service, report_type, is_approved, submitted_by) VALUES (?, ?, ?, ?, ?, 0, ?)";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, location.trim());
            stmt.setString(2, block);
            stmt.setString(3, floor);
            stmt.setString(4, sim);
            stmt.setString(5, reportType);
            stmt.setString(6, submittedBy);

            int rowsInserted = stmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            System.err.println("Error inserting community hotspot submission:");
            e.printStackTrace();
            return false;
        }
    }

    // UPDATED: Fetches ALL community submissions (Pending and Approved) for Admin management
    public static Object[][] getAllCommunityHotspots() {
        String query = "SELECT report_id, location_name, block_number, floor_number, sim_service, report_type, is_approved, submitted_by, created_at FROM community_hotspots ORDER BY created_at DESC";
        List<Object[]> rowList = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int isApprovedInt = rs.getInt("is_approved");
                String statusStr = (isApprovedInt == 1) ? "Approved" : "Pending";

                Object[] row = new Object[]{
                        rs.getInt("report_id"),
                        rs.getString("location_name"),
                        rs.getString("block_number"),
                        rs.getString("floor_number"),
                        rs.getString("sim_service"),
                        rs.getString("report_type"),
                        statusStr,
                        rs.getString("submitted_by"),
                        rs.getTimestamp("created_at")
                };
                rowList.add(row);
            }

        } catch (SQLException e) {
            System.err.println("Error fetching community hotspots for admin:");
            e.printStackTrace();
        }

        return rowList.toArray(new Object[0][]);
    }

    public static boolean approveCommunityHotspot(int reportId) {
        String query = "UPDATE community_hotspots SET is_approved = 1 WHERE report_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, reportId);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error approving report:");
            e.printStackTrace();
            return false;
        }
    }

    public static boolean deleteCommunityHotspot(int reportId) {
        String query = "DELETE FROM community_hotspots WHERE report_id = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, reportId);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error deleting report:");
            e.printStackTrace();
            return false;
        }
    }

    public static List<String> getApprovedLocationsByBlock(String blockName) {
        String query = "SELECT DISTINCT location_name FROM community_hotspots WHERE block_number = ? AND is_approved = 1";
        List<String> approvedLocations = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, blockName);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    approvedLocations.add(rs.getString("location_name"));
                }
            }

        } catch (SQLException e) {
            System.err.println("Error fetching approved community locations:");
            e.printStackTrace();
        }

        return approvedLocations;
    }
}