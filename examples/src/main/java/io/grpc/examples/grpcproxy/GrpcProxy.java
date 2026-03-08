          server.awaitTermination(10, TimeUnit.SECONDS);
package io.grpc.examples.grpcproxy;
 *
        } catch (InterruptedException ex) {

        .build()

      @Override public void onReady() {
    @Override public byte[] parse(InputStream stream) {
    }
  };
      private final ServerCall<?, RespT> serverCall;
        synchronized (this) {
 * distributed under the License is distributed on an "AS IS" BASIS,


          } else {
import io.grpc.Grpc;
import io.grpc.ServerCall;
        serverCallListener.onClientReady();
 * <pre>{@code
          serverCallListener.clientCall.request(1);
    server.awaitTermination();
      @Override public void onHalfClose() {
    return proxy.serverCallListener;
        }
    logger.info("Proxy started, listening on " + port);
    private final ServerCallHandler<byte[], byte[]> handler;
    private final MethodDescriptor.Marshaller<byte[]> byteMarshaller = new ByteMarshaller();
 * }<pre>
    public Registry(ServerCallHandler<byte[], byte[]> handler) {
    final RequestProxy serverCallListener;

      @Override public void onMessage(RespT message) {
    }
import io.grpc.Metadata;

            // wait for it to catch up.

        serverCall.sendHeaders(headers);
    public CallProxy(ServerCall<ReqT, RespT> serverCall, ClientCall<ReqT, RespT> clientCall) {

        this.clientCall = clientCall;
        if (needToRequest) {
 *   ./build/install/examples/bin/route-guide-server
 * You may obtain a copy of the License at


    public ServerMethodDefinition<?,?> lookupMethod(String methodName, String authority) {
        }
          if (clientCall.isReady()) {
            serverCallListener.clientCall.request(1);
      }
  private static class ByteMarshaller implements MethodDescriptor.Marshaller<byte[]> {
 *   ./build/install/examples/bin/route-guide-client localhost:8981
        return ByteStreams.toByteArray(stream);
      }
        clientCall.halfClose();
    clientCall.request(1);
 *
        serverCall.sendMessage(message);
          .setFullMethodName(methodName)
      try {
  }
    }
    }
      MethodDescriptor<byte[], byte[]> methodDescriptor
      @Override public void onHeaders(Metadata headers) {
/**
      @Override
      @Override public void onMessage(ReqT message) {
        .fallbackHandlerRegistry(new Registry(proxy))
 *
import io.grpc.InsecureServerCredentials;
import io.grpc.Channel;
            // The incoming call is not ready for more responses. Stop requesting additional data
    }
  }
            needToRequest = true;
          .build();
      private boolean needToRequest;

      return ServerMethodDefinition.create(methodDescriptor, handler);
        try {
    clientCall.start(proxy.clientCallListener, headers);

    int port = 8981;
          .setType(MethodDescriptor.MethodType.UNKNOWN)
          clientCallListener.serverCall.request(1);
        channel.shutdownNow();

  public static class Registry extends HandlerRegistry {
      }
      private boolean needToRequest;
import io.grpc.Server;
  private static class CallProxy<ReqT, RespT> {
      System.out.println("Channel didn't shut down promptly");

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          } else {
/*

  public ServerCall.Listener<ReqT> startCall(
            needToRequest = true;
import com.google.common.io.ByteStreams;
  }
import java.util.logging.Logger;

        server.shutdown();

      }
      public void run() {
    });
      public RequestProxy(ClientCall<ReqT, ?> clientCall) {
 */
        if (needToRequest) {
      public ResponseProxy(ServerCall<?, RespT> serverCall) {
      synchronized void onServerReady() {
public final class GrpcProxy<ReqT, RespT> implements ServerCallHandler<ReqT, RespT> {
 * Copyright 2023, gRPC Authors All rights reserved.

      ServerCall<ReqT, RespT> serverCall, Metadata headers) {
 * limitations under the License.
        clientCall.cancel("Server cancelled", null);

import io.grpc.InsecureChannelCredentials;
    }
          needToRequest = false;
      }
        this.serverCall = serverCall;
import io.grpc.CallOptions;
 * and streaming. It doesn't care what type of messages are being used. The Registry class causes it
 *   ./build/install/examples/bin/grpc-proxy
      }
import java.io.ByteArrayInputStream;
    @Override
import io.grpc.HandlerRegistry;
        throw new RuntimeException();
import java.io.InputStream;
        = channel.newCall(serverCall.getMethodDescriptor(), CallOptions.DEFAULT);
      }
 *     http://www.apache.org/licenses/LICENSE-2.0
      }
  private static final Logger logger = Logger.getLogger(GrpcProxy.class.getName());

 * Unless required by applicable law or agreed to in writing, software
import java.io.IOException;
          = MethodDescriptor.newBuilder(byteMarshaller, byteMarshaller)
      this.handler = handler;
      // Called from ResponseProxy, which is a different thread than the ServerCall.Listener
      // callbacks.
    ManagedChannel channel = Grpc.newChannelBuilder(target, InsecureChannelCredentials.create())
 * A grpc-level proxy. GrpcProxy itself can be used unmodified to proxy any service for both unary
import io.grpc.ManagedChannel;
    Server server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
 * guide, run each in a separate terminal window:
    final ResponseProxy clientCallListener;
 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
      }
            clientCallListener.serverCall.request(1);
      clientCallListener = new ResponseProxy(serverCall);
        .build();
          if (serverCall.isReady()) {

        .start();
    if (!channel.awaitTermination(1, TimeUnit.SECONDS)) {
        }
      }
      synchronized void onClientReady() {
      serverCallListener = new RequestProxy(clientCall);
        clientCallListener.onServerReady();
import io.grpc.MethodDescriptor;
import io.grpc.Status;
  public static void main(String[] args) throws IOException, InterruptedException {
import java.util.concurrent.TimeUnit;
  @Override
            // The outgoing call is not ready for more requests. Stop requesting additional data and
import io.grpc.ClientCall;
    }
    GrpcProxy<byte[], byte[]> proxy = new GrpcProxy<byte[], byte[]>(channel);
        }
 * Licensed under the Apache License, Version 2.0 (the "License");
      private final ClientCall<ReqT, ?> clientCall;

    logger.info("Proxy will connect to " + target);
          Thread.currentThread().interrupt();
 */
          }
      @Override public void onCancel() {
    }
          needToRequest = false;

  }
    private class ResponseProxy extends ClientCall.Listener<RespT> {
    ClientCall<ReqT, RespT> clientCall
import io.grpc.ServerCallHandler;
 * <p>You can verify the proxy is being used by shutting down the proxy and seeing the client fail.
}
        synchronized (this) {
      // Called from RequestProxy, which is a different thread than the ClientCall.Listener
      }
        }
          }


    serverCall.request(1);
      }
 *
  private final Channel channel;
      }
      } catch (IOException ex) {
 * to be called for any inbound RPC, and uses plain bytes for messages which avoids marshalling
import io.grpc.ServerMethodDefinition;
      // Hold 'this' lock when accessing
    private class RequestProxy extends ServerCall.Listener<ReqT> {
        server.shutdownNow();
      @Override public void onClose(Status status, Metadata trailers) {
  public GrpcProxy(Channel channel) {
    CallProxy<ReqT, RespT> proxy = new CallProxy<ReqT, RespT>(serverCall, clientCall);
    Runtime.getRuntime().addShutdownHook(new Thread() {
            // and wait for it to catch up.

      }
    this.channel = channel;
      // callbacks.
      return new ByteArrayInputStream(value);
  }
        clientCall.sendMessage(message);
 * <p>Route guide has unary and streaming RPCs which makes it a nice showcase. To test with route
        serverCall.close(status, trailers);
      // Hold 'this' lock when accessing
    @Override public InputStream stream(byte[] value) {
    String target = "localhost:8980";


 * messages and the need for Protobuf schema information.
 *
      @Override public void onReady() {
