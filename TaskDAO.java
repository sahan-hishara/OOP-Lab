/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.labsheet6;

/**
 *
 * @author sahan
 */
import java.sql.*;
import javax.swing.JOptionPane;

public class TaskDAO {
    public void addTask(Task t) {
        String sql = "INSERT INTO tasks (task_id, title, status) VALUES (?, ?, ?)";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, t.getId()); ps.setString(2, t.getTitle()); ps.setString(3, t.getStatus());
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Task Added Successfully!");
        } catch (SQLException e) { JOptionPane.showMessageDialog(null, "DB Error: " + e.getMessage()); }
    }

    public Task getTask(int id) {
        String sql = "SELECT * FROM tasks WHERE task_id = ?";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return new Task(rs.getInt("task_id"), rs.getString("title"), rs.getString("status"));
        } catch (SQLException e) { JOptionPane.showMessageDialog(null, "DB Error: " + e.getMessage()); }
        return null;
    }

    public void updateTask(Task t) {
        String sql = "UPDATE tasks SET title = ?, status = ? WHERE task_id = ?";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, t.getTitle()); ps.setString(2, t.getStatus()); ps.setInt(3, t.getId());
            if (ps.executeUpdate() > 0) JOptionPane.showMessageDialog(null, "Task Updated!");
            else JOptionPane.showMessageDialog(null, "Task ID not found!");
        } catch (SQLException e) { JOptionPane.showMessageDialog(null, "DB Error: " + e.getMessage()); }
    }

    public void deleteTask(int id) {
        String sql = "DELETE FROM tasks WHERE task_id = ?";
        try (Connection c = DatabaseConnection.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            if (ps.executeUpdate() > 0) JOptionPane.showMessageDialog(null, "Task Deleted!");
            else JOptionPane.showMessageDialog(null, "Task ID not found!");
        } catch (SQLException e) { JOptionPane.showMessageDialog(null, "DB Error: " + e.getMessage()); }
    }
}
