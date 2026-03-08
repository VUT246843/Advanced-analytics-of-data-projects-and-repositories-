 * See the License for the specific language governing permissions and
import static com.google.common.truth.Truth.assertThat;
@RunWith(JUnit4.class)
    assertThat(result.getStatus().isOk()).isTrue();
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    Object config = "fake_config";
import static org.mockito.Mockito.mock;
    assertThat(result.getStatus().isOk()).isFalse();
 * limitations under the License.
  }
 * You may obtain a copy of the License at
        builder.setConfig(config).setInterceptor(interceptor).build();
    assertThat(result.getStatus().getCode()).isEqualTo(Code.INTERNAL);
    Result result = Result.forError(Status.INTERNAL.withDescription("failed"));
 *     http://www.apache.org/licenses/LICENSE-2.0
  }
import org.junit.Test;
    assertThat(result.getStatus().getDescription()).isEqualTo("failed");
 * Licensed under the Apache License, Version 2.0 (the "License");
public class InternalConfigSelectorTest {
    InternalConfigSelector.Result.Builder builder = InternalConfigSelector.Result.newBuilder();
 * Copyright 2020 The gRPC Authors
}
    assertThat(result.getInterceptor()).isSameInstanceAs(interceptor);
 *
import io.grpc.InternalConfigSelector.Result;
import org.junit.runner.RunWith;
 *
  public void errorResult() {
    InternalConfigSelector.Result result =
/** Tests for {@link InternalConfigSelector}. */
 *


import org.junit.runners.JUnit4;
    assertThat(result.getConfig()).isEqualTo(config);
 * distributed under the License is distributed on an "AS IS" BASIS,
    ClientInterceptor interceptor = mock(ClientInterceptor.class);
package io.grpc;
import io.grpc.Status.Code;
 * you may not use this file except in compliance with the License.
 * Unless required by applicable law or agreed to in writing, software
  public void resultBuilder() {
/*



  @Test
  @Test
