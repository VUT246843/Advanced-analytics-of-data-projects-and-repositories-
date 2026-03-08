import io.grpc.InternalConfiguratorRegistry;
      delegate.disableMetrics(disableMetrics);
      return this;
          @Override
     */
    }
   * gRPC channels and servers.
      delegate.sdk(sdk);
          }
 * You may obtain a copy of the License at
   * globally. Any subsequent call to {@code registerGlobal()} will throw an {@code
      return this;
      delegate.addOptionalLabel(optionalLabelKey);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    private Builder() {
  /**
/**
 * Copyright 2024 The gRPC Authors
    /**
   */
    this.exchanger = builder.exchanger;
import io.grpc.opentelemetry.GrpcOpenTelemetry;
    public Builder enableMetrics(Collection<String> enableMetrics) {
 *
      delegate.enableMetrics(enableMetrics);
   * Builder for configuring {@link CsmObservability}.
    }
import java.io.Closeable;
    /**

     * Disable all metrics. If set to true all metrics must be explicitly enabled.
    }
          }
      this(new MetadataExchanger());
  }
  public static Builder newBuilder() {

    public Builder disableAllMetrics() {
     * Sets the {@link io.opentelemetry.api.OpenTelemetry} entrypoint to use. This can be used to
  }
    }
        }));
   *
    exchanger.configureServerBuilder(serverBuilder);
}
    }
  @VisibleForTesting
import java.util.Collection;
  void configureChannelBuilder(ManagedChannelBuilder<?> builder) {
 * Licensed under the Apache License, Version 2.0 (the "License");

 * you may not use this file except in compliance with the License.
 * <p>CsmObservability uses {@link io.opentelemetry.api.OpenTelemetry} APIs for instrumentation.
    private final GrpcOpenTelemetry.Builder delegate = GrpcOpenTelemetry.newBuilder();
     */
    /**
 *
     */
import io.grpc.ManagedChannelBuilder;
 * When no SDK is explicitly added no telemetry data will be collected. See
import io.grpc.ServerBuilder;
     */
  @VisibleForTesting
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11249")
  private final MetadataExchanger exchanger;
  }
     * optionalLabelKey.
  private CsmObservability(Builder builder) {
        new InternalConfigurator() {
public final class CsmObservability implements Closeable {
     * metrics are enabled.

    public Builder addOptionalLabel(String optionalLabelKey) {
    Builder(MetadataExchanger exchanger) {
package io.grpc.gcp.csm.observability;
import com.google.common.annotations.VisibleForTesting;
    @VisibleForTesting
    public Builder disableMetrics(Collection<String> disableMetrics) {
 * Unless required by applicable law or agreed to in writing, software
      return this;
import java.util.Collections;

      InternalGrpcOpenTelemetry.builderPlugin(delegate, exchanger);
    return new Builder();

          public void configureServerBuilder(ServerBuilder<?> serverBuilder) {
 * The entrypoint for GCP's CSM OpenTelemetry metrics functionality in gRPC.
    delegate.configureChannelBuilder(builder);
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/11249")
import io.grpc.ExperimentalApi;
    }
  }
 *
  /**
 */

import io.grpc.opentelemetry.InternalGrpcOpenTelemetry;
    /**
      delegate.disableAllMetrics();
     * Adds optionalLabelKey to all the metrics that can provide value for the
 *     http://www.apache.org/licenses/LICENSE-2.0
  void configureServerBuilder(ServerBuilder<?> serverBuilder) {

import io.grpc.InternalConfigurator;
   * <p>Note: Only one of CsmObservability and GrpcOpenTelemetry instance can be registered
  @Override
            CsmObservability.this.configureChannelBuilder(channelBuilder);

     * configure OpenTelemetry by returning the instance created by a
   */
    }
     * Disables the specified metrics from being collected and exported.
  public static final class Builder {
import io.opentelemetry.api.OpenTelemetry;
     */
    public Builder sdk(OpenTelemetry sdk) {
 * See the License for the specific language governing permissions and
    private final MetadataExchanger exchanger;
    /**
   * Registers CsmObservability globally, applying its configuration to all subsequently created
      return new CsmObservability(this);

  }
      return this;
    InternalConfiguratorRegistry.setConfigurators(Collections.singletonList(

  private final GrpcOpenTelemetry delegate;
   * IllegalStateException}.
     * {@code io.opentelemetry.sdk.OpenTelemetrySdkBuilder}.
    delegate.configureServerBuilder(serverBuilder);
  public void close() {}
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
     */
     * Builder}.

/*
    }

     * Returns a new {@link CsmObservability} built with the configuration of this {@link
  }
      return this;
  public void registerGlobal() {
     * Enables the specified metrics for collection and export. By default, only a subset of
 */


 * limitations under the License.

          public void configureChannelBuilder(ManagedChannelBuilder<?> channelBuilder) {
            CsmObservability.this.configureServerBuilder(serverBuilder);
    public CsmObservability build() {


 * {@code io.opentelemetry.sdk.OpenTelemetrySdk} for information on how to construct the SDK.

          @Override
      this.exchanger = exchanger;
    this.delegate = builder.delegate.build();
    /**
