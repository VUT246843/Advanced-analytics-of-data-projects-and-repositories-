 */
    ServerStreamListenerBase listener = new ServerStreamListenerBase();
 * https://testing.googleblog.com/2013/07/testing-on-toilet-know-your-test-doubles.html
 *
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.BlockingQueue;
  public StreamCreation takeStreamOrFail(long timeout, TimeUnit unit) throws InterruptedException {
import java.util.concurrent.LinkedBlockingQueue;


  }
 * you may not use this file except in compliance with the License.
 * <p>TODO: Rename, since this is not actually a mock:
import io.grpc.Attributes;
 *
      this.stream = stream;
 * A {@link ServerTransportListener} that helps you write blocking unit tests.
  public final ServerTransport transport;
  }
  public MockServerTransportListener(ServerTransport transport) {
    streams.add(new StreamCreation(stream, method, headers, listener));
      fail("Timed out waiting for server stream");

public class MockServerTransportListener implements ServerTransportListener {
 *     http://www.apache.org/licenses/LICENSE-2.0
    public StreamCreation(
  }

  public void transportTerminated() {
  @Override
import io.grpc.Metadata;
  public void streamCreated(ServerStream stream, String method, Metadata headers) {
  }
 * Copyright 2025 The gRPC Authors
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    assertFalse(terminated.isDone());

import java.util.concurrent.TimeUnit;
      this.method = method;
 *
    StreamCreation stream = streams.poll(timeout, unit);
    public final String method;
  @Override
/*

    return terminated.isDone();
 * limitations under the License.
  }
import static org.junit.Assert.fail;
        ServerStream stream, String method, Metadata headers, ServerStreamListenerBase listener) {
 * You may obtain a copy of the License at
    public final ServerStreamListenerBase listener;
    this.transport = transport;

    }

}
    stream.setListener(listener);
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Unless required by applicable law or agreed to in writing, software
    if (stream == null) {
  private final BlockingQueue<StreamCreation> streams = new LinkedBlockingQueue<>();
package io.grpc.internal;
    assertTrue(terminated.set(null));
  }
  @Override
  public boolean waitForTermination(long timeout, TimeUnit unit) throws InterruptedException {
    public final ServerStream stream;
  }
  }


    return attributes;

      this.listener = listener;
  public boolean isTerminated() {
import static org.junit.Assert.assertTrue;

  private final SettableFuture<?> terminated = SettableFuture.create();
    return AbstractTransportTest.waitForFuture(terminated, timeout, unit);
    }
      this.headers = headers;
    return stream;
  public static class StreamCreation {
 * See the License for the specific language governing permissions and

 */
import static org.junit.Assert.assertFalse;
  public Attributes transportReady(Attributes attributes) {
 *
    public final Metadata headers;
/**
 * distributed under the License is distributed on an "AS IS" BASIS,
