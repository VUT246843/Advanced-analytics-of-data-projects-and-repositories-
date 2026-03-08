          CallCredentials callCredentials) {
      }
import io.grpc.CallCredentials;
 *     http://www.apache.org/licenses/LICENSE-2.0

 *
  private final CallCredentials callCredentials;
    public void onHeaders(Metadata headers) {}
      handler.onReady();

      public void sendMessage(ReqT message) {


 * limitations under the License.
                    callCredentials)); // TODO(zivy): support waitForReady
    public GrpcXdsTransport(ManagedChannel channel) {

                MethodDescriptor.<ReqT, RespT>newBuilder()
import io.grpc.Status;
                    .setResponseMarshaller(respMarshaller)
      @Override
    private final CallCredentials callCredentials;
        String fullMethodName,
      this(channel, null);
import java.util.concurrent.TimeUnit;
    public <ReqT, RespT> StreamingCall<ReqT, RespT> createStreamingCall(
 */

    private final EventHandler<T> handler;
          MethodDescriptor.Marshaller<RespT> respMarshaller,
    public GrpcXdsTransport(Bootstrapper.ServerInfo serverInfo) {

                CallOptions.DEFAULT.withCallCredentials(
}
      public XdsStreamingCall(
    }
      }
    }

  @Override
import io.grpc.xds.client.Bootstrapper;
package io.grpc.xds;
 * Unless required by applicable law or agreed to in writing, software
          .build();
import io.grpc.Context;
    }
        this.call =
    }
          .keepAliveTime(5, TimeUnit.MINUTES)
  }
        call.request(1);
  public XdsTransport createForTest(ManagedChannel channel) {
        return new XdsStreamingCall<>(
    }

      @Override
        call.request(1);
    private final ManagedChannel channel;
  }
        MethodDescriptor.Marshaller<RespT> respMarshaller) {
      } finally {

  static class GrpcXdsTransport implements XdsTransport {
    this.callCredentials = callCredentials;
    public void onMessage(T message) {
      }
      public boolean isReady() {

      public void start(EventHandler<RespT> eventHandler) {
        call.start(new EventHandlerToCallListenerAdapter<>(eventHandler), new Metadata());
                    .build(),



    }
            channel.newCall(
                    .setRequestMarshaller(reqMarshaller)
    @Override
  public XdsTransport create(Bootstrapper.ServerInfo serverInfo) {
import static com.google.common.base.Preconditions.checkNotNull;
    public void shutdown() {
      this.callCredentials = callCredentials;
      try {
    @VisibleForTesting
    @Override
      this.channel = checkNotNull(channel, "channel");
    @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    public GrpcXdsTransport(Bootstrapper.ServerInfo serverInfo, CallCredentials callCredentials) {
                    .setType(MethodDescriptor.MethodType.BIDI_STREAMING)
          String methodName,
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.CallOptions;


      this(serverInfo, null);
    EventHandlerToCallListenerAdapter(EventHandler<T> eventHandler) {
    }
        MethodDescriptor.Marshaller<ReqT> reqMarshaller,
    return new GrpcXdsTransport(serverInfo, callCredentials);
import io.grpc.Grpc;
      handler.onStatusReceived(status);

    public void onClose(Status status, Metadata trailers) {
import io.grpc.Metadata;

            fullMethodName, reqMarshaller, respMarshaller, callCredentials);
    public void onReady() {
                    .setFullMethodName(methodName)
      ChannelCredentials channelCredentials = (ChannelCredentials) serverInfo.implSpecificConfig();
  }
      }
  }

    }
        call.cancel("Cancelled by XdsClientImpl", e);
      public void sendError(Exception e) {

  private static class EventHandlerToCallListenerAdapter<T> extends ClientCall.Listener<T> {

import io.grpc.xds.client.XdsTransportFactory;
    }

 * you may not use this file except in compliance with the License.



 * Copyright 2024 The gRPC Authors
      Context prevContext = Context.ROOT.attach();
import io.grpc.ClientCall;
    private class XdsStreamingCall<ReqT, RespT> implements
        XdsTransportFactory.StreamingCall<ReqT, RespT> {
      @Override
      public void startRecvMessage() {

    }
/*
      this.handler = checkNotNull(eventHandler, "eventHandler");
      }
      }
 * Licensed under the Apache License, Version 2.0 (the "License");
    }
    @VisibleForTesting
 *
 * See the License for the specific language governing permissions and
        Context.ROOT.detach(prevContext);
      handler.onRecvMessage(message);
final class GrpcXdsTransportFactory implements XdsTransportFactory {
import io.grpc.ChannelCredentials;
import com.google.common.annotations.VisibleForTesting;
      String target = serverInfo.target();
    public GrpcXdsTransport(ManagedChannel channel, CallCredentials callCredentials) {
      @Override
    @Override
      private final ClientCall<ReqT, RespT> call;
    return new GrpcXdsTransport(channel, callCredentials);

 *

        call.sendMessage(message);
      this.callCredentials = callCredentials;
        return call.isReady();
 * You may obtain a copy of the License at

import io.grpc.MethodDescriptor;
          MethodDescriptor.Marshaller<ReqT> reqMarshaller,
    @Override

      channel.shutdown();
  }
      @Override
  GrpcXdsTransportFactory(CallCredentials callCredentials) {
      this.channel = Grpc.newChannelBuilder(target, channelCredentials)
      }
    @Override
  @VisibleForTesting
  @VisibleForTesting
import io.grpc.ManagedChannel;
