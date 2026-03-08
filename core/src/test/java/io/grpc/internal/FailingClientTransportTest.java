 */
import io.grpc.CallOptions;
}

  public void newStreamStart() {
 * limitations under the License.
 * Copyright 2018 The gRPC Authors
public class FailingClientTransportTest {
import io.grpc.ClientStreamTracer;
  @Test
@RunWith(JUnit4.class)
import io.grpc.Status;
 * you may not use this file except in compliance with the License.
/**
import org.junit.Test;
import org.junit.runner.RunWith;
    stream.start(listener);
    Status error = Status.UNAVAILABLE;
 * Unless required by applicable law or agreed to in writing, software
    verify(listener).closed(eq(error), eq(rpcProgress), any(Metadata.class));
import static org.mockito.ArgumentMatchers.eq;

        TestMethodDescriptors.voidMethod(), new Metadata(), CallOptions.DEFAULT,
import io.grpc.internal.ClientStreamListener.RpcProgress;
 * distributed under the License is distributed on an "AS IS" BASIS,


    RpcProgress rpcProgress = RpcProgress.DROPPED;

 * See the License for the specific language governing permissions and
  }
 *
 *
    ClientStreamListener listener = mock(ClientStreamListener.class);
/*
 */
 * Licensed under the Apache License, Version 2.0 (the "License");
    ClientStream stream = transport.newStream(
import org.junit.runners.JUnit4;
 *
import io.grpc.testing.TestMethodDescriptors;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import static org.mockito.ArgumentMatchers.any;
 * You may obtain a copy of the License at
 * Unit tests for {@link FailingClientTransport}.
import static org.mockito.Mockito.verify;

import static org.mockito.Mockito.mock;
 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc.internal;
import io.grpc.Metadata;
    FailingClientTransport transport = new FailingClientTransport(error, rpcProgress);
        new ClientStreamTracer[] { new ClientStreamTracer() {} });
