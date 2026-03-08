      assertEqualsString("fzip", clientResponseHeaders.get(MESSAGE_ACCEPT_ENCODING_KEY));
import io.grpc.ServerCall;
  private static void assertEqualsString(String expected, byte[] actual) {
    } else {
    serverDecompressors = serverDecompressors.with(Codec.Identity.NONE, false);
/**
      serverCompressors.register(serverCodec);
  }
    public void unaryCall(SimpleRequest request, StreamObserver<SimpleResponse> responseObserver) {
        assertTrue(clientCodec.anyRead);
  public void tearDown() {
 *

import static org.junit.Assert.assertTrue;
import io.grpc.ClientInterceptor;
  private Fzip clientCodec = new Fzip("fzip", Codec.Identity.NONE);
package io.grpc.testing.integration;
    if (serverEncoding) {
    @Override
      return new ClientCompressor<>(call);
    if (clientEncoding && serverAcceptEncoding) {
      boolean serverEncoding) {
        bools, // serverAcceptEncoding
      boolean clientEncoding,
 * limitations under the License.
import io.grpc.CompressorRegistry;
  @After
  @Parameters




      assertEquals("fzip", clientResponseHeaders.get(MESSAGE_ENCODING_KEY));
      super(delegate);
    } else {
    }
      clientDecompressors = clientDecompressors.with(clientCodec, true);
 * methods the server supports.  In cases where the client is willing to encode, and the server
  // may not use the compressor if the message is empty.
      headersCopy.merge(headers);
@RunWith(Parameterized.class)
import io.grpc.ServerCallHandler;
  private DecompressorRegistry serverDecompressors = DecompressorRegistry.emptyInstance();
  private Fzip serverCodec = new Fzip("fzip", Codec.Identity.NONE);
    }
    if (clientAcceptEncoding) {
    }
        .intercept(new ClientCompressorInterceptor())
        bools, // enableClientMessageCompression
import static io.grpc.internal.GrpcUtil.MESSAGE_ENCODING_KEY;
  /** The headers received by the client from the server. */
      if (serverEncoding) {
      setMessageCompression(enableClientMessageCompression);
      boolean enableServerMessageCompression,
import io.grpc.Grpc;
  private final boolean serverEncoding;
      boolean clientAcceptEncoding,
 * Copyright 2015 The gRPC Authors
        bools  // serverEncoding
              .setBody(ByteString.copyFrom(new byte[]{127})))
        .decompressorRegistry(serverDecompressors)
import io.grpc.ServerInterceptor;
  private class ServerCompressorInterceptor implements ServerInterceptor {
    clientDecompressors = clientDecompressors.with(Codec.Identity.NONE, false);
        .decompressorRegistry(clientDecompressors)
          .build());
      responseObserver.onCompleted();
import io.grpc.ForwardingClientCall.SimpleForwardingClientCall;
      clientResponseHeaders = headersCopy;
 *
        MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
  private class ClientCompressor<ReqT, RespT> extends SimpleForwardingClientCall<ReqT, RespT> {
 * actually want to encode, a dummy codec is used to record usage.  If compression is not enabled,
 */
import com.google.common.collect.Iterables;
  public static Iterable<Object[]> params() {
    }
 *


      } else {
import org.junit.Test;
      clientCompressors.register(clientCodec);
  }
import io.grpc.ServerBuilder;
    if (clientAcceptEncoding) {
      assertThat(clientResponseHeaders.get(MESSAGE_ENCODING_KEY))

  public void compression() throws Exception {
    server = ServerBuilder.forPort(0)
import io.grpc.testing.integration.TestServiceGrpc.TestServiceBlockingStub;
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
          .setPayload(Payload.newBuilder()
      .build();
      serverDecompressors = serverDecompressors.with(serverCodec, true);
    }
 *
    if (serverAcceptEncoding) {
   */
      assertNull(clientResponseHeaders.get(MESSAGE_ACCEPT_ENCODING_KEY));
    public void start(io.grpc.ClientCall.Listener<RespT> responseListener, Metadata headers) {
      assertEquals("fzip", serverResponseHeaders.get(MESSAGE_ENCODING_KEY));

    }
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.ManagedChannel;
 * doing the right thing.
  /**
import java.util.List;
      if (clientEncoding && serverAcceptEncoding) {
    }
    ), List::toArray);
import io.grpc.Channel;
      super(delegate);
    @Override

  private volatile Metadata serverResponseHeaders;
    return Iterables.transform(Lists.cartesianProduct(
        .start();
        assertFalse(serverCodec.anyWritten);
 * <p>Because of the asymmetry of clients and servers, clients will not know what decompression
        .build();
}
          .isAnyOf(Codec.Identity.NONE.getMessageEncoding(), null);
    }
      assertFalse(serverCodec.anyWritten);
import io.grpc.testing.integration.Messages.Payload;
    if (serverAcceptEncoding) {
    channel.shutdownNow();
  private TestServiceBlockingStub stub;
      Metadata headersCopy = new Metadata();
  }
        assertTrue(serverCodec.anyRead);
 * Unless required by applicable law or agreed to in writing, software
    this.serverEncoding = serverEncoding;
    }
      responseObserver.onNext(SimpleResponse.newBuilder()
    }
  public CompressionTest(
    if (clientAcceptEncoding && serverEncoding) {
        assertFalse(clientCodec.anyWritten);
import io.grpc.DecompressorRegistry;

  private volatile Metadata clientResponseHeaders;

    executor.shutdownNow();
import io.grpc.testing.integration.Messages.SimpleRequest;



            "localhost:" + server.getPort(), InsecureChannelCredentials.create())
import io.grpc.stub.StreamObserver;
  }
      }
    } else {
  public void setUp() throws Exception {
import static io.grpc.internal.GrpcUtil.MESSAGE_ACCEPT_ENCODING_KEY;
  // Ensures that both the request and response messages are more than 0 bytes.  The framer/deframer
import io.grpc.testing.integration.Messages.SimpleResponse;
public class CompressionTest {
  private final boolean enableServerMessageCompression;
            ServerInterceptors.intercept(new LocalServer(), new ServerCompressorInterceptor()))
  }
    assertEquals(expected, new String(actual, Charset.forName("US-ASCII")));
        .addService(
import static org.junit.Assert.assertEquals;
      assertFalse(serverCodec.anyRead);

 * the codec will see no data pass through.  This is checked on each test to ensure the code is
 * is willing to decode, a second RPC is sent to show that the client has learned and will use


      if (enableServerMessageCompression) {
  private static final SimpleRequest REQUEST = SimpleRequest.newBuilder()
  @Before
      headersCopy.merge(headers);
    this.serverAcceptEncoding = serverAcceptEncoding;
import java.nio.charset.Charset;
      assertFalse(clientCodec.anyRead);
      }
import io.grpc.ClientCall;

 *
  }

      assertNull(serverResponseHeaders.get(MESSAGE_ENCODING_KEY));
  private CompressorRegistry clientCompressors = CompressorRegistry.newEmptyInstance();
   * Auto called by test.
   */
    }

 *     http://www.apache.org/licenses/LICENSE-2.0
  private Server server;
        call.setCompression("fzip");
      if (enableClientMessageCompression) {
  private DecompressorRegistry clientDecompressors = DecompressorRegistry.emptyInstance();
 * You may obtain a copy of the License at
import org.junit.runners.Parameterized;
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
      }

        bools, // clientEncoding
        assertFalse(clientCodec.anyRead);
  private final boolean serverAcceptEncoding;
 * See the License for the specific language governing permissions and
  // Params
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import io.grpc.MethodDescriptor;
   * Parameters for test.

    channel = Grpc.newChannelBuilder(
 * you may not use this file except in compliance with the License.
  private final boolean enableClientMessageCompression;
    stub.unaryCall(REQUEST);
    }
import io.grpc.Server;
  private final boolean clientEncoding;
      }
 */
import static org.junit.Assert.assertNull;
  private CompressorRegistry serverCompressors = CompressorRegistry.newEmptyInstance();
        bools, // clientAcceptEncoding
import org.junit.runner.RunWith;
  }
  private class ClientHeadersCapture<RespT> extends SimpleForwardingClientCallListener<RespT> {
      assertFalse(clientCodec.anyWritten);
      .setResponseSize(1)
import io.grpc.InsecureChannelCredentials;

        .compressorRegistry(clientCompressors)
import com.google.protobuf.ByteString;
import static com.google.common.truth.Truth.assertThat;
    this.clientAcceptEncoding = clientAcceptEncoding;
        assertFalse(serverCodec.anyRead);
    List<Boolean> bools = Lists.newArrayList(false, true);
 * the encoding.
        assertTrue(serverCodec.anyWritten);
  /** The headers received by the server from the client. */
import java.util.concurrent.ScheduledExecutorService;
  }
        bools, // enableServerMessageCompression
    }
    } else {
    // Second call, once the client knows what the server supports.
  }
        ServerCall<ReqT, RespT> call, Metadata headers, ServerCallHandler<ReqT, RespT> next) {
        .compressorRegistry(serverCompressors)
 * <p>In cases where compression is negotiated, but either the client or the server doesn't
      return next.startCall(call, headers);
    public void onHeaders(Metadata headers) {
    this.enableClientMessageCompression = enableClientMessageCompression;
    @Override
    this.enableServerMessageCompression = enableServerMessageCompression;
    stub = TestServiceGrpc.newBlockingStub(channel);
      } else {
      boolean enableClientMessageCompression,
import io.grpc.ClientCall.Listener;

      serverResponseHeaders = headersCopy;
      assertNull(serverResponseHeaders.get(MESSAGE_ACCEPT_ENCODING_KEY));
      ClientCall<ReqT, RespT> call = next.newCall(method, callOptions);

      assertEqualsString("fzip", serverResponseHeaders.get(MESSAGE_ACCEPT_ENCODING_KEY));
      super.onHeaders(headers);
    this.clientEncoding = clientEncoding;
      super.start(new ClientHeadersCapture<>(responseListener), headers);
import io.grpc.ForwardingClientCallListener.SimpleForwardingClientCallListener;
    @Override
import com.google.common.collect.Lists;
    if (clientEncoding) {
    private ClientHeadersCapture(Listener<RespT> delegate) {
      call.setMessageCompression(enableServerMessageCompression);
  private static final ScheduledExecutorService executor = Executors.newScheduledThreadPool(2);
  /**
      // Either identity or null is accepted.
  private static final class LocalServer extends TestServiceGrpc.TestServiceImplBase {
  private final boolean clientAcceptEncoding;
import io.grpc.Metadata;
 * Tests for compression configurations.
import io.grpc.testing.integration.TransportCompressionTest.Fzip;
import io.grpc.ServerInterceptors;
import io.grpc.Codec;
import io.grpc.CallOptions;
    protected ClientCompressor(ClientCall<ReqT, RespT> delegate) {
      boolean serverAcceptEncoding,
  }
        .build()
import static org.junit.Assert.assertFalse;
  @Test
  private ManagedChannel channel;
import org.junit.Before;
/*
    }
    @Override


import org.junit.runners.Parameterized.Parameters;
  private class ClientCompressorInterceptor implements ClientInterceptor {
import java.util.concurrent.Executors;
        assertTrue(clientCodec.anyWritten);
        callOptions = callOptions.withCompression("fzip");

    server.shutdownNow();
      Metadata headersCopy = new Metadata();
import org.junit.After;
    public <ReqT, RespT> io.grpc.ServerCall.Listener<ReqT> interceptCall(
    }
