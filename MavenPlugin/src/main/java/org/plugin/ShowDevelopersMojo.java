package org.plugin;

import org.apache.maven.model.Developer;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

import java.util.List;

@Mojo(name = "show-developers")
public class ShowDevelopersMojo extends AbstractMojo {

    @Parameter(defaultValue = "${project}", readonly = true)
    private MavenProject project;

    @Override
    public void execute() throws MojoExecutionException, MojoFailureException {
        List<Developer> developers = project.getDevelopers();
        if (developers.isEmpty()) {
            getLog().info("No developers found");
        }
        for (Developer developer : developers) {
            getLog().info("Developer: " + developer.getId());
            getLog().info("Name: " + developer.getName());
            getLog().info("Email: " + developer.getEmail());
            getLog().info("Role: " + developer.getRoles());
            getLog().info("TimeZone: " + developer.getTimezone());
        }
    }
}
