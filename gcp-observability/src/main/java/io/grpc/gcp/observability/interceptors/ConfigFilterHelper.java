    }
    }
        int currentMessageBytes = logFilter.messageBytes;


          log, headerBytes, messageBytes);

   *
  public abstract static class FilterParams {
    abstract int messageBytes();
  private final ObservabilityConfig config;
   *
   * Class containing results for method/service filter information, such as flag for logging
    @VisibleForTesting
  public static ConfigFilterHelper getInstance(ObservabilityConfig config) {
 */
        int currentHeaderBytes = logFilter.headerBytes;
import io.grpc.Internal;
 * See the License for the specific language governing permissions and

   */

/*
 * you may not use this file except in compliance with the License.
 * Copyright 2022 The gRPC Authors

 *

 *

          return params;
    for (LogFilter logFilter : logFilters) {
   * @return FilterParams object 1. specifies if the corresponding method needs to be logged

          || logFilter.services.contains(serviceName)
  /**
/**
import io.grpc.gcp.observability.ObservabilityConfig.LogFilter;

 * You may obtain a copy of the License at
   * @return helper instance for filtering
  private ConfigFilterHelper(ObservabilityConfig config) {
    // TODO (dnvindhya): Optimize by caching results for fullMethodName.
public class ConfigFilterHelper {
import com.google.common.annotations.VisibleForTesting;
  public static final FilterParams NO_FILTER_PARAMS
          || logFilter.methods.contains(fullMethodName)) {

import com.google.auto.value.AutoValue;
   */
    abstract int headerBytes();
  @AutoValue

   * @param fullMethodName the fully qualified name of the method
import java.util.List;
 */
    int index = checkNotNull(fullMethodName, "fullMethodName").lastIndexOf('/');
 * distributed under the License is distributed on an "AS IS" BASIS,
    this.config = config;
   * Filters are evaluated in text order, first match is used.
 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc.gcp.observability.interceptors;
  }
@Internal
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    return params;
}


    String serviceName = fullMethodName.substring(0, index);
  }
  }
import static com.google.common.base.Preconditions.checkNotNull;

  public FilterParams logRpcMethod(String fullMethodName, boolean client) {
      }
        client ? config.getClientLogFilters() : config.getServerLogFilters();
  }
   * @param config processed ObservabilityConfig object
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Unless required by applicable law or agreed to in writing, software
      = FilterParams.create(false, 0, 0);
      return new AutoValue_ConfigFilterHelper_FilterParams(
   * observability configuration.
    FilterParams params = NO_FILTER_PARAMS;
        return FilterParams.create(true, currentHeaderBytes, currentMessageBytes);
    return new ConfigFilterHelper(config);
 * Parses gRPC GcpObservability configuration filters for interceptors usage.
import io.grpc.gcp.observability.ObservabilityConfig;
   * Checks if the corresponding service/method passed needs to be logged according to user provided
        if (logFilter.excludePattern) {
   * @param client set to true if method being checked is a client method; false otherwise
      if (logFilter.matchAll
  /**
   * Creates and returns helper instance for log filtering.
   * method/service and payload limits to be used for filtering.
   *     (log field will be set to true) 2. values of payload limits retrieved from configuration
   */

    public static FilterParams create(boolean log, int headerBytes, int messageBytes) {
 *
  /**

        }
    abstract boolean log();
    List<LogFilter> logFilters =
