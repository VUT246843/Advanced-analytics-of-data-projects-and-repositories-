 */

   * current environment into consideration. 
  /**
 *
 *

   */
 *

  *                   the channel credentials
 * {@link XdsCredentialsRegistry#register}.
 * distributed under the License is distributed on an "AS IS" BASIS,

 * generally handle the exception gracefully and return {@code false} from {@link #isAvailable()}.
  * {@code null} if the given config is invalid. The provider is free to ignore
  /**
   * Returns the xDS credential name associated with this provider which makes it selectable
 * You may obtain a copy of the License at
 * file's contents should be the implementation's class name. 
 *
   * 5 should be considered the default, and then tweaked based on
 * Unless required by applicable law or agreed to in writing, software
public abstract class XdsCredentialsProvider {
  protected abstract ChannelCredentials newChannelCredentials(Map<String, ?> jsonConfig);
   * via {@link XdsCredentialsRegistry#getProvider}. This is called only when the class is loaded.
  *
 * exceptions may reasonably occur for implementation-specific reasons, implementations should
 * credential to be used for a particular xds communication will be chosen based on the bootstrap
 * Provider of credentials which can be consumed by clients for xds communications. The actual
 */
   * environment detection. A priority of 0 does not imply that the provider
   * wouldn't work; just that it should be last in line.

  /**
import io.grpc.ChannelCredentials;
 * you may not use this file except in compliance with the License.
@Internal
 * Implementations that need arguments in their constructor can be manually registered by 
import java.util.Map;
   */

/**
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.Internal;
/*
   * into consideration.
 *
  *
 * Copyright 2022 The gRPC Authors
 * configuration.
 * <p>Implementations <em>should not</em> throw. If they do, it may interrupt class loading. If
 * See the License for the specific language governing permissions and
  public abstract boolean isAvailable();
  * @param jsonConfig json config that can be consumed by the provider to create
   * It shouldn't change, and there is no point doing so.
  * the config if it's not needed for producing the channel credentials.
package io.grpc.xds;
  /**
 * limitations under the License.
   * If {@code false}, {@link #newChannelCredentials} is not safe to be called.
  * Creates a {@link ChannelCredentials} from the given jsonConfig, or
  */
 * automatic discovery, the implementation must have a zero-argument constructor and include
   * A priority, from 0 to 10 that this provider should be used, taking the
}
  protected abstract String getName();
  public abstract int priority();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * a resource named {@code META-INF/services/io.grpc.xds.XdsCredentialsProvider} in their JAR. The
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Whether this provider is available for use, taking the current environment
   */
 * <p>Implementations can be automatically discovered by gRPC via Java's SPI mechanism. For
