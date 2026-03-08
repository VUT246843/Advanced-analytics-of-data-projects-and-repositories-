 *
  }
  private TestUtils() {
package io.grpc.internal;
    return captureTransports(mockTransportFactory, null);

      return policyName;
    return captor;
 *
    @Override
import io.grpc.CallOptions;
import java.net.SocketAddress;

    }

 * you may not use this file except in compliance with the License.


  }
public final class TestUtils {
    @Override
            any(ChannelLogger.class));
   * Stub the given mock {@link ClientTransportFactory} by returning mock
import io.grpc.LoadBalancer.SubchannelPicker;
      return eag;
    public final String getPolicyName() {
/*
  }
  }
  static BlockingQueue<MockClientTransportInfo> captureTransports(
import static org.mockito.Mockito.when;

import io.grpc.LoadBalancer.Subchannel;
 * Common utility methods for tests.
        return PickResult.withSubchannel(subchannel);

import io.grpc.Metadata;
          public Runnable answer(InvocationOnMock invocation) throws Throwable {
  }
import io.grpc.MethodDescriptor;
  /** Base class for a standard LoadBalancerProvider implementation. */
   * and its listener.
  @SuppressWarnings("ReferenceEquality")

        ManagedClientTransport.Listener listener) {

          @Override
    };
    final ConnectionClientTransport transport;
                mockTransport, (ManagedClientTransport.Listener) invocation.getArguments()[0]));
            .thenReturn(mock(ClientStream.class));
    }
   */
 * distributed under the License is distributed on an "AS IS" BASIS,
     */
      ClientTransportFactory mockTransportFactory) {


  /** Creates a {@link SubchannelPicker} that returns the given {@link Subchannel} on every pick. */
    protected StandardLoadBalancerProvider(String policyName) {
      return 5;
 * Copyright 2015 The gRPC Authors
            captor.add(new MockClientTransportInfo(
            .thenReturn(InternalLogId.allocate("mocktransport", /*details=*/ null));
      }
    public void log(ChannelLogLevel level, String message) {}
 *
  }
    @Override
import org.mockito.invocation.InvocationOnMock;

    public int getPriority() {
 *     http://www.apache.org/licenses/LICENSE-2.0

 */
    return new SubchannelPicker() {
import io.grpc.ChannelLogger;


        final ConnectionClientTransport mockTransport = mock(ConnectionClientTransport.class);
            return startRunnable;
        when(mockTransport.newStream(

  static BlockingQueue<MockClientTransportInfo> captureTransports(
        }).when(mockTransport).start(any(ManagedClientTransport.Listener.class));
    @Override
import java.util.concurrent.LinkedBlockingQueue;
            any(SocketAddress.class),
 * limitations under the License.
    }
        doAnswer(new Answer<Runnable>() {
import static org.mockito.ArgumentMatchers.any;
  public static SubchannelPicker pickerOf(final Subchannel subchannel) {
import io.grpc.InternalLogId;
  public static EquivalentAddressGroup stripAttrs(EquivalentAddressGroup eag) {

import io.grpc.LoadBalancerProvider;
      @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

import io.grpc.EquivalentAddressGroup;
    final BlockingQueue<MockClientTransportInfo> captor =
  }
 * You may obtain a copy of the License at
    private final String policyName;
      ClientTransportFactory mockTransportFactory, @Nullable final Runnable startRunnable) {
    }
import java.util.concurrent.BlockingQueue;
import static org.mockito.Mockito.mock;
import io.grpc.Attributes;
      @Override
            any(ClientTransportFactory.ClientTransportOptions.class),
      return true;
    @Override
    public void log(ChannelLogLevel level, String messageFormat, Object... args) {}
  public static class NoopChannelLogger extends ChannelLogger {
    /**
        new LinkedBlockingQueue<>();
      public ConnectionClientTransport answer(InvocationOnMock invocation) throws Throwable {
import io.grpc.LoadBalancer.PickSubchannelArgs;
                ArgumentMatchers.<ClientStreamTracer[]>any()))
    final ManagedClientTransport.Listener listener;
import org.mockito.ArgumentMatchers;
     * A mock transport created by the mock transport factory.
  static class MockClientTransportInfo {
   * returns a list of {@link MockClientTransportInfo}, each of which is a started mock transport

   * {@link ManagedClientTransport}s which saves their listeners along with them. This method
        .newClientTransport(
        when(mockTransport.getLogId())
    if (eag.getAttributes() == Attributes.EMPTY) {

      this.listener = listener;
    }
     */
 * See the License for the specific language governing permissions and

      public PickResult pickSubchannel(PickSubchannelArgs args) {
    doAnswer(new Answer<ConnectionClientTransport>() {

    }).when(mockTransportFactory)
 * Licensed under the Apache License, Version 2.0 (the "License");
/**
    public boolean isAvailable() {
  /**
import org.mockito.stubbing.Answer;
import io.grpc.ClientStreamTracer;
import io.grpc.LoadBalancer.PickResult;
        // Save the listener
import static org.mockito.Mockito.doAnswer;
  public abstract static class StandardLoadBalancerProvider extends LoadBalancerProvider {
        return mockTransport;
          }
    MockClientTransportInfo(ConnectionClientTransport transport,
      this.policyName = policyName;
    /**
 */
}
    return new EquivalentAddressGroup(eag.getAddresses());
      }
    }
      this.transport = transport;
     * The listener passed to the start() of the mock transport.
  }
                any(MethodDescriptor.class), any(Metadata.class), any(CallOptions.class),
 * Unless required by applicable law or agreed to in writing, software
import javax.annotation.Nullable;
