 *
   * @return the resolved method or {@code null} if no method for that name exists.
      String methodName, @Nullable String authority);

 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
   */
package io.grpc;
  /**
    return Collections.emptyList();
   *        the first matching method will be returned.
  }
/**
import java.util.Collections;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

public abstract class HandlerRegistry {
 */

  @Nullable
 *
   * @param methodName to lookup {@link ServerMethodDefinition} for.
 *
   * Lookup a {@link ServerMethodDefinition} by its fully-qualified name.
   * @return the resolved method or {@code null} if no method for that name exists.
   * @param authority the authority for the desired method (to do virtual hosting). If {@code null}
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
  public List<ServerServiceDefinition> getServices() {
   * supported by the implementation.
import java.util.List;
import javax.annotation.concurrent.ThreadSafe;
 * you may not use this file except in compliance with the License.
import javax.annotation.Nullable;
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");

  /**
   */
/*
@ThreadSafe
 * Registry of services and their methods used by servers to dispatching incoming calls.
}
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2222")

 * limitations under the License.
   * Returns the {@link ServerServiceDefinition}s provided by the registry, or an empty list if not
   * @param methodName to lookup {@link ServerMethodDefinition} for.
 */
   * Lookup a {@link ServerMethodDefinition} by its fully-qualified name.
  @Nullable
  public final ServerMethodDefinition<?, ?> lookupMethod(String methodName) {
 * Copyright 2014 The gRPC Authors
   *

  public abstract ServerMethodDefinition<?, ?> lookupMethod(
  /**

    return lookupMethod(methodName, null);
   *
   */
 * You may obtain a copy of the License at
