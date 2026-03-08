  }

  /**
import io.grpc.Internal;
      this.excludePattern = excludePattern;
 *

  class LogFilter {
  Map<String, String> getCustomTags();
  Sampler getSampler();
  /** Is Cloud Monitoring enabled. */
import javax.annotation.concurrent.ThreadSafe;
import java.util.Map;

    /** Number of bytes of header to log. */
    public final Set<String> services;
  /** Map of all custom tags used for logging, metrics and traces. */
  /** Get project ID - where logs will go. */


 * Unless required by applicable law or agreed to in writing, software
  /** Get filters for server logging. */
    public LogFilter(Set<String> services, Set<String> serviceMethods, boolean matchAll,

 */
   * POJO for representing a filter used in configuration.
     * Object used to represent filter used in configuration.
  boolean isEnableCloudLogging();
    /* Set of fullMethodNames. */
        boolean excludePattern) {
    /** Boolean to indicate if services and methods matching pattern needs to be excluded. */
     * @param matchAll If true, match all services and methods

     * @param serviceMethods Set of fullMethodNames derived from pattern
 *
 * limitations under the License.
  /** Is Cloud Logging enabled. */
    public final int headerBytes;
 *
 * You may obtain a copy of the License at
package io.grpc.gcp.observability;
    /** Set of services. */
      this.messageBytes = messageBytes;

      this.methods = serviceMethods;

/*

    /** Number of bytes of message to log. */
import java.util.Set;
     * @param headerBytes Total number of bytes of header to log
    public final boolean matchAll;
  List<LogFilter> getServerLogFilters();
@Internal
     * @param excludePattern If true, services and methods matching pattern be excluded
    public final Set<String> methods;
      this.matchAll = matchAll;
}
    }

public interface ObservabilityConfig {
    /**
import java.util.List;
    public final int messageBytes;
  List<LogFilter> getClientLogFilters();

  /** Get filters for client logging. */
  boolean isEnableCloudTracing();

  /** Is Cloud Tracing enabled. */
      this.headerBytes = headerBytes;

      this.services = services;
     * @param messageBytes Total number of bytes of  message to log
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

  /** Get sampler for TraceConfig - when Cloud Tracing is enabled. */
    public final boolean excludePattern;
 * See the License for the specific language governing permissions and
     */
    /** Boolean to indicate all services and methods. */
import io.opencensus.trace.Sampler;
 * Licensed under the Apache License, Version 2.0 (the "License");
  boolean isEnableCloudMonitoring();
        int headerBytes, int messageBytes,
   */

 * distributed under the License is distributed on an "AS IS" BASIS,
     * @param services Set of services derived from pattern

  @ThreadSafe
  String getProjectId();
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Copyright 2022 The gRPC Authors
 * you may not use this file except in compliance with the License.
