  }
     * {@link ServiceDescriptor#getSchemaDescriptor()} must coordinate.  For example, protobuf
    }
     * is specific to the consumer, so both the code calling this and the code calling
        .add("name", name)
   *
        .add("methods", methods)
  private final Object schemaDescriptor;
import java.util.Collection;
      this.name = checkNotNull(name, "name");
  }
          "service names %s != %s", methodServiceName, serviceName);
   * Constructs a new Service Descriptor.  Users are encouraged to use {@link #newBuilder}
    Set<String> allNames = new HashSet<>(methods.size());
import java.util.Set;
  public String toString() {
  /**
   * Constructs a new Service Descriptor.  Users are encouraged to use {@link #newBuilder}
   * Returns the schema descriptor for this service.  A schema descriptor is an object that is not
   * A collection of {@link MethodDescriptor} instances describing the methods exposed by the
    private Builder(String name) {
  /**
     * Sets the schema descriptor for this builder.  A schema descriptor is an object that is not
   * @since 1.1.0
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
     */
 */
   *


   * @since 1.1.0
  private ServiceDescriptor(Builder b) {
  public static final class Builder {
  public Object getSchemaDescriptor() {
  /**
      return this;

    return MoreObjects.toStringHelper(this)
  public Collection<MethodDescriptor<?, ?>> getMethods() {
  public ServiceDescriptor(String name, MethodDescriptor<?, ?>... methods) {
     * generated code sets this value, in order to be consumed by the server reflection service.
    /**
     */
     * Adds a method to this service.  This should be non-{@code null}.
 *
import static com.google.common.base.Preconditions.checkArgument;
  }
   */
   * @since 1.0.0
  }
  private final Collection<MethodDescriptor<?, ?>> methods;
     * @param schemaDescriptor an object that describes the service structure.  Should be immutable.
     *
import java.util.ArrayList;
     */

public final class ServiceDescriptor {
        .toString();
 * See the License for the specific language governing permissions and
    }
    this.schemaDescriptor = b.schemaDescriptor;
    /**
  }
    this.methods = Collections.unmodifiableList(new ArrayList<>(b.methods));

    private String name;
  /**
    this(newBuilder(name).addAllMethods(checkNotNull(methods, "methods")));
import java.util.Arrays;
   * Creates a new builder for a {@link ServiceDescriptor}.
   * @since 1.0.0
   * is specific to the consumer, so both the code setting the schema descriptor and the code
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2222")
    }
  public ServiceDescriptor(String name, Collection<MethodDescriptor<?, ?>> methods) {

 *
   * @param name The name of the service
      return this;
   * @since 1.1.0
    /**
 * Descriptor for a service.
    }
 * Unless required by applicable law or agreed to in writing, software

   */
   * instead.
     * non-{@code null} value before calling this.
    public ServiceDescriptor build() {
  /**
     * Sets the name.  This should be non-{@code null}.
import java.util.Collections;
   */
    return new Builder(name);
   * @param methods The methods that are part of the service
import java.util.HashSet;
   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
     * @param method the method to add to the descriptor.
    }
   * used by gRPC core but includes information related to the service.  The type of the object
  }
 *
 *
 * Licensed under the Apache License, Version 2.0 (the "License");

          "duplicate name %s", method.getFullMethodName());
    return methods;
  static void validateMethodNames(String serviceName, Collection<MethodDescriptor<?, ?>> methods) {
     * @since 1.1.0
}    this.name = b.name;
   */

import com.google.common.base.MoreObjects;
   *
     *
    public Builder addMethod(MethodDescriptor<?, ?> method) {
     * @return this builder.
import java.util.List;

      return new ServiceDescriptor(this);
  @Nullable
        .add("schemaDescriptor", schemaDescriptor)
     * @since 1.1.0
  /**
      checkArgument(allNames.add(method.getFullMethodName()),
    private List<MethodDescriptor<?, ?>> methods = new ArrayList<>();
     *
    }
   * @param methods The methods that are part of the service


   * sets this value, in order to be consumed by the server reflection service.  See also:
    private Builder addAllMethods(Collection<MethodDescriptor<?, ?>> methods) {
   * instead.
      String methodServiceName = method.getServiceName();
    public Builder setName(String name) {
 * you may not use this file except in compliance with the License.
    /**
    validateMethodNames(name, b.methods);
     *
   */
   *
   * @since 1.0.0
   * A builder for a {@link ServiceDescriptor}.
    }
     * @return this builder.

   * service.
    this(name, Arrays.asList(methods));
      methods.add(checkNotNull(method, "method"));
  }

   *
    @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2666")
     * @return a new ServiceDescriptor
  }
     * @since 1.1.0
/**
import javax.annotation.Nullable;
     * Currently not exposed.  Bulk adds methods to this builder.
    for (MethodDescriptor<?, ?> method : methods) {
     */
/*
    public Builder setSchemaDescriptor(@Nullable Object schemaDescriptor) {
     * @return this builder.
     * @return this builder.
  private final String name;
     * used by gRPC core but includes information related to the service.  The type of the object
     * Constructs a new {@link ServiceDescriptor}.  {@link #setName} should have been called with a
   * @param name The name of the service
   */
   *
 * @since 1.0.0

   *
     */

      setName(name);

    return schemaDescriptor;
  public String getName() {
package io.grpc;
      checkNotNull(method, "method");
 * You may obtain a copy of the License at
    /**
  /**
    private Object schemaDescriptor;

   * calling {@link #getSchemaDescriptor()} must coordinate.  For example, protobuf generated code
    return name;
     * @param methods the methods to add.
     *

   * {@code io.grpc.protobuf.ProtoFileDescriptorSupplier}.
   * Simple name of the service. It is not an absolute path.
      this.schemaDescriptor = schemaDescriptor;

  public static Builder newBuilder(String name) {
 *     http://www.apache.org/licenses/LICENSE-2.0
      this.methods.addAll(methods);

import static com.google.common.base.Preconditions.checkNotNull;
  @Override
      return this;
      return this;
  }
     * @since 1.1.0
  }
      checkArgument(serviceName.equals(methodServiceName),
     * @param name The name of the service.
 * Copyright 2016 The gRPC Authors
   * @since 1.0.0
        .omitNullValues()
