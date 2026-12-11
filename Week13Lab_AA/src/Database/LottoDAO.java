package Database;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class LottoDAO {

    public static void saveNumbers(String numbers) {

        String sql =
                "INSERT INTO lotto_results(generated_numbers) VALUES(?)";

        try (
                Connection conn =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {
            ps.setString(1, numbers);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}