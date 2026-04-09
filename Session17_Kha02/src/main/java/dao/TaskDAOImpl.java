package dao;

import db.DBUtility;
import model.entity.TaskEntity;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TaskDAOImpl implements ITaskDAO {

    @Override
    public void addTask(TaskEntity task) {
        Connection conn = null; CallableStatement stmt = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareCall("{call add_task(?, ?)}");
            stmt.setString(1, task.getTaskName());
            stmt.setString(2, task.getStatus());
            stmt.execute();
        } catch (SQLException e) { e.printStackTrace();
        } finally { DBUtility.closeAll(conn, stmt, null); }
    }

    @Override
    public List<TaskEntity> getAllTasks() {
        List<TaskEntity> list = new ArrayList<>();
        Connection conn = null; PreparedStatement stmt = null; ResultSet rs = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM list_tasks()");
            rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(new TaskEntity(rs.getInt("id"), rs.getString("task_name"), rs.getString("status")));
            }
        } catch (SQLException e) { e.printStackTrace();
        } finally { DBUtility.closeAll(conn, stmt, rs); }
        return list;
    }

    @Override
    public void updateTaskStatus(int id, String status) {
        Connection conn = null; CallableStatement stmt = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareCall("{call update_task_status(?, ?)}");
            stmt.setInt(1, id);
            stmt.setString(2, status);
            stmt.execute();
        } catch (SQLException e) { e.printStackTrace();
        } finally { DBUtility.closeAll(conn, stmt, null); }
    }

    @Override
    public void deleteTask(int id) {
        Connection conn = null; CallableStatement stmt = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareCall("{call delete_task(?)}");
            stmt.setInt(1, id);
            stmt.execute();
        } catch (SQLException e) { e.printStackTrace();
        } finally { DBUtility.closeAll(conn, stmt, null); }
    }

    @Override
    public List<TaskEntity> searchTaskByName(String taskName) {
        List<TaskEntity> list = new ArrayList<>();
        Connection conn = null; PreparedStatement stmt = null; ResultSet rs = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM search_task_by_name(?)");
            stmt.setString(1, taskName);
            rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(new TaskEntity(rs.getInt("id"), rs.getString("task_name"), rs.getString("status")));
            }
        } catch (SQLException e) { e.printStackTrace();
        } finally { DBUtility.closeAll(conn, stmt, rs); }
        return list;
    }

    @Override
    public Map<String, Long> getTaskStatistics() {
        Map<String, Long> stats = new HashMap<>();
        Connection conn = null; PreparedStatement stmt = null; ResultSet rs = null;
        try {
            conn = DBUtility.getConnection();
            stmt = conn.prepareStatement("SELECT * FROM task_statistics()");
            rs = stmt.executeQuery();
            while (rs.next()) {
                // Trong Postgres, hàm COUNT() trả về kiểu BIGINT tương đương kiểu Long trong Java
                stats.put(rs.getString("status"), rs.getLong("total"));
            }
        } catch (SQLException e) { e.printStackTrace();
        } finally { DBUtility.closeAll(conn, stmt, rs); }
        return stats;
    }
}
