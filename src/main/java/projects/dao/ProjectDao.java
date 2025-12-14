package projects.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import projects.entity.Project;
import projects.exception.DbException;

public class ProjectDao {

    // Insert a new project
    public Project insertProject(Project project) {
        final String sql = "INSERT INTO project (project_name, estimated_hours, actual_hours, difficulty, notes) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, project.getProjectName());
            stmt.setBigDecimal(2, project.getEstimatedHours());
            stmt.setBigDecimal(3, project.getActualHours());
            stmt.setInt(4, project.getDifficulty());
            stmt.setString(5, project.getNotes());

            int affectedRows = stmt.executeUpdate();

            if (affectedRows == 0) {
                throw new DbException("Creating project failed, no rows affected.");
            }

            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    project.setProjectId(keys.getInt(1));
                } else {
                    throw new DbException("Creating project failed, no ID obtained.");
                }
            }

            return project;

        } catch (SQLException e) {
            throw new DbException(e);
        }
    }

    // Fetch all projects
    public List<Project> fetchAllProjects() {
        final String sql = "SELECT project_id, project_name FROM project ORDER BY project_name";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            List<Project> projects = new ArrayList<>();
            while (rs.next()) {
                Project project = new Project();
                project.setProjectId(rs.getInt("project_id"));
                project.setProjectName(rs.getString("project_name"));
                projects.add(project);
            }
            return projects;

        } catch (SQLException e) {
            throw new DbException(e);
        }
    }

    // Fetch project by ID (with Optional)
    public Optional<Project> fetchProjectById(Integer projectId) {
        final String sql = "SELECT * FROM project WHERE project_id = ?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, projectId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Project project = new Project();
                    project.setProjectId(rs.getInt("project_id"));
                    project.setProjectName(rs.getString("project_name"));
                    project.setEstimatedHours(rs.getBigDecimal("estimated_hours"));
                    project.setActualHours(rs.getBigDecimal("actual_hours"));
                    project.setDifficulty(rs.getInt("difficulty"));
                    project.setNotes(rs.getString("notes"));
                    // TODO: Fetch materials, steps, categories if needed
                    return Optional.of(project);
                }
            }
            return Optional.empty();

        } catch (SQLException e) {
            throw new DbException(e);
        }
    }

    // Modify project details
    public boolean modifyProjectDetails(Project project) {
        final String sql = "UPDATE project SET project_name=?, estimated_hours=?, actual_hours=?, difficulty=?, notes=? "
                + "WHERE project_id=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, project.getProjectName());
            stmt.setBigDecimal(2, project.getEstimatedHours());
            stmt.setBigDecimal(3, project.getActualHours());
            stmt.setInt(4, project.getDifficulty());
            stmt.setString(5, project.getNotes());
            stmt.setInt(6, project.getProjectId());

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected == 1;

        } catch (SQLException e) {
            throw new DbException(e);
        }
    }

    // Delete project
    public boolean deleteProject(Integer projectId) {
        final String sql = "DELETE FROM project WHERE project_id=?";

        try (Connection conn = DbConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, projectId);
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected == 1;

        } catch (SQLException e) {
            throw new DbException(e);
        }
    }

    // Optional method for populating test data
    public void createAndPopulateTables() {
        // Your logic to insert default projects (or leave empty)
    }
}
