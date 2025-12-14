package projects;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

import projects.entity.Project;
import projects.exception.DbException;
import projects.service.ProjectService;

public class ProjectsApp {
    private Scanner scanner = new Scanner(System.in);
    private ProjectService projectService = new ProjectService();
    private Project curProject;

    // @formatter:off
    private List<String> operations = List.of(
        "1) Add a project",
        "2) List projects",
        "3) Select a project",
        "4) Update project details",
        "5) Delete a project"
    );
    //@formatter:on

    public static void main(String[] args) {
        new ProjectsApp().processUserSelection();
    }

    private void processUserSelection() {
        boolean done = false;

        while (!done) {
            int selection = getUserSelection();

            try {
                switch (selection) {
                    case -1:
                        done = exitMenu();
                        break;
                    case 1:
                        createProject();
                        break;
                    case 2:
                        listProjects();
                        break;
                    case 3:
                        selectProject();
                        break;
                    case 4:
                        updateProjectDetails();
                        break;
                    case 5:
                        deleteProject();
                        break;
                    default:
                        System.out.println("\n" + selection + " is not valid. Try again.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("\nError: " + e.toString() + " Try again.");
                e.printStackTrace();
            }
        }
    }

    private void createProject() {
        String projectName = getStringInput("Enter the project name");
        BigDecimal estimatedHours = getDecimalInput("Enter the estimated hours");
        BigDecimal actualHours = getDecimalInput("Enter the actual hours");
        Integer difficulty = getIntInput("Enter the project difficulty (1-5)");
        String notes = getStringInput("Enter the project notes");

        Project project = new Project();
        project.setProjectName(projectName);
        project.setEstimatedHours(estimatedHours);
        project.setActualHours(actualHours);
        project.setDifficulty(difficulty);
        project.setNotes(notes);

        Project dbProject = projectService.addProject(project);
        System.out.println("You have successfully created project: " + dbProject.getProjectName());
    }

    private void listProjects() {
        List<Project> projects = projectService.fetchAllProjects();
        System.out.println("\nProjects:");
        projects.forEach(p -> System.out.println("  " + p.getProjectId() + ": " + p.getProjectName()));
    }

    private void selectProject() {
        listProjects();

        Integer projectId = getIntInput("Enter a project ID to select a project");
        if (projectId == null) return;
        curProject = null;

        try {
            curProject = projectService.fetchProjectById(projectId);
            System.out.println("\nSelected project: " + curProject.getProjectName());

            System.out.println("Estimated Hours: " + curProject.getEstimatedHours());
            System.out.println("Actual Hours: " + curProject.getActualHours());
            System.out.println("Difficulty: " + curProject.getDifficulty());
            System.out.println("Notes: " + curProject.getNotes());

            System.out.println("\nMaterials:");
            if (curProject.getMaterials().isEmpty()) System.out.println("  None");
            else curProject.getMaterials().forEach(m -> System.out.println("  " + m));

            System.out.println("\nSteps:");
            if (curProject.getSteps().isEmpty()) System.out.println("  None");
            else curProject.getSteps().forEach(s -> System.out.println("  " + s));

            System.out.println("\nCategories:");
            if (curProject.getCategories().isEmpty()) System.out.println("  None");
            else curProject.getCategories().forEach(c -> System.out.println("  " + c));

        } catch (Exception e) {
            System.out.println("Invalid project ID selected.");
        }
    }

    private void updateProjectDetails() {
        if (curProject == null) {
            System.out.println("\nPlease select a project.");
            return;
        }

        String projectName = getStringInput("Enter project name [" + curProject.getProjectName() + "]");
        BigDecimal estimatedHours = getDecimalInput("Enter estimated hours [" + curProject.getEstimatedHours() + "]");
        BigDecimal actualHours = getDecimalInput("Enter actual hours [" + curProject.getActualHours() + "]");
        Integer difficulty = getIntInput("Enter difficulty [" + curProject.getDifficulty() + "]");
        String notes = getStringInput("Enter notes [" + curProject.getNotes() + "]");

        Project updatedProject = new Project();
        updatedProject.setProjectId(curProject.getProjectId());
        updatedProject.setProjectName(projectName != null ? projectName : curProject.getProjectName());
        updatedProject.setEstimatedHours(estimatedHours != null ? estimatedHours : curProject.getEstimatedHours());
        updatedProject.setActualHours(actualHours != null ? actualHours : curProject.getActualHours());
        updatedProject.setDifficulty(difficulty != null ? difficulty : curProject.getDifficulty());
        updatedProject.setNotes(notes != null ? notes : curProject.getNotes());

        projectService.modifyProjectDetails(updatedProject);
        curProject = projectService.fetchProjectById(curProject.getProjectId());
        System.out.println("Project updated successfully!");
    }

    private void deleteProject() {
        listProjects();
        Integer projectId = getIntInput("Enter project ID to delete");
        if (projectId == null) return;

        projectService.deleteProject(projectId);

        if (curProject != null && curProject.getProjectId().equals(projectId)) curProject = null;
        System.out.println("Project deleted successfully!");
    }

    private int getUserSelection() {
        printOperations();
        Integer input = getIntInput("Enter a menu selection");
        return Objects.isNull(input) ? -1 : input;
    }

    private Integer getIntInput(String prompt) {
        System.out.print(prompt + ": ");
        String line = scanner.nextLine().trim();
        if (line.isBlank()) return null;

        try {
            return Integer.valueOf(line);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return null;
        }
    }

    private String getStringInput(String prompt) {
        System.out.print(prompt + ": ");
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? null : input;
    }

    private BigDecimal getDecimalInput(String prompt) {
        String input = getStringInput(prompt);
        if (input == null) return null;

        try {
            return new BigDecimal(input).setScale(2);
        } catch (NumberFormatException e) {
            throw new DbException("Invalid decimal number: " + input);
        }
    }

    private void printOperations() {
        System.out.println("\nThese are the available selections. Press the Enter key to quit:");
        operations.forEach(op -> System.out.println(" " + op));

        if (curProject == null) System.out.println("\nYou are not working with a project.");
        else System.out.println("\nYou are working with project: " + curProject.getProjectName());
    }

    private boolean exitMenu() {
        System.out.println("\nExiting the menu");
        return true;
    }

    public ProjectService getProjectService() { return projectService; }
    public void setProjectService(ProjectService projectService) { this.projectService = projectService; }
}
