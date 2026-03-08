public class MockServerListener implements ServerListener {
  @Override

/*
import static org.junit.Assert.fail;
  }
  private final SettableFuture<?> shutdown = SettableFuture.create();
 * See the License for the specific language governing permissions and
import static org.junit.Assert.assertTrue;
 *
    assertTrue(shutdown.set(null));
import java.util.concurrent.BlockingQueue;
  public boolean waitForShutdown(long timeout, TimeUnit unit) throws InterruptedException {
import com.google.common.util.concurrent.SettableFuture;
      throws InterruptedException {
   * Lets you customize the {@link MockServerTransportListener} installed on newly created
  }
 * You may obtain a copy of the License at
  }
    MockServerTransportListener listener = serverTransportListenerFactory.create(transport);
  public MockServerListener() {

  public void serverShutdown() {

   * {@link ServerTransport}s.
 * distributed under the License is distributed on an "AS IS" BASIS,
    MockServerTransportListener create(ServerTransport transport);
 */
  }
    if (listener == null) {
  private final BlockingQueue<MockServerTransportListener> listeners = new LinkedBlockingQueue<>();
 * Licensed under the Apache License, Version 2.0 (the "License");
      fail("Timed out waiting for server transport");
 * Copyright 2025 The gRPC Authors
 */
  }
  private final ServerTransportListenerFactory serverTransportListenerFactory;

    MockServerTransportListener listener = listeners.poll(timeout, unit);
    }
 * https://testing.googleblog.com/2013/07/testing-on-toilet-know-your-test-doubles.html
 * <p>TODO: Rename, since this is not actually a mock:
  }
  /**

}
    return AbstractTransportTest.waitForFuture(shutdown, timeout, unit);
    return listener;
 *
import java.util.concurrent.TimeUnit;
   */
  }
 * you may not use this file except in compliance with the License.
  public interface ServerTransportListenerFactory {
  public MockServerListener(ServerTransportListenerFactory serverTransportListenerFactory) {
package io.grpc.internal;
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
    this(MockServerTransportListener::new);
/**

    return listener;

 * limitations under the License.

    listeners.add(listener);
 * Unless required by applicable law or agreed to in writing, software



 *
  public MockServerTransportListener takeListenerOrFail(long timeout, TimeUnit unit)
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.concurrent.LinkedBlockingQueue;
 * A {@link ServerListener} that helps you write blocking unit tests.
    this.serverTransportListenerFactory = serverTransportListenerFactory;
  public ServerTransportListener transportCreated(ServerTransport transport) {
  @Override
