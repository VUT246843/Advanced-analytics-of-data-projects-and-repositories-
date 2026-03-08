      return Objects.equals(name, that.name)
     * <p>Returns true if the filter implements {@link Filter#buildServerInterceptor}.
     * Whether the filter can be installed into xDS-enabled servers.
  default ClientInterceptor buildClientInterceptor(
 *
    return null;

     * Whether the filter can be installed on the client side.
     *
 * {@link Filter#buildServerInterceptor} or both, and return true from corresponding
     *   <li><code>XdsNameResolver</code> instance,</li>
      FilterConfig config, @Nullable FilterConfig overrideConfig,
   *

  default void close() {}

      return Objects.hash(name, filterConfig);
import com.google.common.base.MoreObjects;
    String typeUrl();

     *
      ScheduledExecutorService scheduler) {
 * is capable of working on the client side or server side or both, respectively.
   */
 * <p>A Filter may optionally implement either {@link Filter#buildClientInterceptor} or
     */
   * <p>See {@link Provider#newInstance()} for details on filter instance creation.
 *     http://www.apache.org/licenses/LICENSE-2.0
    /**
    // filter instance name
    }
    public boolean equals(Object o) {
    return null;
 * Unless required by applicable law or agreed to in writing, software
     *   <li>Filter name+typeUrl in FilterChain's HCM.http_filters.</li>
    NamedFilterConfig(String name, FilterConfig filterConfig) {
     * <p>For xDS-enabled gRPC servers, new filter instances are created per combination of:
  }
}
import io.grpc.ClientInterceptor;
  interface FilterConfig {

    /**
     * <p>For xDS gRPC clients, new filter instances are created per combination of:
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    /**
  /** Uses the FilterConfigs produced above to produce an HTTP filter interceptor for clients. */
     */

      return MoreObjects.toStringHelper(this)
    final String name;
 * Copyright 2021 The gRPC Authors


  final class NamedFilterConfig {
    String filterStateKey() {
     *
     *
 * See the License for the specific language governing permissions and
 * Defines the parsing functionality of an HTTP filter.
      return name + "_" + filterConfig.typeUrl();
   */
     *   <li>Server instance,</li>
    }
 *
    public int hashCode() {
     */
    @Override
    /**
     */
     *

  /** Uses the FilterConfigs produced above to produce an HTTP filter interceptor for the server. */
    public String toString() {
  }



      }
 * Licensed under the Apache License, Version 2.0 (the "License");
      if (o == null || getClass() != o.getClass()) {
    /**
  @Nullable
 * you may not use this file except in compliance with the License.
import javax.annotation.Nullable;
/**
      this.filterConfig = filterConfig;
 * limitations under the License.
  /** Filter config with instance name. */
      FilterConfig config, @Nullable FilterConfig overrideConfig) {
  @Override
      if (this == o) {
      this.name = name;
     *   <li>Filter name+typeUrl in HttpConnectionManager (HCM) http_filters.</li>
    default boolean isClientFilter() {
    }
     * <ol>
    final FilterConfig filterConfig;
     * com.google.protobuf.Any} or a {@link com.google.protobuf.Struct}.
     * supported message types.
 *
import java.io.Closeable;


 *
import io.grpc.ServerInterceptor;
     * </ol>
    @Override
    @Override
    String[] typeUrls();
          .toString();
import java.util.concurrent.ScheduledExecutorService;
     * <p>Returns a filter instance registered with the same typeUrls as the provider,

  /**
          .add("name", name)
    Filter newInstance(String name);
interface Filter extends Closeable {
     * Parses the top-level filter config from raw proto message. The message may be either a {@link
  default ServerInterceptor buildServerInterceptor(
        return true;
     * Parses the per-filter override filter config from raw proto message. The message may be
        return false;
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
    }
      NamedFilterConfig that = (NamedFilterConfig) o;
   * Common interface for filter providers.
     * </ol>
 */
  /** Represents an opaque data structure holding configuration for a filter. */
     * The proto message types supported by this filter. A filter will be registered by each of its
     * <ol>
    }

     * <p>Returns true if the filter implements {@link Filter#buildClientInterceptor}.
     * Creates a new instance of the filter.
/*
  }
      return false;
import java.util.Objects;
    ConfigOrError<? extends FilterConfig> parseFilterConfig(Message rawProtoMessage);
  }
          .add("filterConfig", filterConfig)
import com.google.protobuf.Message;
  /**
  interface Provider {
package io.grpc.xds;

 * {@link Provider#isClientFilter()}, {@link Provider#isServerFilter()} to indicate that the filter
    ConfigOrError<? extends FilterConfig> parseFilterConfigOverride(Message rawProtoMessage);
    /**
 */
   * Releases filter resources like shared resources and remote connections.

     * either a {@link com.google.protobuf.Any} or a {@link com.google.protobuf.Struct}.
     */
     */
      return false;
     * capable of working with the same FilterConfig type returned by provider's parse functions.
 * You may obtain a copy of the License at
    default boolean isServerFilter() {

      }
          && Objects.equals(filterConfig, that.filterConfig);
  @Nullable
     *   <li>FilterChain name,</li>
  }
    }
