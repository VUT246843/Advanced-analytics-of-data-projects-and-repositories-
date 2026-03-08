 *     http://www.apache.org/licenses/LICENSE-2.0
    return services.remove(service.getServiceDescriptor().getName(), service);

    if (service == null) {
    return addService(bindableService.bindService());
   */
    return service.getMethod(methodName);
  /**
   *
 * blocking method lookup.
 * limitations under the License.
 * You may obtain a copy of the License at
 */
  public ServerServiceDefinition addService(ServerServiceDefinition service) {
   * @return the previously registered service with the same service descriptor name if exists,
   *         otherwise {@code null}.
 * Default implementation of {@link HandlerRegistry}.
  }
    if (serviceName == null) {
  }
import io.grpc.BindableService;
import java.util.concurrent.ConcurrentHashMap;
    }
   *  Note: This does not necessarily return a consistent view of the map.
   */
 * distributed under the License is distributed on an "AS IS" BASIS,
@ThreadSafe
 * Copyright 2014 The gRPC Authors
import java.util.concurrent.ConcurrentMap;
  /**

  public ServerMethodDefinition<?, ?> lookupMethod(String methodName, @Nullable String authority) {
 * <p>Uses {@link ConcurrentHashMap} to avoid service registration excessively
   */
 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Registers a service.
   *
import io.grpc.MethodDescriptor;

    return Collections.unmodifiableList(new ArrayList<>(services.values()));
import io.grpc.ExperimentalApi;
  /**

  public ServerServiceDefinition addService(BindableService bindableService) {
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.util.ArrayList;
import io.grpc.HandlerRegistry;
      = new ConcurrentHashMap<>();
  private final ConcurrentMap<String, ServerServiceDefinition> services
 * Unless required by applicable law or agreed to in writing, software
}
  @Nullable
   * @return the previously registered service with the same service descriptor name if exists,

  public List<ServerServiceDefinition> getServices() {
 *
import java.util.List;
    String serviceName = MethodDescriptor.extractFullServiceName(methodName);
import javax.annotation.Nullable;
   * @return true if the service was found to be removed.
   * Note: This does not actually honor the authority provided.  It will, eventually in the future.
  @Override
    return services.put(service.getServiceDescriptor().getName(), service);
   * Registers a service.
import io.grpc.ServerServiceDefinition;
 *
   */
public final class MutableHandlerRegistry extends HandlerRegistry {
import javax.annotation.concurrent.ThreadSafe;
      return null;
  @Nullable

  }
    ServerServiceDefinition service = services.get(serviceName);
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2222")
import io.grpc.ServerMethodDefinition;
package io.grpc.util;
    }

  /**
  /**
  @Override
  }
 * See the License for the specific language governing permissions and
 *
 */
  @Nullable
   *         otherwise {@code null}.
/*
/**

      return null;
   *
 *
  public boolean removeService(ServerServiceDefinition service) {
  }
   * Removes a registered service.
   */
import java.util.Collections;
