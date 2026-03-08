    mockConfig = mock(ObservabilityConfig.class);
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThat(clientResultParams).isEqualTo(expectedParams);
    assertThat(mockConfig.getServerLogFilters()).isEmpty();

    when(mockConfig.getClientLogFilters()).thenReturn(configLogFilters);
  public void checkMethodToBeLoggedConditional() {
 * Copyright 2022 The gRPC Authors
          new LogFilter(
    FilterParams clientResultParams1
            new LogFilter(
  public void checkMethodLog_withoutLogFilters() {

  }
    configFilterHelper = ConfigFilterHelper.getInstance(mockConfig);
              Collections.emptySet(), Collections.emptySet(), true,
              128, 128, false));
  }
  public void setup() {
        FilterParams.create(false, 0, 0);
    when(mockConfig.getClientLogFilters()).thenReturn(sampleLogFilters);
public class ConfigFilterHelperTest {
        = configFilterHelper.logRpcMethod("service3/Method3", true);

  }

  private ConfigFilterHelper configFilterHelper;
 * See the License for the specific language governing permissions and
import io.grpc.gcp.observability.ObservabilityConfig.LogFilter;
  }
    FilterParams expectedParams =
        ImmutableList.of(
import static org.mockito.Mockito.when;
import org.junit.Before;
    when(mockConfig.getServerLogFilters()).thenReturn(sampleLogFilters);


  @Test
    assertThat(mockConfig.getClientLogFilters()).isEmpty();
import io.grpc.gcp.observability.interceptors.ConfigFilterHelper.FilterParams;
    List<LogFilter> sampleLogFilters =
 */
  @Test
        FilterParams.create(false, 0, 0);
 *
    when(mockConfig.getServerLogFilters()).thenReturn(configLogFilters);
        FilterParams.create(true, 2048, 1024);
                Collections.emptySet(), Collections.emptySet(), true,
        = configFilterHelper.logRpcMethod("service3/Method3", true);
import java.util.Collections;
          new LogFilter(
          new LogFilter(Collections.emptySet(), Collections.singleton("service1/Method2"), false,
    FilterParams expectedParams =
 *
        FilterParams.create(true, 1024, 1024);
import com.google.common.collect.ImmutableList;

    assertThat(resultParamsWildCard).isEqualTo(expectedParamsWildCard);
/*
  @Test

        = configFilterHelper.logRpcMethod("service4/method3", false);
        = configFilterHelper.logRpcMethod("service2/Method1", true);
package io.grpc.gcp.observability.interceptors;
 *     http://www.apache.org/licenses/LICENSE-2.0
    List<LogFilter> sampleLogFilters =
  @Before
    when(mockConfig.getClientLogFilters()).thenReturn(sampleLogFilters);
  public void checkMethodNotToBeLogged() {
        = configFilterHelper.logRpcMethod("service1/Method6", false);
    when(mockConfig.getServerLogFilters()).thenReturn(sampleLogFilters);
  @Test
    when(mockConfig.isEnableCloudLogging()).thenReturn(true);

        = configFilterHelper.logRpcMethod("service1/Method2", true);
            new LogFilter(
  private ObservabilityConfig mockConfig;
 * limitations under the License.
 * you may not use this file except in compliance with the License.

          new LogFilter(


import static org.mockito.Mockito.mock;
                4096, 4096, false));
                Collections.singleton("service2/Method1"), Collections.emptySet(), false,

 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(serverResultParams).isEqualTo(expectedParams);
  @Test
    FilterParams clientResultParams2
  }
    assertThat(serverResultParams).isEqualTo(expectedParams);
        = configFilterHelper.logRpcMethod("service2/Method1", true);
    FilterParams clientResultParams
    assertThat(serverResultParams).isEqualTo(expectedParams);
 *
    assertThat(serverResultParams).isEqualTo(excludeParams);

  }
            new LogFilter(Collections.emptySet(), Collections.singleton("service2/*"), false,
                1024, 1024, true),
  private static final ImmutableList<LogFilter> configLogFilters =
              Collections.singleton("service2"), Collections.singleton("service4/method3"), false,
        ImmutableList.of(
    assertThat(mockConfig.getClientLogFilters()).isEmpty();
        = configFilterHelper.logRpcMethod("service2/Method1", false);
    assertThat(clientResultParams1).isEqualTo(expectedParams);
    FilterParams expectedParams =
import io.grpc.gcp.observability.ObservabilityConfig;

        FilterParams.create(false, 0, 0);
import java.util.List;
    FilterParams excludeParams =
    FilterParams expectedParamsWildCard =

                2048, 1024, false));
    FilterParams serverResultParams
 * Unless required by applicable law or agreed to in writing, software
    assertThat(resultParams).isEqualTo(expectedParams);
    FilterParams expectedParams =
    FilterParams serverResultParams
}
    assertThat(clientResultParams2).isEqualTo(expectedParams);
    FilterParams serverResultParams
              Collections.singleton("service2"), Collections.singleton("service4/method2"), false,
      ImmutableList.of(
        = configFilterHelper.logRpcMethod("service1/Method6", true);
              1024, 1024, false),
    FilterParams serverResultParams
import org.junit.Test;
    assertThat(clientResultParams).isEqualTo(expectedParams);
    when(mockConfig.isEnableCloudLogging()).thenReturn(true);

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        FilterParams.create(true, 4096, 4096);
import static com.google.common.truth.Truth.assertThat;


    FilterParams clientResultParams
              2048, 1024, false),
 * You may obtain a copy of the License at
        = configFilterHelper.logRpcMethod("service3/Method3", false);
  public void checkMethodAlwaysLogged() {
  public void enableCloudLogging_withoutLogFilters() {
              2048, 1024, true),
    assertThat(mockConfig.getServerLogFilters()).isEmpty();
    FilterParams resultParams
    FilterParams resultParamsWildCard
