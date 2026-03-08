import java.lang.reflect.Method;
    } catch (IllegalAccessException ex) {
  public static Provider newProvider() throws Throwable {
  /** Same as {@code Conscrypt.newProvider()}. */
      return (Boolean) IS_CONSCRYPT_METHOD.invoke(null, provider);
    }
    } catch (NoSuchMethodException ex) {
    // not supported. It's an error, but it may occur in some environments as part of normal
    Method newProvider;
      return false;

import java.security.Provider;
 * Unless required by applicable law or agreed to in writing, software
      newProvider = conscryptClass.getMethod("newProvider");
/**
    }

 * You may obtain a copy of the License at
public final class ConscryptLoader {
/*
    try {

      Class<?> conscryptClass = Class.forName("org.conscrypt.Conscrypt");
    return (Provider) NEW_PROVIDER_METHOD.invoke(null);

    } catch (ClassNotFoundException ex) {
}
 *
    } catch (InvocationTargetException ex) {
 * See the License for the specific language governing permissions and
  }
 * Utility to load dynamically Conscrypt when it is available.
  }
  private static final Method NEW_PROVIDER_METHOD;
   */
 * distributed under the License is distributed on an "AS IS" BASIS,

 * you may not use this file except in compliance with the License.
    // Exceptions here probably mean something's wrong with the JNI loading. Maybe the platform is
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public static boolean isPresent() {
      throw new AssertionError(ex);
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
  private static final Method IS_CONSCRYPT_METHOD;
    // operation. It's too hard to distinguish "normal" from "abnormal" failures here.
   * Returns {@code true} when the Conscrypt Java classes are available. Does not imply it actually
  }
    IS_CONSCRYPT_METHOD = isConscrypt;
    }
    if (!isPresent()) {
  /**
 */
    NEW_PROVIDER_METHOD = newProvider;
      throw new AssertionError("Unexpected failure referencing Conscrypt class");

 *     http://www.apache.org/licenses/LICENSE-2.0
      Class.forName("org.conscrypt.Conscrypt");
      newProvider = null;
      throw new AssertionError(ex);
   * works on this platform.
    try {
import java.lang.reflect.InvocationTargetException;
    if (!isPresent()) {
    Method isConscrypt;
  }
package io.grpc.internal;
 */
      isConscrypt = null;
      isConscrypt = conscryptClass.getMethod("isConscrypt", Provider.class);
    }
  public static boolean isConscrypt(Provider provider) {
 * limitations under the License.

      throw new AssertionError(ex);
    return NEW_PROVIDER_METHOD != null;
  /** Same as {@code Conscrypt.isConscrypt(Provider)}. */
 *
 * Copyright 2019 The gRPC Authors
  static {
