            ImmutableList.of(target),
        Lists.newArrayList("grpc.target"),
final class SubchannelMetrics {
        .addLongUpDownCounter(openConnections, 1,
    metricRecorder
  public void recordConnectionAttemptSucceeded(String target, String backendService,
        "EXPERIMENTAL. Number of open connections.",
        "grpc.subchannel.disconnections",
        "EXPERIMENTAL. Number of failed connection attempts",

        .addLongCounter(disconnections, 1,
        Lists.newArrayList("grpc.target"),
  public SubchannelMetrics(MetricRecorder metricRecorder) {

 * distributed under the License is distributed on an "AS IS" BASIS,
  private final MetricRecorder metricRecorder;
        "grpc.subchannel.connection_attempts_succeeded",
        "EXPERIMENTAL. Number of successful connection attempts",
import io.grpc.LongUpDownCounterMetricInstrument;

  public void recordDisconnection(String target, String backendService, String locality,
        = MetricInstrumentRegistry.getDefaultRegistry();
        "{disconnection}",
    metricRecorder
 *
        "{attempt}",
            ImmutableList.of(backendService, locality, disconnectError));
  }
    );
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    metricRecorder
        .addLongUpDownCounter(openConnections, -1,
 */
    );
        Lists.newArrayList("grpc.lb.backend_service", "grpc.lb.locality"),
import io.grpc.LongCounterMetricInstrument;
import io.grpc.MetricRecorder;
    );
  private static final LongCounterMetricInstrument connectionAttemptsSucceeded;

        "grpc.subchannel.open_connections",

        Lists.newArrayList("grpc.security_level", "grpc.lb.backend_service", "grpc.lb.locality"),
    connectionAttemptsSucceeded = metricInstrumentRegistry.registerLongCounter(
        Lists.newArrayList("grpc.target"),
        Lists.newArrayList("grpc.target"),
    MetricInstrumentRegistry metricInstrumentRegistry
 * You may obtain a copy of the License at
  }
 *
            ImmutableList.of(backendService, locality));
 * See the License for the specific language governing permissions and
                                               String locality, String securityLevel) {
        false
    );
  }
  }
            ImmutableList.of(target),

  static {
        .addLongCounter(connectionAttemptsSucceeded, 1,


  private static final LongCounterMetricInstrument connectionAttemptsFailed;
            ImmutableList.of(backendService, locality));
            ImmutableList.of(target),
    connectionAttemptsFailed = metricInstrumentRegistry.registerLongCounter(
    this.metricRecorder = metricRecorder;
                                  String disconnectError, String securityLevel) {
    metricRecorder
 * you may not use this file except in compliance with the License.
        "{connection}",


 * limitations under the License.
        "{attempt}",

            ImmutableList.of(securityLevel, backendService, locality));
package io.grpc.internal;
  public void recordConnectionAttemptFailed(String target, String backendService, String locality) {
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
    metricRecorder
    disconnections = metricInstrumentRegistry.registerLongCounter(
 *     http://www.apache.org/licenses/LICENSE-2.0
/*
        false

            ImmutableList.of(target),
            ImmutableList.of(securityLevel, backendService, locality));
        Lists.newArrayList("grpc.lb.backend_service", "grpc.lb.locality"),
        Lists.newArrayList("grpc.lb.backend_service", "grpc.lb.locality", "grpc.disconnect_error"),
  }
import com.google.common.collect.ImmutableList;
  private static final LongUpDownCounterMetricInstrument openConnections;
import io.grpc.MetricInstrumentRegistry;
            ImmutableList.of(target),
  private static final LongCounterMetricInstrument disconnections;
        .addLongCounter(connectionAttemptsFailed, 1,
import com.google.common.collect.Lists;
}
    openConnections = metricInstrumentRegistry.registerLongUpDownCounter(
 * Unless required by applicable law or agreed to in writing, software
        "grpc.subchannel.connection_attempts_failed",
        false
        false
 * Copyright 2025 The gRPC Authors
        "EXPERIMENTAL. Number of times the selected subchannel becomes disconnected",
