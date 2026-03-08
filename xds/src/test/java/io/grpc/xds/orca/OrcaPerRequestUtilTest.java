  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
        OrcaPerRequestUtil.getInstance().newOrcaClientStreamTracerFactory(orcaListener1);
   * Tests the case when parent policy creates its own {@link ClientStreamTracer.Factory}, ORCA
    ArgumentCaptor<ClientStreamTracer.StreamInfo> streamInfoCaptor =
  private OrcaPerRequestReportListener orcaListener1;
import io.grpc.xds.orca.OrcaPerRequestUtil.OrcaPerRequestReportListener;
  private OrcaPerRequestReportListener orcaListener2;
import org.mockito.Mock;
        OrcaLoadReport.getDefaultInstance());

    // When the trailer contains an ORCA report, callbacks for both listeners will be invoked.
        && a.getQps() == b.getQps()
  }
    ClientStreamTracer childTracer =


 * See the License for the specific language governing permissions and
                             MetricReport b) {

        OrcaLoadReport.getDefaultInstance());
    trailer.put(
import org.mockito.junit.MockitoJUnit;
    ClientStreamTracer.Factory factory =
import static org.mockito.Mockito.when;

        OrcaReportingTracerFactory.ORCA_ENDPOINT_LOAD_METRICS_KEY,
  /**
    verify(parentFactory).newClientStreamTracer(streamInfoCaptor.capture(), any(Metadata.class));
/*
    ClientStreamTracer.StreamInfo capturedInfo = streamInfoCaptor.getValue();
    verifyNoMoreInteractions(orcaListener1);

import static org.mockito.Mockito.verifyNoInteractions;
import static com.google.common.truth.Truth.assertThat;
  static boolean reportEqual(MetricReport a,
    Metadata trailer = new Metadata();

public class OrcaPerRequestUtilTest {
import com.github.xds.data.orca.v3.OrcaLoadReport;
    // Child factory will augment the StreamInfo and pass it to the parent factory.
    verifyNoInteractions(orcaListener2);
    // Both listener will receive the same ORCA report instance, which means deserialization
    verifyNoMoreInteractions(orcaListener2);
  @Test
   */
    // When the trailer does not contain ORCA report, listener callback will not be invoked.
    trailer.put(
    ArgumentCaptor<MetricReport> childReportCap = ArgumentCaptor.forClass(MetricReport.class);
  }
import org.junit.runners.JUnit4;
import org.mockito.junit.MockitoRule;
        childFactory.newClientStreamTracer(STREAM_INFO, new Metadata());
    public MetricsReportMatcher(MetricReport report) {
    private MetricReport original;
 * Unit tests for {@link OrcaPerRequestUtil} class.
    doNothing().when(fakeTracer).inboundTrailers(any(Metadata.class));
        OrcaReportingTracerFactory.ORCA_ENDPOINT_LOAD_METRICS_KEY,
import com.google.common.base.Objects;
  /**
 * you may not use this file except in compliance with the License.
                OrcaPerRequestUtil.getInstance().newOrcaClientStreamTracerFactory(orcaListener1)));
    OrcaLoadReport report = OrcaLoadReport.getDefaultInstance();
    public boolean matches(MetricReport argument) {
    parentTracer.inboundTrailers(trailer);
    ArgumentCaptor<MetricReport> parentReportCap = ArgumentCaptor.forClass(MetricReport.class);
 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.ClientStreamTracer;
   * call trailer arrives and ORCA report deserialization happens only once.


        argThat(new MetricsReportMatcher(OrcaPerRequestUtil.fromOrcaLoadReport(report))));
    tracer.inboundTrailers(trailer);
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
            delegatesTo(
    @Override
  public void singlePolicyTypicalWorkflow() {
    verify(orcaListener1).onLoadReport(
    assertThat(reportEqual(reportCaptor.getValue(),
   */
      ClientStreamTracer.StreamInfo.newBuilder().build();

    ClientStreamTracer.Factory parentFactory =
  @Test
 * You may obtain a copy of the License at

    ArgumentCaptor<ClientStreamTracer.StreamInfo> streamInfoCaptor =
@RunWith(JUnit4.class)
import io.grpc.Metadata;
import org.junit.runner.RunWith;
        OrcaPerRequestUtil.fromOrcaLoadReport(OrcaLoadReport.getDefaultInstance()))).isTrue();
            any(ClientStreamTracer.StreamInfo.class), any(Metadata.class)))

        ArgumentCaptor.forClass(ClientStreamTracer.StreamInfo.class);

                .newOrcaClientStreamTracerFactory(parentFactory, orcaListener2)));
  public void twoLevelPoliciesTypicalWorkflow() {
   * trailer arrives.
 */
  static final class MetricsReportMatcher implements ArgumentMatcher<MetricReport> {
   */
    ClientStreamTracer fakeTracer = mock(ClientStreamTracer.class);
    ClientStreamTracer.Factory childFactory =
  }
        mock(ClientStreamTracer.Factory.class,
    ClientStreamTracer tracer = factory.newClientStreamTracer(STREAM_INFO, new Metadata());
    when(fakeDelegateFactory.newClientStreamTracer(
      this.original = report;
        .newClientStreamTracer(streamInfoCaptor.capture(), any(Metadata.class));
   * Tests parent-child load balance policies' listeners both receive per-request ORCA reports upon
    trailer.put(
        parentFactory.newClientStreamTracer(STREAM_INFO, new Metadata());
        mock(ClientStreamTracer.Factory.class,
    assertThat(childReportCap.getValue()).isSameInstanceAs(parentReportCap.getValue());
 *     http://www.apache.org/licenses/LICENSE-2.0
            .newOrcaClientStreamTracerFactory(parentFactory, orcaListener2);
        OrcaPerRequestUtil.getInstance()
        OrcaPerRequestUtil.getInstance()
    return a.getCpuUtilization() == b.getCpuUtilization()
        && Objects.equal(a.getRequestCostMetrics(), b.getRequestCostMetrics())
            delegatesTo(OrcaPerRequestUtil.getInstance()
import org.junit.Rule;
    }
        && a.getMemoryUtilization() == b.getMemoryUtilization()
    ClientStreamTracer parentTracer =
import static org.mockito.Mockito.mock;
   * Tests a single load balance policy's listener receive per-request ORCA reports upon call
    verify(orcaListener1).onLoadReport(parentReportCap.capture());
        .thenReturn(fakeTracer);
    }
    assertThat(parentStreamInfo).isNotEqualTo(STREAM_INFO);
  private static final ClientStreamTracer.StreamInfo STREAM_INFO =
 *

    verifyNoMoreInteractions(orcaListener1);
  }
    tracer.inboundTrailers(trailer);
import org.junit.Test;
  @Mock
package io.grpc.xds.orca;
import static org.mockito.ArgumentMatchers.any;
    verify(fakeDelegateFactory)
/**
    Metadata trailer = new Metadata();
  @Mock
    assertThat(capturedInfo).isNotEqualTo(STREAM_INFO);
   * reports are only forwarded to the parent's listener.
    verify(orcaListener2).onLoadReport(childReportCap.capture());
import io.grpc.xds.orca.OrcaPerRequestUtil.OrcaReportingTracerFactory;
    ArgumentCaptor<MetricReport> reportCaptor = ArgumentCaptor.forClass(MetricReport.class);
  public void onlyParentPolicyReceivesReportsIfCreatesOwnTracer() {

        OrcaPerRequestUtil.fromOrcaLoadReport(OrcaLoadReport.getDefaultInstance()))).isTrue();
    ClientStreamTracer.Factory fakeDelegateFactory = mock(ClientStreamTracer.Factory.class);
    // When the trailer contains an ORCA report, listener callback will be invoked.
    // The OrcaReportingTracerFactory will augment the StreamInfo passed to its
        ArgumentCaptor.forClass(ClientStreamTracer.StreamInfo.class);
import org.mockito.ArgumentCaptor;
    verifyNoInteractions(childFactory);
  /**
import static org.mockito.Mockito.verifyNoMoreInteractions;
      return reportEqual(original, argument);

import static org.mockito.Mockito.verify;
    Metadata trailer = new Metadata();
 *

        && Objects.equal(a.getUtilizationMetrics(), b.getUtilizationMetrics())
            .newOrcaClientStreamTracerFactory(fakeDelegateFactory, orcaListener1);
    // happens only once.
    // When the trailer does not contain ORCA report, no listener callback will be invoked.
    // newClientStreamTracer method. The augmented StreamInfo's CallOptions will contain
    childTracer.inboundTrailers(trailer);

 * Copyright 2019 The gRPC Authors
import static org.mockito.ArgumentMatchers.argThat;

  @Test
    // Use a mocked noop stream tracer factory as the original stream tracer factory.
}
import io.grpc.services.MetricReport;
    ClientStreamTracer.Factory parentFactory =
    assertThat(reportEqual(parentReportCap.getValue(),
        OrcaReportingTracerFactory.ORCA_ENDPOINT_LOAD_METRICS_KEY, report);
    ClientStreamTracer.StreamInfo parentStreamInfo = streamInfoCaptor.getValue();
    verify(orcaListener1).onLoadReport(reportCaptor.capture());
    // a OrcaReportBroker, in which has the registered listener.
import static org.mockito.Mockito.doNothing;
 * Unless required by applicable law or agreed to in writing, software
import org.mockito.ArgumentMatcher;
        && a.getEps() == b.getEps()
        && Objects.equal(a.getNamedMetrics(), b.getNamedMetrics());
        && a.getApplicationUtilization() == b.getApplicationUtilization()
    ClientStreamTracer.Factory childFactory =
    childTracer.inboundTrailers(trailer);
  }
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
import static org.mockito.AdditionalAnswers.delegatesTo;
