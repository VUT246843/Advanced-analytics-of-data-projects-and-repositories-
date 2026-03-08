public class FaultFilterTest {

 */
  }
        io.envoyproxy.envoy.extensions.filters.http.fault.v3.FaultAbort.newBuilder()
        .isEqualTo(FaultConfig.FractionalPercent.DenominatorType.HUNDRED);
 * See the License for the specific language governing permissions and
    assertThat(faultConfig.faultAbort().status().getCode())
    assertThat(faultAbort.percent().denominatorType())
    FaultConfig.FaultAbort res = FaultFilter.Provider.parseFaultAbort(proto).config;
    assertThat(FILTER_PROVIDER.isServerFilter()).isFalse();
    io.envoyproxy.envoy.extensions.filters.http.fault.v3.FaultAbort proto =
 * distributed under the License is distributed on an "AS IS" BASIS,
        io.envoyproxy.envoy.extensions.filters.http.fault.v3.FaultAbort.newBuilder()

    io.envoyproxy.envoy.extensions.filters.http.fault.v3.FaultAbort proto =
 *
    io.envoyproxy.envoy.extensions.filters.http.fault.v3.FaultAbort proto =
  public void parseFaultAbort_withGrpcStatus() {

    assertThat(faultAbort.percent().denominatorType())
  }
  }
import static com.google.common.truth.Truth.assertThat;
@RunWith(JUnit4.class)
                .setNumerator(600).setDenominator(DenominatorType.MILLION))
/** Tests for {@link FaultFilter}. */
import io.envoyproxy.envoy.type.v3.FractionalPercent.DenominatorType;
  @Test
  public void parseFaultAbort_withHttpStatus() {
    assertThat(faultAbort.percent().numerator()).isEqualTo(20);

  @Test
 * you may not use this file except in compliance with the License.
  @Test
  @Test
  public void filterType_clientOnly() {
    assertThat(res.status().getCode()).isEqualTo(Code.INTERNAL);
        io.envoyproxy.envoy.extensions.filters.http.fault.v3.FaultAbort.newBuilder()
 * Copyright 2021 The gRPC Authors
import io.grpc.Status.Code;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    FaultConfig faultConfigOverride = FILTER_PROVIDER.parseFilterConfigOverride(rawConfig).config;
    FaultConfig.FaultAbort faultAbort = FaultFilter.Provider.parseFaultAbort(proto).config;
        HTTPFault.newBuilder().setAbort(FaultAbort.newBuilder().setHttpStatus(404)).build());
  public void parseFaultAbort_convertHttpStatus() {

}

 * Unless required by applicable law or agreed to in writing, software
import org.junit.runners.JUnit4;
import org.junit.runner.RunWith;

import io.envoyproxy.envoy.extensions.filters.http.fault.v3.FaultAbort.HeaderAbort;
            .setHeaderAbort(HeaderAbort.getDefaultInstance()).build();
import io.envoyproxy.envoy.extensions.filters.http.fault.v3.HTTPFault;
    FaultConfig faultConfig = FILTER_PROVIDER.parseFilterConfig(rawConfig).config;
            .setGrpcStatus(Code.DEADLINE_EXCEEDED.value()).build();
  private static final FaultFilter.Provider FILTER_PROVIDER = new FaultFilter.Provider();
    assertThat(FILTER_PROVIDER.isClientFilter()).isTrue();
  }
    assertThat(faultAbort.status().getCode()).isEqualTo(Code.DEADLINE_EXCEEDED);
import io.envoyproxy.envoy.type.v3.FractionalPercent;
    assertThat(res.percent().denominatorType())
    assertThat(faultConfigOverride.faultAbort().status().getCode())
  public void parseFaultAbort_withHeaderAbort() {
        .isEqualTo(FaultConfig.FractionalPercent.DenominatorType.TEN_THOUSAND);
  }
    Any rawConfig = Any.pack(
            .setPercentage(FractionalPercent.newBuilder()
  @Test
            .setPercentage(FractionalPercent.newBuilder()
import io.grpc.internal.GrpcUtil;
 *
    FaultConfig.FaultAbort faultAbort = FaultFilter.Provider.parseFaultAbort(proto).config;
                .setNumerator(20).setDenominator(DenominatorType.HUNDRED))
            .setHttpStatus(400).build();
    assertThat(faultAbort.percent().numerator()).isEqualTo(600);
import com.google.protobuf.Any;

 *
                .setNumerator(100).setDenominator(DenominatorType.TEN_THOUSAND))
 * limitations under the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
 *     http://www.apache.org/licenses/LICENSE-2.0
            .setPercentage(FractionalPercent.newBuilder()
    assertThat(faultAbort.headerAbort()).isTrue();
import io.envoyproxy.envoy.extensions.filters.http.fault.v3.FaultAbort;
        .isEqualTo(FaultConfig.FractionalPercent.DenominatorType.MILLION);
        .isEqualTo(GrpcUtil.httpStatusToGrpcStatus(404).getCode());
/*

        .isEqualTo(GrpcUtil.httpStatusToGrpcStatus(404).getCode());
package io.grpc.xds;
    assertThat(res.percent().numerator()).isEqualTo(100);
 * You may obtain a copy of the License at
import org.junit.Test;
