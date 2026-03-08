import java.io.IOException;
public class ReplacingClassLoader extends ClassLoader {
  }
      return getParent().getResources(replacement);
   */
  }

    }

 */
    return super.getResources(name);
 * Copyright 2016 The gRPC Authors
   * Construct an instance where {@code replacement} is loaded instead of {@code resource}.
  public URL getResource(String name) {
  public Enumeration<URL> getResources(String name) throws IOException {
package io.grpc;
    super(parent);
    this.resource = resource;
    this.replacement = replacement;
 *
    }
 * Unless required by applicable law or agreed to in writing, software
    return super.getResource(name);
 *     http://www.apache.org/licenses/LICENSE-2.0
  private final String resource;
  @Override

 * A ClassLoader to help test service providers.
    if (resource.equals(name)) {
}
  @Override
 *
 *
/*


 * See the License for the specific language governing permissions and

    if (resource.equals(name)) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
  }

 * limitations under the License.
 */
 * you may not use this file except in compliance with the License.
import java.util.Enumeration;
 * distributed under the License is distributed on an "AS IS" BASIS,
  private final String replacement;
  public ReplacingClassLoader(ClassLoader parent, String resource, String replacement) {
import java.net.URL;
 * You may obtain a copy of the License at
/**
      return getParent().getResource(replacement);
