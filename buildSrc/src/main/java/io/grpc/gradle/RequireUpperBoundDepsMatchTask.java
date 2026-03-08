    Attribute<String> category = Attribute.of("org.gradle.category", String.class);
import java.util.Queue;
    final DepAndParents parent;
      String gradleVersion = id.getVersion();
      this.parent = parent;
    // Category.CATEGORY_ATTRIBUTE is the inappropriate Attribute because it is "desugared".

    projectPath = getProject().getPath();
      DepAndParents element = this;
    final DependencyResult dep;
public abstract class RequireUpperBoundDepsMatchTask extends DefaultTask {
      Collections.reverse(parents);
/**

  abstract Property<ResolvedComponentResult> getRoot();
  abstract Property<String> getConfigurationName();

      if (found.contains(artifact))
    // Fake output for UP-TO-DATE checking
      ModuleVersionIdentifier id = result.getSelected().getModuleVersion();

 */
 * you may not use this file except in compliance with the License.
 * same as if we used Maven Enforcer's requireUpperBoundDeps in a Maven build. Gradle selects the
import org.gradle.api.artifacts.component.ModuleComponentSelector;
        queue.add(new DepAndParents(dep, depAndParents, artifact + ":" + mavenVersion));
          != Category.LIBRARY)
        continue;
        return;
import java.util.Set;
      }
      if (!mavenVersion.equals(gradleVersion) && !mavenVersion.equals("[" + gradleVersion + "]")) {
    getOutputs().file(getProject().getLayout().getBuildDirectory().file("tmp/" + getName()));
      }
import org.gradle.api.provider.Property;
import org.gradle.api.artifacts.result.ResolvedDependencyResult;
import org.gradle.api.artifacts.Configuration;
      List<String> parents = new ArrayList<>();
      this.parentName = parentName;
            projectPath, getConfigurationName().get()));
 * Unless required by applicable law or agreed to in writing, software
        element = element.parent;
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at


    }
 * Verifies that Maven would select the same versions as Gradle selected. This is essentially the

      if (result.getResolvedVariant().getAttributes().getAttribute(category)
    for (DependencyResult dep : getRoot().get().getDependencies()) {
  }
  public void setConfiguration(Configuration conf) {
            artifact, mavenVersion, gradleVersion, depAndParents.getParents(),
import org.gradle.api.artifacts.ModuleVersionIdentifier;
      }
  }

  @Input
    getRoot().set(conf.getIncoming().getResolutionResult().getRootComponent());
      String mavenVersion;
import org.gradle.api.tasks.TaskAction;
  @Input
    // select the same version.
        throw new RuntimeException(String.format(
        parents.add(element.parentName);
    }
      DepAndParents depAndParents = queue.remove();
  public void checkDeps() {
import java.util.List;
        mavenVersion = projectVersion;
 * limitations under the License.
      }
import java.util.ArrayDeque;
 * distributed under the License is distributed on an "AS IS" BASIS,
 * upperBound, so if Maven selects a different version there is a downgrade.
  }

      if (result.getRequested() instanceof ProjectComponentSelector) {
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Copyright 2023 The gRPC Authors
      ResolvedDependencyResult result = (ResolvedDependencyResult) depAndParents.dep;
      for (DependencyResult dep : result.getSelected().getDependencies()) {
 * See the License for the specific language governing permissions and
import java.util.HashSet;
import org.gradle.api.tasks.Input;

        mavenVersion = ((ModuleComponentSelector) result.getRequested()).getVersion();
 */
            + " Run './gradlew %s:dependencies --configuration %s' to diagnose",
      found.add(artifact);
  private final String projectPath;
import java.util.Collections;
import org.gradle.api.artifacts.component.ProjectComponentSelector;
    Queue<DepAndParents> queue = new ArrayDeque<>();
        // Assume all projects use the same version.
import java.util.ArrayList;
import org.gradle.api.artifacts.result.DependencyResult;
      // Only libraries are "deps" in the typical sense, and non-libraries might not have versions.
import org.gradle.api.attributes.Attribute;
      String artifact = id.getGroup() + ":" + id.getName();
}
 *     http://www.apache.org/licenses/LICENSE-2.0

    public DepAndParents(DependencyResult dep, DepAndParents parent, String parentName) {
  private final String projectVersion;
 *
  @TaskAction
  }
            "Maven version skew: %s (%s != %s) Bad version dependency path: %s"
      queue.add(new DepAndParents(dep, null, projectPath));
      } else {
 *
    public List<String> getParents() {
      this.dep = dep;
  public RequireUpperBoundDepsMatchTask() {
      return parents;
package io.grpc.gradle;
import org.gradle.api.attributes.Category;
    // Breadth-first search like Maven for dependency resolution. Check and Maven and Gradle would
/*
    }
    projectVersion = getProject().getVersion().toString();
    getConfigurationName().set(conf.getName());
    }
import org.gradle.api.artifacts.result.ResolvedComponentResult;
      while (element != null) {
    while (!queue.isEmpty()) {
    final String parentName;

    // https://github.com/gradle/gradle/issues/8854


  static final class DepAndParents {
    Set<String> found = new HashSet<>();
import org.gradle.api.DefaultTask;
