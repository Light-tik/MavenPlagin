package org.plugin;

import org.apache.maven.model.Developer;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.MojoFailureException;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.project.MavenProject;

import java.util.List;
import java.util.Objects;

@Mojo(name = "show-developers", defaultPhase = LifecyclePhase.VERIFY)
public class ShowDevelopersMojo extends AbstractMojo {

    @Parameter(defaultValue = "${project}", readonly = true)
    private MavenProject project;

    @Override
    public void execute() throws MojoExecutionException, MojoFailureException {
        List<Developer> developers = project.getDevelopers();
        if (developers.isEmpty()) {
            getLog().warn("No developers found");
        }
        for (Developer developer : developers) {
            String roles = developer.getRoles() == null || developer.getRoles().isEmpty()
                    ? "no roles"
                    : developer.getRoles().toString();

            getLog().info("Developer: " + Objects.toString(developer.getId(), "unknown id"));
            getLog().info("Name: " + Objects.toString(developer.getName(), "unknown name"));
            getLog().info("Email: " + Objects.toString(developer.getEmail(), "unknown email"));
            getLog().info("Role: " + roles);
            getLog().info("TimeZone: " + Objects.toString(developer.getTimezone(), "default timezone"));
        }
    }
}
