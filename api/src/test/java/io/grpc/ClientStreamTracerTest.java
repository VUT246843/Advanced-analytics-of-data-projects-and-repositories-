
    assertThat(info2.getCallOptions()).isSameInstanceAs(callOptions);

/*
  @Test
    StreamInfo info = StreamInfo.newBuilder().build();
 * See the License for the specific language governing permissions and
import org.junit.runners.JUnit4;
 */
  public void streamInfo_toBuilder() {
    StreamInfo info2 = StreamInfo.newBuilder().setCallOptions(callOptions).build();
import io.grpc.ClientStreamTracer.StreamInfo;
    StreamInfo info1 = StreamInfo.newBuilder().setCallOptions(callOptions).build();
    assertThat(info.getCallOptions()).isSameInstanceAs(CallOptions.DEFAULT);
  }
import org.junit.runner.RunWith;
 * Copyright 2019, gRPC Authors All rights reserved.
  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0
}
@RunWith(JUnit4.class)

 * limitations under the License.
/** Unit tests for the embedded classes in {@link ClientStreamTracer}. */
    assertThat(info.getCallOptions()).isSameInstanceAs(callOptions);
  public void streamInfo_noEquality() {
  public void streamInfo_empty() {
 *
import static com.google.common.truth.Truth.assertThat;
  }
import org.junit.Test;
 * Unless required by applicable law or agreed to in writing, software
  }
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * you may not use this file except in compliance with the License.
  @Test
    StreamInfo info2 = info1.toBuilder().build();
 *
 * Licensed under the Apache License, Version 2.0 (the "License");

import static java.util.concurrent.TimeUnit.MINUTES;


  @Test
    StreamInfo info1 = StreamInfo.newBuilder()

    assertThat(info1).isNotSameInstanceAs(info2);
        .setCallOptions(callOptions).build();
  public void streamInfo_withInfo() {
  }
package io.grpc;
 *
    assertThat(info1).isNotEqualTo(info2);

    StreamInfo info = StreamInfo.newBuilder().setCallOptions(callOptions).build();
  private final CallOptions callOptions = CallOptions.DEFAULT.withDeadlineAfter(1, MINUTES);

public class ClientStreamTracerTest {
 * distributed under the License is distributed on an "AS IS" BASIS,
