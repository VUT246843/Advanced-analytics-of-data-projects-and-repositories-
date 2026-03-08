    map.put("version", version);
          oldConf.getIncoming().getResolutionResult().getRootComponent(),
    private final String name;

  @Inject
      if (oldId != newId) {
 * Copyright 2023 The gRPC Authors
  }
    }
    updateConf.setTransitive(false);
          depMap(dep.getGroup(), dep.getName(), dep.getVersionConstraint().toString(), "pom"));
 * Unless required by applicable law or agreed to in writing, software
        versionSelector = "+";
 * Licensed under the Apache License, Version 2.0 (the "License");
/**
import org.gradle.api.artifacts.result.ResolvedDependencyResult;
            "- New version of libs.%s not resolved", name));
      DependencyResult newResult = lib.getNewResult().get().getDependencies().iterator().next();

      }
        System.out.println(String.format(
 * Checks every dependency in the version catalog to see if there is a newer version available. The

    List<String> fileComments = Files.lines(commentFile.getAsFile().toPath())
      String group, String name, String version, String classifier) {
    public Provider<ResolvedComponentResult> getNewResult() {
package io.grpc.gradle;
    @Input
      }
      throw new RuntimeException(
import org.gradle.api.artifacts.result.DependencyResult;
}
    updateConf.setVisible(false);
      Dependency oldDep = getProject().getDependencies().create(
      String name = parts[0].replaceAll("[_-]", ".");
    private final Provider<ResolvedComponentResult> newResult;
import java.util.LinkedHashSet;
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.nio.file.Files;
        System.out.println(String.format(
        .map(l -> l.replaceFirst("# *checkForUpdates:", "").trim())

        .collect(Collectors.toList());
import org.gradle.api.artifacts.result.ResolvedComponentResult;
      ModuleVersionIdentifier newId =
import org.gradle.api.provider.Provider;
        System.out.println(String.format(
import java.util.HashMap;
          newConf.getIncoming().getResolutionResult().getRootComponent()));

import java.io.IOException;
      Dependency newDep = getProject().getDependencies().create(
 * you may not use this file except in compliance with the License.
import java.util.Set;
      this.name = name;
        String name, Provider<ResolvedComponentResult> oldResult,
      oldConf.getDependencies().add(oldDep);

      if (oldResult instanceof UnresolvedDependencyResult) {
      Configuration newConf = updateConf.copy();
        throw new RuntimeException("Duplicate checkForUpdates comment for library: " + name);
        .filter(l -> l.matches("# *checkForUpdates:.*"))
      this.oldResult = oldResult;
  public CheckForUpdatesTask(Configuration updateConf, String catalog, RegularFile commentFile)
        continue;
  public void checkForUpdates() {
import java.util.Map;
  private static Map<String, String> depMap(
    map.put("name", name);
      if (aliasToVersionSelector.put(name, parts[1]) != null) {
    }
    if (!aliasToVersionSelector.isEmpty()) {
 */
          depMap(dep.getGroup(), dep.getName(), versionSelector, "pom"));
    public Library(
import org.gradle.api.file.RegularFile;
      String name = lib.getName();

      return newResult;
import org.gradle.api.artifacts.Dependency;
    public String getName() {
  @TaskAction
            "libs.%s = %s %s -> %s",

    @Input
import org.gradle.api.DefaultTask;
  }
import org.gradle.api.artifacts.VersionCatalog;
public abstract class CheckForUpdatesTask extends DefaultTask {
    }
    VersionCatalog versionCatalog = getProject().getExtensions().getByType(VersionCatalogsExtension.class).named(catalog);
    this.libraries = Collections.unmodifiableSet(libraries);
            name, newId.getModule(), oldId.getVersion(), newId.getVersion()));
    map.put("group", group);
  }
    map.put("classifier", classifier);
      String versionSelector = aliasToVersionSelector.remove(name);
  protected Set<Library> getLibraries() {
import org.gradle.api.tasks.Input;
      }
import java.util.stream.Collectors;
import org.gradle.api.artifacts.VersionCatalogsExtension;
      }
    for (Library lib : libraries) {
 */
    Map<String, String> map = new HashMap<>();
    }
 * limitations under the License.
 * passed configuration restricts the versions considered.
      String[] parts = comment.split(":", 2);
    Set<Library> libraries = new LinkedHashSet<Library>();
import org.gradle.api.artifacts.Configuration;
    for (String comment : fileComments) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    @Input
      throws IOException {

      }
    public Provider<ResolvedComponentResult> getOldResult() {


          "Unused checkForUpdates comments: " + aliasToVersionSelector.keySet());
    return libraries;
/*
 * You may obtain a copy of the License at
      return oldResult;
import org.gradle.api.tasks.Nested;
        continue;
import javax.inject.Inject;
    }
import java.util.List;

import org.gradle.api.tasks.TaskAction;
    return map;
  @Nested
  public static final class Library {
      Configuration oldConf = updateConf.copy();
      newConf.getDependencies().add(newDep);
    }
import org.gradle.api.artifacts.result.UnresolvedDependencyResult;
    // # checkForUpdates: library-name:1.2.+

    for (String name : versionCatalog.getLibraryAliases()) {
      return name;
      ModuleVersionIdentifier oldId =
import java.util.Collections;
          ((ResolvedDependencyResult) newResult).getSelected().getModuleVersion();
  private final Set<Library> libraries;
    // Check for overrides to the default version selection ('+'), using comments of the form:

  }
      if (newResult instanceof UnresolvedDependencyResult) {
 *
      DependencyResult oldResult = lib.getOldResult().get().getDependencies().iterator().next();
import org.gradle.api.artifacts.ModuleVersionIdentifier;
    private final Provider<ResolvedComponentResult> oldResult;
  }
    Map<String, String> aliasToVersionSelector = new HashMap<>(2*fileComments.size());
 * See the License for the specific language governing permissions and
        Provider<ResolvedComponentResult> newResult) {
          name,
      libraries.add(new Library(
      this.newResult = newResult;
 * distributed under the License is distributed on an "AS IS" BASIS,
            "- Current version of libs.%s not resolved", name));
      if (versionSelector == null) {
      org.gradle.api.artifacts.MinimalExternalModuleDependency dep = versionCatalog.findLibrary(name).get().get();

          ((ResolvedDependencyResult) oldResult).getSelected().getModuleVersion();
 *
    }
 *
    }

