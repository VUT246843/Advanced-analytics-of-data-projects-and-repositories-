  }
          serviceName.equals(method.getServiceName()),
        throw new IllegalStateException(
          checkNotNull(handler, "handler must not be null")));
  public ServiceDescriptor getServiceDescriptor() {
                  + "Expected service name: '%s'. Actual fully qualifed method name: '%s'.",
        serviceDescriptor = new ServiceDescriptor(serviceName, methodDescriptors);

 *
     */

      checkState(!methods.containsKey(name), "Method by same name already registered: %s", name);

    public <ReqT, RespT> Builder addMethod(
public final class ServerServiceDefinition {
  }
      }
     * @param handler handler for incoming calls
        ServerMethodDefinition<?, ?> removed = tmpMethods.remove(


      methods.put(name, def);
  public static Builder builder(ServiceDescriptor serviceDescriptor) {
import java.util.HashMap;
  /**
import static com.google.common.base.Preconditions.checkArgument;
   * The descriptor for the service.
    }

    /**
        MethodDescriptor<ReqT, RespT> method, ServerCallHandler<ReqT, RespT> handler) {
    return methods.get(methodName);
    return methods.values();
    private Builder(String serviceName) {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Unless required by applicable law or agreed to in writing, software

  /** Convenience that constructs a {@link ServiceDescriptor} simultaneously. */
  }
  }
 */
  @Internal
  public Collection<ServerMethodDefinition<?, ?>> getMethods() {
      if (serviceDescriptor == null) {
            = new ArrayList<>(methods.size());
     */
    /** Add a method to be supported by the service. */
      this.serviceName = serviceDescriptor.getName();
   */

 * You may obtain a copy of the License at
    return serviceDescriptor;
      return addMethod(ServerMethodDefinition.create(
 *     http://www.apache.org/licenses/LICENSE-2.0
    this.methods = Collections.unmodifiableMap(new HashMap<>(methods));
  /**
      Map<String, ServerMethodDefinition<?, ?>> tmpMethods = new HashMap<>(methods);
    }

import java.util.Collection;

      checkArgument(
  public static Builder builder(String serviceName) {
   */
          serviceName, method.getFullMethodName());
import java.util.Map;
              "Bound method for " + descriptorMethod.getFullMethodName()
      }
      }
    private final ServiceDescriptor serviceDescriptor;
        for (ServerMethodDefinition<?, ?> serverMethod : methods.values()) {
    /**
          throw new IllegalStateException(
    }
     * Add a method to be supported by the service.
          throw new IllegalStateException(
      for (MethodDescriptor<?, ?> descriptorMethod : serviceDescriptor.getMethods()) {
      return new ServerServiceDefinition(serviceDescriptor, methods);
package io.grpc;
                  + " not same instance as method in service descriptor");
            descriptorMethod.getFullMethodName());
    public <ReqT, RespT> Builder addMethod(ServerMethodDefinition<ReqT, RespT> def) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      return this;
  public static final class Builder {


   * Builder for constructing Service instances.
      ServiceDescriptor serviceDescriptor = this.serviceDescriptor;
  }
   *
        }
    private final String serviceName;
     * @param method the {@link MethodDescriptor} of this method.
/** Definition of a service to be exposed via a Server. */
}
import java.util.Collections;
      String name = method.getFullMethodName();
      this.serviceDescriptor = checkNotNull(serviceDescriptor, "serviceDescriptor");
 * limitations under the License.

    }
      if (tmpMethods.size() > 0) {
   */
    this.serviceDescriptor = checkNotNull(serviceDescriptor, "serviceDescriptor");
      this.serviceDescriptor = null;
      this.serviceName = checkNotNull(serviceName, "serviceName");

  }
    return new Builder(serviceDescriptor);

      MethodDescriptor<ReqT, RespT> method = def.getMethodDescriptor();
  private final Map<String, ServerMethodDefinition<?, ?>> methods;
import static com.google.common.base.Preconditions.checkNotNull;
 * Copyright 2014 The gRPC Authors
        }
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
                + tmpMethods.values().iterator().next().getMethodDescriptor().getFullMethodName());
 *
import java.util.List;
          methodDescriptors.add(serverMethod.getMethodDescriptor());
    }
        List<MethodDescriptor<?, ?>> methodDescriptors
        if (removed == null) {
  public ServerMethodDefinition<?, ?> getMethod(String methodName) {
  /**
import static com.google.common.base.Preconditions.checkState;
    public ServerServiceDefinition build() {
     *
  private final ServiceDescriptor serviceDescriptor;
              "No method bound for descriptor entry " + descriptorMethod.getFullMethodName());
 * See the License for the specific language governing permissions and
        if (removed.getMethodDescriptor() != descriptorMethod) {
          "Method name should be prefixed with service name and separated with '/'. "
 * you may not use this file except in compliance with the License.
      ServiceDescriptor serviceDescriptor, Map<String, ServerMethodDefinition<?, ?>> methods) {
 *
  /**
          checkNotNull(method, "method must not be null"),
   */
            "No entry in descriptor matching bound method "
   * Look up a method by its fully qualified name.
    private final Map<String, ServerMethodDefinition<?, ?>> methods = new HashMap<>();
   * Gets all the methods of service.
        }
   * @param methodName the fully qualified name without leading slash. E.g., "com.foo.Foo/Bar"
     * Construct new ServerServiceDefinition.

import java.util.ArrayList;
  private ServerServiceDefinition(
    private Builder(ServiceDescriptor serviceDescriptor) {
    return new Builder(serviceName);
/*
