  public void droppedRpcProgressPopulatedToListener() {
    stream.start(listener);
  @Test
import static org.mockito.ArgumentMatchers.eq;

 * distributed under the License is distributed on an "AS IS" BASIS,
    ClientStream stream = new FailingClientStream(status, RpcProgress.PROCESSED, tracers);
    Status status = Status.UNAVAILABLE;
import io.grpc.internal.ClientStreamListener.RpcProgress;

import org.junit.Test;
    ClientStreamListener listener = mock(ClientStreamListener.class);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Copyright 2018 The gRPC Authors
  };
import static org.mockito.Mockito.verify;
package io.grpc.internal;
 *
  public void processedRpcProgressPopulatedToListener() {
    ClientStreamListener listener = mock(ClientStreamListener.class);
/**
public class FailingClientStreamTest {
 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.Metadata;
import org.junit.runner.RunWith;
 *
    verify(listener).closed(eq(status), eq(RpcProgress.DROPPED), any(Metadata.class));

    stream.start(listener);
  }
 * Unless required by applicable law or agreed to in writing, software

  private static final ClientStreamTracer[] tracers = new ClientStreamTracer[] {
    Status status = Status.UNAVAILABLE;
 */
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
 * Unit tests for {@link FailingClientStream}.
import static org.mockito.ArgumentMatchers.any;
 * limitations under the License.
      new ClientStreamTracer() {}
import org.junit.runners.JUnit4;
import static org.mockito.Mockito.mock;
}
/*

 */
  }


 * Licensed under the Apache License, Version 2.0 (the "License");
    verify(listener).closed(eq(status), eq(RpcProgress.PROCESSED), any(Metadata.class));
import io.grpc.ClientStreamTracer;

  @Test
 *
    ClientStream stream = new FailingClientStream(status, RpcProgress.DROPPED, tracers);
@RunWith(JUnit4.class)
import io.grpc.Status;
