package ch.zli.m223.service;

import ch.zli.m223.model.Project;
import ch.zli.m223.repository.ProjectRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.util.List;

@ApplicationScoped
public class ProjectService {

    @Inject
    ProjectRepository projectRepository;

    public List<Project> findAll() {
        return projectRepository.listAll();
    }

    public Project findById(Long id) {
        return projectRepository.findById(id);
    }

    @Transactional
    public Project createProject(Project project) {
        projectRepository.persist(project);
        return project;
    }

    @Transactional
    public Project updateProject(Long id, Project project) {
        Project existingProject = projectRepository.findById(id);
        if (existingProject == null) {
            return null;
        }
        existingProject.setName(project.getName());
        existingProject.setDescription(project.getDescription());
        return existingProject;
    }

    @Transactional
    public boolean deleteProject(Long id) {
        return projectRepository.deleteById(id);
    }
}

