        .setCpuUtilization(callMetricReport.getCpuUtilization())
 *
 *
    private final class MayReportLoadPicker extends SubchannelPicker {
    }
                .build()
    return new CustomBackendMetricsLoadBalancer(helper);
      }
    @Override
              @Override
  }
          reportRef.set(latestOobReport);
      @Override
        if (result.getSubchannel() == null) {

                        args.getCallOptions().getOption(ORCA_RPC_REPORT_KEY);
      return delegate;
    }
      public Helper delegate() {
  @Override
      @Override
        }
    return TEST_ORCA_LB_POLICY_NAME;
import static io.grpc.testing.integration.TestServiceClient.ORCA_OOB_REPORT_KEY;
            },

 * you may not use this file except in compliance with the License.
import static io.grpc.testing.integration.TestServiceClient.ORCA_RPC_REPORT_KEY;
    }
      @Override

          .getProvider("pick_first")
      private final Helper orcaHelper;
          return result;
    return TestOrcaReport.newBuilder()
        this.orcaHelper = OrcaOobUtil.newOrcaReportingHelper(helper);
        delegate().updateBalancingState(newState, new MayReportLoadPicker(newPicker));
                    }
                  @Override
      }
  }
      public void updateBalancingState(ConnectivityState newState, SubchannelPicker newPicker) {
  public LoadBalancer newLoadBalancer(LoadBalancer.Helper helper) {

package io.grpc.testing.integration;
        }
  public boolean isAvailable() {
        .setMemoryUtilization(callMetricReport.getMemoryUtilization())
import io.grpc.LoadBalancer;

 * Implements a test LB policy that receives ORCA load reports.
  private static TestOrcaReport fromCallMetricReport(MetricReport callMetricReport) {
            args.getCallOptions().getOption(ORCA_OOB_REPORT_KEY);
          .newLoadBalancer(new CustomBackendMetricsLoadBalancerHelper(helper));
    }
        this.delegate = delegate;
    private LoadBalancer delegate;
      }

  @Override
      private SubchannelPicker delegate;
                new OrcaPerRequestUtil.OrcaPerRequestReportListener() {
  }
        PickResult result = delegate.pickSubchannel(args);
 * limitations under the License.

        OrcaOobUtil.setListener(subchannel, new OrcaOobUtil.OrcaOobReportListener() {

      }
}
    public CustomBackendMetricsLoadBalancer(Helper helper) {



  private final class CustomBackendMetricsLoadBalancer extends ForwardingLoadBalancer {
            result.getSubchannel(),
  @Override
  }
      public CustomBackendMetricsLoadBalancerHelper(Helper helper) {
 * Unless required by applicable law or agreed to in writing, software
        .putAllUtilization(callMetricReport.getUtilizationMetrics())

  @Override

    public LoadBalancer delegate() {

              }
  public int getPriority() {
    return true;
        .putAllRequestCost(callMetricReport.getRequestCostMetrics())

/**
 *
  }
import io.grpc.services.MetricReport;
      this.delegate = LoadBalancerRegistry.getDefaultRegistry()
        Subchannel subchannel = super.createSubchannel(args);
  public String getPolicyName() {
            OrcaPerRequestUtil.getInstance().newOrcaClientStreamTracerFactory(
 * Licensed under the Apache License, Version 2.0 (the "License");
 * See the License for the specific language governing permissions and
import io.grpc.LoadBalancerProvider;
import java.util.concurrent.TimeUnit;


import io.grpc.xds.orca.OrcaOobUtil;
                  public void onLoadReport(MetricReport callMetricReport) {
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
                  }
  static final String TEST_ORCA_LB_POLICY_NAME = "test_backend_metrics_load_balancer";
import io.grpc.ConnectivityState;
import io.grpc.util.ForwardingLoadBalancerHelper;
import io.grpc.testing.integration.Messages.TestOrcaReport;
                .setReportInterval(1, TimeUnit.SECONDS)
        return orcaHelper;
        return subchannel;


            OrcaOobUtil.OrcaReportingConfig.newBuilder()
      public PickResult pickSubchannel(PickSubchannelArgs args) {
 * Copyright 2022 The gRPC Authors
import io.grpc.LoadBalancerRegistry;
import java.util.concurrent.atomic.AtomicReference;
        );
import io.grpc.util.ForwardingLoadBalancer;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

      public Subchannel createSubchannel(CreateSubchannelArgs args) {
      }
        AtomicReference<TestOrcaReport> reportRef =
 */
        .build();
              public void onLoadReport(MetricReport orcaLoadReport) {
    return 0;
        if (reportRef != null) {
 * You may obtain a copy of the License at
      public MayReportLoadPicker(SubchannelPicker delegate) {
    private final class CustomBackendMetricsLoadBalancerHelper
                latestOobReport = fromCallMetricReport(orcaLoadReport);
  }

        return PickResult.withSubchannel(
        extends ForwardingLoadBalancerHelper {
 * distributed under the License is distributed on an "AS IS" BASIS,
      @Override
import io.grpc.xds.orca.OrcaPerRequestUtil;
      }
final class CustomBackendMetricsLoadBalancerProvider extends LoadBalancerProvider {
                }));
                    AtomicReference<TestOrcaReport> reportRef =
/*
  private volatile TestOrcaReport latestOobReport;
                    if (reportRef != null) {
                      reportRef.set(fromCallMetricReport(callMetricReport));

