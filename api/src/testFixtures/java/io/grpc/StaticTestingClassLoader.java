      throw new ClassNotFoundException(name, ex);

      }
  @Override
    }
    byte[] b;
import com.google.common.io.ByteStreams;
    if (is == null) {
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * Copyright 2017 The gRPC Authors
 * See the License for the specific language governing permissions and
import java.io.IOException;
  protected Class<?> loadClass(String name, boolean resolve) throws ClassNotFoundException {

import java.util.regex.Pattern;

          // This ClassLoader doesn't know a class with that name; that's part of normal operation
 * You may obtain a copy of the License at
    // Reverse normal loading order; check this class loader before its parent
    }
/*
 * A class loader that can be used to repeatedly trigger static initialization of a class. A new

  }
 *
import com.google.common.base.Preconditions;
 * Unless required by applicable law or agreed to in writing, software
      throw new ClassNotFoundException(name);
      throw new ClassNotFoundException(name);
    this.classesToDefine = Preconditions.checkNotNull(classesToDefine, "classesToDefine");
      }
      return klass;
      }
    if (!classesToDefine.matcher(name).matches()) {
      if (resolve) {
    try {
      b = ByteStreams.toByteArray(is);
  }
        resolveClass(klass);
 *     http://www.apache.org/licenses/LICENSE-2.0
    super(parent);
 */

          klass = findClass(name);
    }
      Class<?> klass = findLoadedClass(name);
 * instance is required per test.
/**
        klass = super.loadClass(name, false);
    }
  public StaticTestingClassLoader(ClassLoader parent, Pattern classesToDefine) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.io.InputStream;
 */
 * distributed under the License is distributed on an "AS IS" BASIS,
  private final Pattern classesToDefine;
 * limitations under the License.
        }
        try {
    synchronized (getClassLoadingLock(name)) {
        } catch (ClassNotFoundException e) {
    return defineClass(name, b, 0, b.length);
    InputStream is = getResourceAsStream(name.replace('.', '/') + ".class");
public final class StaticTestingClassLoader extends ClassLoader {
      if (klass == null) {

 *
  @Override
package io.grpc;
    } catch (IOException ex) {
  }
 *
      if (klass == null) {
}
  protected Class<?> findClass(String name) throws ClassNotFoundException {
