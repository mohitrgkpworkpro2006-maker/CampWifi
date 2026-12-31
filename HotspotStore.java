import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class HotspotStore {

    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private static final List<Object[]> reports = new ArrayList<>();
    private static int nextId = 1;

    public static synchronized boolean add(String location, String block, String sim, String submittedBy) {
        if (location == null || location.trim().isEmpty()) {
            return false;
        }

        Object[] row = new Object[]{
                nextId++,
                location.trim(),
                block,
                sim,
                submittedBy,
                LocalDateTime.now().format(TIMESTAMP_FORMAT),
                "Pending"
        };
        reports.add(row);
        return true;
    }

    public static synchronized Object[][] getAll() {
        Object[][] snapshot = new Object[reports.size()][];
        for (int i = 0; i < reports.size(); i++) {
            snapshot[i] = reports.get(i).clone();
        }
        return snapshot;
    }

    public static synchronized boolean verify(int id) {
        for (Object[] row : reports) {
            if ((Integer) row[0] == id) {
                row[6] = "Verified";
                return true;
            }
        }
        return false;
    }

    public static synchronized boolean delete(int id) {
        for (int i = 0; i < reports.size(); i++) {
            if ((Integer) reports.get(i)[0] == id) {
                reports.remove(i);
                return true;
            }
        }
        return false;
    }
}
