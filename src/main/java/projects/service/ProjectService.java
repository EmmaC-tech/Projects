package projects.service;

import java.util.List;
import java.util.NoSuchElementException;

import projects.entity.Project;
import projects.exception.DbException;
import projects.dao.ProjectDao;

public class ProjectService {

    private ProjectDao projectDao = new ProjectDao();

    // Add a project
    public Project addProject(Project project) {
        return projectDao.insertProject(project);
    }

    // Fetch all projects
    public List<Project> fetchAllProjects() {
        return projectDao.fetchAllProjects();
    }

    // Fetch project by ID (throws exception if not found)
    public Project fetchProjectById(Integer projectId) {
        return projectDao.fetchProjectById(projectId)
                .orElseThrow(() -> new NoSuchElementException(
                        "Project with project ID=" + projectId + " does not exist."));
    }

    // Modify project details
    public void modifyProjectDetails(Project project) {
        boolean success = projectDao.modifyProjectDetails(project);
        if (!success) {
            throw new DbException("Project with ID=" + project.getProjectId() + " does not exist.");
        }
    }

    // Delete project
    public void deleteProject(Integer projectId) {
        boolean success = projectDao.deleteProject(projectId);
        if (!success) {
            throw new DbException("Project with ID=" + projectId + " does not exist.");
        }
    }

    // Optional: For initial testing
    public void createAndPopulateTables() {
        projectDao.createAndPopulateTables();
    }

    // Getters/Setters (if needed)
    public ProjectDao getProjectDao() { return projectDao; }
    public void setProjectDao(ProjectDao projectDao) { this.projectDao = projectDao; }
}


