package io.grpc.binder.internal;
              Context.class.getMethod("createContextAsUser", UserHandle.class, int.class);
 * privileged apps installed on the system image app can call them, even using reflection, and this
        }
 */
    return (Context) createContextAsUserMethod.invoke(context, userHandle, flags);
 * limitations under the License.
   *
 */
    }
import android.os.UserHandle;
 * reminder to do that. See
 * You may obtain a copy of the License at
 *

  /**
 * distributed under the License is distributed on an "AS IS" BASIS,
/**
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          createContextAsUserMethod =
      }
 *
  public static Context createContextAsUser(Context context, UserHandle userHandle, int flags)
 * wrapper doesn't change that. Callers are responsible for ensuring that the host app actually has
 * "non-SDK" elements simply don't exist from our compiler's perspective. Instead we resort to
 * Copyright 2025 The gRPC Authors
}
   * Returns a new Context object whose methods act as if they were running in the given user.

    if (createContextAsUserMethod == null) {
 * <p>Modern Android's JRE also limits the visibility of these methods at *runtime*. Only certain
 * you may not use this file except in compliance with the License.
final class SystemApis {
 * are "system apps" entitled to do so. Being a library built outside the Android source tree, these

 *     http://www.apache.org/licenses/LICENSE-2.0
      synchronized (SystemApis.class) {
      throws ReflectiveOperationException {
 * <p>grpc-java can't call Android methods marked @SystemApi directly, even though many of our users
  private SystemApis() {}
/*
   */
 * A collection of static methods that wrap hidden Android "System APIs."

  }
 * Unless required by applicable law or agreed to in writing, software
 *
import android.content.Context;
  private static volatile Method createContextAsUserMethod;
import java.lang.reflect.Method;
   * @throws ReflectiveOperationException if SDK_INT < R or host app lacks @SystemApi visibility
  // Not to be instantiated.
 * the ability to call @SystemApis and all methods throw {@link ReflectiveOperationException} as a
        if (createContextAsUserMethod == null) {
 * https://developer.android.com/guide/app-compatibility/restrictions-non-sdk-interfaces for more.
 * reflection but use the static wrappers found here to keep call sites readable and type safe.
 *
 *
