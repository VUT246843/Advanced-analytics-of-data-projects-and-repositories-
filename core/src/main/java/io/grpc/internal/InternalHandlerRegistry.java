 * See the License for the specific language governing permissions and
  @Override
 *     http://www.apache.org/licenses/LICENSE-2.0


      return new InternalHandlerRegistry(
    InternalHandlerRegistry build() {
 * you may not use this file except in compliance with the License.
    Builder addService(ServerServiceDefinition service) {
import java.util.Map;
   * Returns the service definitions in this registry.
          new HashMap<>();
    }

 * distributed under the License is distributed on an "AS IS" BASIS,
 * Unless required by applicable law or agreed to in writing, software

    // TODO (carl-mastrangelo): honor authority header.
import java.util.HashMap;
  public List<ServerServiceDefinition> getServices() {
  }
  static final class Builder {
  private InternalHandlerRegistry(
import io.grpc.ServerServiceDefinition;

  private final List<ServerServiceDefinition> services;
  @Nullable
   */
  public ServerMethodDefinition<?, ?> lookupMethod(String methodName, @Nullable String authority) {
 * limitations under the License.
          Collections.unmodifiableMap(map));

final class InternalHandlerRegistry extends HandlerRegistry {
      Map<String, ServerMethodDefinition<?, ?>> map =
 * You may obtain a copy of the License at
    return methods.get(methodName);
    // Store per-service first, to make sure services are added/replaced atomically.
          Collections.unmodifiableList(new ArrayList<>(services.values())),
 *
  }
}
    }

 *
import java.util.LinkedHashMap;

  }
 */
      return this;

    this.methods = methods;
          map.put(method.getMethodDescriptor().getFullMethodName(), method);

/*
import io.grpc.HandlerRegistry;
    return services;
        new LinkedHashMap<>();
package io.grpc.internal;
    this.services = services;
      services.put(service.getServiceDescriptor().getName(), service);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
  private final Map<String, ServerMethodDefinition<?, ?>> methods;
  /**
      }
import javax.annotation.Nullable;
    private final HashMap<String, ServerServiceDefinition> services =
 * Licensed under the Apache License, Version 2.0 (the "License");
        for (ServerMethodDefinition<?, ?> method : service.getMethods()) {
import java.util.Collections;
import java.util.List;
        }
  }
      for (ServerServiceDefinition service : services.values()) {
  @Override
      List<ServerServiceDefinition> services, Map<String, ServerMethodDefinition<?, ?>> methods) {
 * Copyright 2016 The gRPC Authors
import java.util.ArrayList;
import io.grpc.ServerMethodDefinition;

