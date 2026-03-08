   * Whether this provider is available for use, taking the current environment into consideration.
 * <p>Implementations can be automatically discovered by gRPC via Java's SPI mechanism. For

   * consideration. 5 should be considered the default, and then tweaked based on environment
  protected abstract boolean isAvailable();
 *
   * <p>The scheme should be lower-case.
 */
   * be last in line.
   *
  protected String getScheme() {
   *
   */
 *
   */
    return Collections.singleton(InetSocketAddress.class);
   *

  /**
import io.grpc.NameResolver.Factory;
 * Copyright 2016 The gRPC Authors
   * deprecated in https://github.com/grpc/grpc-java/issues/7133.

  }

 * Unless required by applicable law or agreed to in writing, software

  }
   * If {@code false}, no other methods are safe to be called.
public abstract class NameResolverProvider extends NameResolver.Factory {
   * delegates to {@link Factory#getDefaultScheme()} before {@link NameResolver.Factory} is
   * This enables selection of the appropriate {@link ManagedChannelProvider} for a channel.
 * a resource named {@code META-INF/services/io.grpc.NameResolverProvider} in their JAR. The
 *
 */
import java.net.SocketAddress;
 * generally handle the exception gracefully and return {@code false} from {@link #isAvailable()}.
 * file's contents should be the implementation's class name. Implementations that need arguments in
   * {@link NameResolver} when target URI scheme matches the provider scheme. It temporarily
/*
import java.util.Collection;
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
   * Returns the {@link SocketAddress} types this provider's name-resolver is capable of producing.
/**
    return getDefaultScheme();
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.net.InetSocketAddress;
 * automatic discovery, the implementation must have a zero-argument constructor and include
  protected abstract int priority();
  public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
 * their constructor can be manually registered by {@link NameResolverRegistry#register}.
 *
   */
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/4159")
   * */
  /**
   * @return the {@link SocketAddress} types this provider's name-resolver is capable of producing.
}
 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * detection. A priority of 0 does not imply that the provider wouldn't work; just that it should
   * @since 1.0.0

   * Returns the scheme associated with the provider. The provider normally should only create a
 * limitations under the License.
  /**
package io.grpc;
 * <p>Implementations <em>should not</em> throw. If they do, it may interrupt class loading. If
   *
 * exceptions may reasonably occur for implementation-specific reasons, implementations should
   * @since 1.0.0
  /**
 * Provider of name resolvers for name agnostic consumption.
 * You may obtain a copy of the License at
   * A priority, from 0 to 10 that this provider should be used, taking the current environment into
   *
   * @since 1.40.0
 * distributed under the License is distributed on an "AS IS" BASIS,
import java.util.Collections;
 * See the License for the specific language governing permissions and
