 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.io.File;
  @TaskAction
import org.gradle.api.DefaultTask;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.TaskExecutionException;
    if (packageLeakDetected) {
import java.util.Enumeration;
 *
  public CheckPackageLeakageTask() {
            System.out.println("WARNING: package leaked, may need relocation: " + entry.getName());
  abstract ConfigurableFileCollection getFiles();
      throw new TaskExecutionException(this,
  @Classpath
  abstract Property<String> getPrefix();
 */
      try (JarFile jf = new JarFile(jar)) {
    for (File jar : getFiles()) {
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
import org.gradle.api.tasks.Classpath;
    }
    String jarEntryPrefixName = getPrefix().get().replace('.', '/');
            packageLeakDetected = true;
      }


          if (entry.getName().endsWith(".class")
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.io.IOException;
public abstract class CheckPackageLeakageTask extends DefaultTask {

import java.util.jar.JarFile;
/** Verifies all class files within jar files are in a specified Java package. */
    }
          new IllegalStateException("Resource leakage detected!"));
}
  public void checkLeakage() throws IOException {
 * Licensed under the Apache License, Version 2.0 (the "License");
    // Fake output for UP-TO-DATE checking
          JarEntry entry = e.nextElement();
import org.gradle.api.tasks.Input;
/*
  }
 *
 * You may obtain a copy of the License at
              && !entry.getName().startsWith(jarEntryPrefixName)) {
        for (Enumeration<JarEntry> e = jf.entries(); e.hasMoreElements(); ) {
        }
import org.gradle.api.file.ConfigurableFileCollection;
    getOutputs().file(getProject().getLayout().getBuildDirectory().file("tmp/" + getName()));
package io.grpc.gradle;
    boolean packageLeakDetected = false;
 * Unless required by applicable law or agreed to in writing, software
          }
import java.util.jar.JarEntry;

  @Input
 * you may not use this file except in compliance with the License.
import org.gradle.api.tasks.TaskAction;
 * Copyright 2023 The gRPC Authors
 * limitations under the License.

 * See the License for the specific language governing permissions and

