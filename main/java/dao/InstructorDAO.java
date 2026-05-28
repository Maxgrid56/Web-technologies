package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import util.DBUtil;

public class InstructorDAO {

    // Получить ID инструктора по ФИО (создать если не существует)
    private int getOrCreateInstructorId(String fio) {
        String selectSql = "SELECT id FROM instructors WHERE full_name = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(selectSql)) {
            ps.setString(1, fio);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        // Если не найден, создаём нового
        String insertSql = "INSERT INTO instructors (full_name) VALUES (?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, fio);
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при создании инструктора: " + fio);
            e.printStackTrace();
        }
        return -1;
    }
    
    // Получить ID без создания (только если существует)
    private int getInstructorId(String fio) {
        String sql = "SELECT id FROM instructors WHERE full_name = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, fio);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
    
    // Проверить существование таблицы данных инструктора
    public boolean tableExists(String fio) {
        int instructorId = getInstructorId(fio);
        if (instructorId == -1) return false;
        String tableName = "instr_data_" + instructorId;
        String sql = "SHOW TABLES LIKE ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tableName);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Проверить существование таблицы по имени (вспомогательный метод)
    private boolean tableExistsByName(String tableName) {
        String sql = "SHOW TABLES LIKE ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, tableName);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Создать таблицу для инструктора
    public void createTable(String fio) {
        int instructorId = getOrCreateInstructorId(fio);
        if (instructorId == -1) {
            System.err.println("Не удалось получить ID инструктора: " + fio);
            return;
        }
        String tableName = "instr_data_" + instructorId;
        
        // Проверяем, не существует ли уже таблица
        if (tableExistsByName(tableName)) {
            System.out.println("Таблица " + tableName + " уже существует");
            return;
        }
        
        String sql = "CREATE TABLE " + tableName + 
                    " (id INT AUTO_INCREMENT PRIMARY KEY, date DATE NOT NULL, units INT NOT NULL)";
        try (Connection conn = DBUtil.getConnection();
             Statement st = conn.createStatement()) {
            st.executeUpdate(sql);
        } catch (SQLException e) {
            System.err.println("Ошибка при создании таблицы " + tableName);
            e.printStackTrace();
        }
    }

    // Вставка единиц
    public void insertUnits(String fio, String date, int units) {
        int instructorId = getInstructorId(fio);
        if (instructorId == -1) {
            System.err.println("Инструктор не найден: " + fio);
            return;
        }
        String tableName = "instr_data_" + instructorId;
        String sql = "INSERT INTO " + tableName + " (date, units) VALUES (?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, date);
            ps.setInt(2, units);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Сумма за период
    public int sumUnitsForPeriod(String fio, String startDate, String endDate) {
        int instructorId = getInstructorId(fio);
        if (instructorId == -1) return 0;
        String tableName = "instr_data_" + instructorId;
        String sql = "SELECT COALESCE(SUM(units), 0) as total FROM " + tableName + " WHERE date BETWEEN ? AND ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, startDate);
            ps.setString(2, endDate);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Удаление инструктора
    public void deleteTable(String fio) {
        int instructorId = getInstructorId(fio);
        if (instructorId == -1) return;
        
        String tableName = "instr_data_" + instructorId;
        
        try (Connection conn = DBUtil.getConnection()) {
            // Удаляем таблицу данных
            try (Statement st = conn.createStatement()) {
                st.executeUpdate("DROP TABLE IF EXISTS " + tableName);
                
            }
            // Удаляем запись об инструкторе
            try (PreparedStatement ps = conn.prepareStatement("DELETE FROM instructors WHERE id = ?")) {
                ps.setInt(1, instructorId);
                ps.executeUpdate();
                
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Получить всех инструкторов
    public List<String> getAllInstructors() {
        List<String> instructors = new ArrayList<>();
        String sql = "SELECT full_name FROM instructors ORDER BY full_name";
        try (Connection conn = DBUtil.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                instructors.add(rs.getString("full_name"));
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при получении списка инструкторов");
            e.printStackTrace();
        }
        return instructors;
    }
}