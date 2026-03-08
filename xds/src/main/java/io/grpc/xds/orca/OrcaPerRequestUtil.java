        @Override
import io.grpc.ExperimentalApi;
   *                     public void inboundMessage(int seqNo) {
     * implementations should not block.
    @Override

 *
      }
              @Override
   *       class WrappingPicker extends SubchannelPicker {
  /**
   */
   *       }
 */
   *       {@code
    }
      if (broker == null) {
   * OrcaPerRequestReportListener} installed to receive callback when a per-request ORCA report is
   *                   ClientStreamTracer.Factory orcaTracerFactory =
     *
            };
 * Utility class that provides method for {@link LoadBalancer} to install listeners to receive
   *                   // stream for your own.
   *
    private final ClientStreamTracer.Factory delegate;
   * received.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.


  private static final OrcaPerRequestUtil DEFAULT_INSTANCE =
   *       {@code
   *         }
      OrcaReportBroker broker = info.getCallOptions().getOption(ORCA_REPORT_BROKER_KEY);
          return newOrcaClientStreamTracerFactory(NOOP_CLIENT_STREAM_TRACER_FACTORY, listener);
   * received.
        info =
   * {@link #newOrcaClientStreamTracerFactory}.
        final ClientStreamTracer currTracer = tracer;
  /**
   *
   *                       orcaTracerFactory.newClientStreamTracer(info, metadata);
  }
        }
   * <pre>
    void onReport(OrcaLoadReport report) {
   *
    private final OrcaPerRequestReportListener listener;
   *       }
   *
            OrcaPerRequestReportListener listener) {
   *     <pre>
   *     }
   *                       OrcaPerRequestReportUtil.getInstance().newOrcaClientStreamTracerFactory(
  }
 * per-request backend cost metrics in the format of Open Request Cost Aggregation (ORCA).
      ClientStreamTracer.Factory {
   * additional functionality to produce {@link ClientStreamTracer} instances that extract
    /**
   * @param delegate the delegate factory to produce other client stream tracing.
    void addListener(OrcaPerRequestReportListener listener) {
   *         public PickResult pickSubchannel(PickSubchannelArgs args) {
      broker.addListener(listener);
   *           SubchannelPicker perLocalityPicker = ...  // locality picking logic
      return tracer;
 * you may not use this file except in compliance with the License.
   *                   final ClientStreamTracer orcaTracer =

        final OrcaReportBroker currBroker = broker;
   *       return PickResult.withSubchannel(
  }
    @VisibleForTesting
      listeners.add(listener);
package io.grpc.xds.orca;
   *           return PickResult.withSubchannel(
 * You may obtain a copy of the License at
                return currTracer;
   *         public PickResult pickSubchannel(PickSubchannelArgs args) {
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/9128")
   *
    public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {
 *
import io.grpc.CallOptions;
import io.grpc.Metadata;
        loadReport.getApplicationUtilization(), loadReport.getMemUtilization(),
   *                 public ClientStreamTracer newClientStreamTracer(
   *           Result result = delegate.pickSubchannel(args);
              public void inboundTrailers(Metadata trailers) {
   */

     *

  }
   *                     protected ClientStreamTracer delegate() {
   *
          return new OrcaReportingTracerFactory(delegate, listener);
      this.delegate = checkNotNull(delegate, "delegate");
   * An {@link OrcaReportingTracerFactory} wraps a delegated {@link ClientStreamTracer.Factory} with
    static final Metadata.Key<OrcaLoadReport> ORCA_ENDPOINT_LOAD_METRICS_KEY =
        ClientStreamTracer.Factory delegate, OrcaPerRequestReportListener listener) {
   *                     StreamInfo info, Metadata metadata) {
        loadReport.getRpsFractional(), loadReport.getEps(), loadReport.getRequestCostMap(),
   *   }
  public static OrcaPerRequestUtil getInstance() {
        CallOptions.Key.create("internal-orca-report-broker");
      new OrcaPerRequestUtil() {

                delegate().inboundTrailers(trailers);
        tracer =
  }
   *
      ClientStreamTracer.Factory delegate, OrcaPerRequestReportListener listener);
import com.google.common.annotations.VisibleForTesting;
   *   <li> Delegating policy (e.g., xDS)
      ClientStreamTracer tracer = delegate.newClientStreamTracer(info, headers);

              }
   * </pre>
              protected ClientStreamTracer delegate() {
          return NOOP_CLIENT_STREAM_TRACER;
   */
   * A container class to hold registered {@link OrcaPerRequestReportListener}s and invoke all of
   *     <pre>
import io.grpc.services.InternalCallMetricRecorder;
                .setCallOptions(info.getCallOptions().withOption(ORCA_REPORT_BROKER_KEY, broker))
 */

              @Override
 * See the License for the specific language governing permissions and
   *                           result.getStreamTracerFactory(), listener);
    return DEFAULT_INSTANCE;
   *                       // Handle this event.
      }
   * The listener interface for receiving per-request ORCA reports from backends. The class that is
        public ClientStreamTracer.Factory newOrcaClientStreamTracerFactory(
                .build();

   *           OrcaPerRequestReportUtil.getInstance().newOrcaClientStreamTracerFactory(listener));
 *
            info.toBuilder()
import io.grpc.protobuf.ProtoUtils;
   *                 }

public abstract class OrcaPerRequestUtil {
   *                   result.getStreamTracerFactory(), listener));
   * them when an {@link OrcaLoadReport} is received.
   *
   * </ul>
   *                       return orcaTracer;
   *
  /**
import java.util.ArrayList;

            ClientStreamTracer.Factory delegate, OrcaPerRequestReportListener listener) {
   *               result.getSubchannel(),
  private static final ClientStreamTracer.Factory NOOP_CLIENT_STREAM_TRACER_FACTORY =
   *                   return ForwardingClientStreamTracer() {
import io.grpc.LoadBalancer;
              }
    void onLoadReport(MetricReport report);

    private final List<OrcaPerRequestReportListener> listeners = new ArrayList<>();
            "endpoint-load-metrics-bin",
   *           return PickResult.withSubchannel(
   *     public PickResult pickSubchannel(PickSubchannelArgs args) {
  @VisibleForTesting
   * When an ORCA report is received, that object's {@code onLoadReport} method is invoked.
   *         }
   *       class XdsPicker extends SubchannelPicker {
                if (report != null) {
   *   <li> Delegating policy with additional tracing logic
      };
      OrcaPerRequestReportListener listener);
    }
     * @param report load report in the format of grpc {@link MetricReport}.
   *               });
   *       }
   * Creates a new {@link io.grpc.ClientStreamTracer.Factory} with provided {@link
   *   </li>
      MetricReport metricReport = fromOrcaLoadReport(report);
        listener.onLoadReport(metricReport);

   * <p>Example usages for leaf level policy (e.g., WRR policy)
     */
        }
   * Creates a new {@link io.grpc.ClientStreamTracer.Factory} with provided {@link
    private static final CallOptions.Key<OrcaReportBroker> ORCA_REPORT_BROKER_KEY =
   * <p>Example usages:
   *                     }

   *               result.getSubchannel(),
  static MetricReport fromOrcaLoadReport(OrcaLoadReport loadReport) {
        loadReport.getUtilizationMap(), loadReport.getNamedMetricsMap());
  /**

    }
  public abstract ClientStreamTracer.Factory newOrcaClientStreamTracerFactory(
   *       }
 *     http://www.apache.org/licenses/LICENSE-2.0
   *           Result result = perLocalityPicker.pickSubchannel(args);
   *
import io.grpc.ClientStreamTracer.StreamInfo;
/*
  private static final ClientStreamTracer NOOP_CLIENT_STREAM_TRACER = new ClientStreamTracer() {};
  static final class OrcaReportingTracerFactory extends
  /**
   * OrcaPerRequestReportListener} installed to receive callback when a per-request ORCA report is
                  currBroker.onReport(report);
      new ClientStreamTracer.Factory() {
   *
   *               OrcaPerRequestReportUtil.getInstance().newOrcaClientTracerFactory(
            ProtoUtils.metadataMarshaller(OrcaLoadReport.getDefaultInstance()));
   * Gets an {@code OrcaPerRequestUtil} instance that provides actual implementation of
   *       Subchannel subchannel = ...  // WRR picking logic
 * Copyright 2019 The gRPC Authors
        Metadata.Key.of(
    return InternalCallMetricRecorder.createMetricReport(loadReport.getCpuUtilization(),
import io.grpc.internal.ForwardingClientStreamTracer;
import com.github.xds.data.orca.v3.OrcaLoadReport;
        // The actual tracer that performs ORCA report deserialization.
   *               new ClientStreamTracer.Factory() {
   * per-request ORCA reports and push to registered listeners for calls they trace.
   * @param listener contains the callback to be invoked when a per-request ORCA report is received.
import io.grpc.ClientStreamTracer;
import static com.google.common.base.Preconditions.checkNotNull;
        @Override
     * <p>Note this callback will be invoked from the network thread as the RPC finishes,
   */
   *   </li>
      boolean augmented = false;
   *
   *
   */
    OrcaReportingTracerFactory(
        }
        public ClientStreamTracer.Factory newOrcaClientStreamTracerFactory(
                OrcaLoadReport report = trailers.get(ORCA_ENDPOINT_LOAD_METRICS_KEY);
   *   {@code
        @Override
  public interface OrcaPerRequestReportListener {
import java.util.List;
      }
   *                     }
}

 * limitations under the License.
      };
     * Invoked when a per-request ORCA report is received.
  private static final class OrcaReportBroker {
   * interested in processing backend cost metrics implements this interface, and the object created
   */
   *     </pre>

    }
 * distributed under the License is distributed on an "AS IS" BASIS,
   * with that class is registered with a component, using methods in {@link OrcaPerRequestUtil}.
 * Unless required by applicable law or agreed to in writing, software
   * @param listener contains the callback to be invoked when a per-request ORCA report is received.
   *   class WrrPicker extends SubchannelPicker {
            new ForwardingClientStreamTracer() {
   *                   // Wrap the tracer from the delegate factory if you need to trace the

   *                   };

  /**
  public abstract ClientStreamTracer.Factory newOrcaClientStreamTracerFactory(
   *           subchannel,
   *                       ...
   *     </pre>
   * <ul>
        augmented = true;
import io.grpc.services.MetricReport;
                }
        public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {
/**
        broker = new OrcaReportBroker();
      for (OrcaPerRequestReportListener listener : listeners) {
 * Licensed under the Apache License, Version 2.0 (the "License");
      this.listener = checkNotNull(listener, "listener");
      if (augmented) {

   *   }
