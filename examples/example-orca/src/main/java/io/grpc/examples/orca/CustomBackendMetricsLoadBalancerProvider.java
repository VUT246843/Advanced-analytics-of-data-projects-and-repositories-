/*
                System.out.println("Example load balancer received OOB metrics report:\n"

      public LoadBalancer.Subchannel createSubchannel(LoadBalancer.CreateSubchannelArgs args) {
    }
import io.grpc.xds.orca.OrcaOobUtil;
 */
import io.grpc.LoadBalancer;
      @Override
      public LoadBalancer.PickResult pickSubchannel(LoadBalancer.PickSubchannelArgs args) {
 */
    }
 * You may obtain a copy of the License at

import java.util.concurrent.TimeUnit;
                    + orcaLoadReport);
        LoadBalancer.Subchannel subchannel = super.createSubchannel(args);
import io.grpc.xds.orca.OrcaPerRequestUtil;
              public void onLoadReport(MetricReport orcaLoadReport) {
                OrcaPerRequestUtil.getInstance().newOrcaClientStreamTracerFactory(
          @Override


        if (result.getSubchannel() == null) {
 *
      }
              @Override
        this.delegate = delegate;
        delegate().updateBalancingState(newState, new MayReportLoadPicker(newPicker));
        } else {
      @Override
      private LoadBalancer.SubchannelPicker delegate;
          return result;
            },
        final OrcaPerRequestUtil.OrcaPerRequestReportListener orcaListener =
import io.grpc.util.ForwardingLoadBalancerHelper;
        // otherwise it is treated as server minimum report interval.
/**
 * Unless required by applicable law or agreed to in writing, software
    return new CustomBackendMetricsLoadBalancer(helper);
        );
                .build()
      private final LoadBalancer.Helper orcaHelper;
  private final class CustomBackendMetricsLoadBalancer extends ForwardingLoadBalancer {
import io.grpc.LoadBalancerRegistry;
          }
                + orcaLoadReport);
 * {@link OrcaPerRequestUtil.OrcaPerRequestReportListener} to be notified with backend metrics.
  @Override
            return LoadBalancer.PickResult.withSubchannel(
import io.grpc.util.ForwardingLoadBalancer;
import io.grpc.ConnectivityState;
 * Licensed under the Apache License, Version 2.0 (the "License");
            new OrcaPerRequestUtil.OrcaPerRequestReportListener() {
  }
        // Installs ORCA per-query metrics reporting listener.
 *
package io.grpc.examples.orca;
            System.out.println("Example load balancer received per-rpc metrics report:\n"
      }

        LoadBalancer.PickResult result = delegate.pickSubchannel(args);
  public int getPriority() {
    public CustomBackendMetricsLoadBalancer(LoadBalancer.Helper helper) {
          return LoadBalancer.PickResult.withSubchannel(
  static final String EXAMPLE_LOAD_BALANCER = "example_backend_metrics_load_balancer";
        }
    private final class CustomBackendMetricsLoadBalancerHelper
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    public LoadBalancer delegate() {
      }
import io.grpc.services.MetricReport;
        // The interval can not be smaller than server minimum report interval configuration,

  public String getPolicyName() {

        };
                result.getSubchannel(),
    private LoadBalancer delegate;
                .setReportInterval(1, TimeUnit.SECONDS)
import io.grpc.LoadBalancerProvider;

        if (result.getStreamTracerFactory() == null) {
}
        return orcaHelper;
 * See the License for the specific language governing permissions and
              }
      @Override
      return delegate;
 * in addition, it installs {@link OrcaOobUtil.OrcaOobReportListener} and
 * The load balancer mostly delegates to {@link io.grpc.internal.PickFirstLoadBalancerProvider},
 * Implements a test LB policy that receives ORCA load reports.
        return subchannel;
              OrcaPerRequestUtil.getInstance().newOrcaClientStreamTracerFactory(orcaListener));

    }
  public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {
          public void onLoadReport(MetricReport orcaLoadReport) {
      public CustomBackendMetricsLoadBalancerHelper(LoadBalancer.Helper helper) {
 * Copyright 2022 The gRPC Authors

        // Installs ORCA OOB metrics reporting listener and configures to receive report every 1s.

  }
            OrcaOobUtil.OrcaReportingConfig.newBuilder()
      }
        extends ForwardingLoadBalancerHelper {

      public LoadBalancer.Helper delegate() {
    @Override

    private final class MayReportLoadPicker extends LoadBalancer.SubchannelPicker {
              result.getSubchannel(),
      public MayReportLoadPicker(LoadBalancer.SubchannelPicker delegate) {
  @Override
      }
  @Override
        this.orcaHelper = OrcaOobUtil.newOrcaReportingHelper(helper);
  @Override

          .getProvider("pick_first")
 *
 * limitations under the License.
  }
final class CustomBackendMetricsLoadBalancerProvider extends LoadBalancerProvider {

    return 5;

      @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
 *     http://www.apache.org/licenses/LICENSE-2.0
          .newLoadBalancer(new CustomBackendMetricsLoadBalancerHelper(helper));
  public boolean isAvailable() {
    return EXAMPLE_LOAD_BALANCER;

 * you may not use this file except in compliance with the License.
    }
      public void updateBalancingState(ConnectivityState newState, LoadBalancer.SubchannelPicker newPicker) {
      }
                    result.getStreamTracerFactory(), orcaListener));
      this.delegate = LoadBalancerRegistry.getDefaultRegistry()
        }

  }

    return true;
  }
        OrcaOobUtil.setListener(subchannel, new OrcaOobUtil.OrcaOobReportListener() {
