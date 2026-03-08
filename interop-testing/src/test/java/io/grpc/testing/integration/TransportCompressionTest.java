    compressors.register(Codec.Identity.NONE);
            return new ForwardingClientCall<ReqT, RespT>() {
import java.io.FilterInputStream;
        .setPayload(Payload.newBuilder()
  @Override
import io.grpc.Metadata;
 * You may obtain a copy of the License at
    final SimpleRequest request = SimpleRequest.newBuilder()
          return total;
        @Override
          anyRead = true;
  static class Fzip implements Codec {
                    return responseListener;
 */
                };
 * Copyright 2015 The gRPC Authors
      };

import io.grpc.testing.integration.Messages.SimpleRequest;
          @Override
    InternalNettyServerBuilder.setStatsEnabled(builder, false);
        .compressorRegistry(compressors)
                  protected io.grpc.ClientCall.Listener<RespT> delegate() {
        })

 * Unless required by applicable law or agreed to in writing, software
  public void compresses() {
        .setResponseSize(314159)
  private static final CompressorRegistry compressors = CompressorRegistry.newEmptyInstance();
  private static final Fzip FZIPPER = new Fzip("gzip", new Codec.Gzip());
              MethodDescriptor<ReqT, RespT> method, CallOptions callOptions, Channel next) {
    assertTrue(FZIPPER.anyRead);
  @Test
                ClientCall.Listener<RespT> listener = new ForwardingClientCallListener<RespT>() {
      return actualName;
        public int read() throws IOException {
  private static final DecompressorRegistry decompressors = DecompressorRegistry.emptyInstance()
              Listener<ReqT> listener = next.startCall(call, headers);
                    super.onHeaders(headers);
      };
          int val = super.read();
import io.grpc.internal.GrpcUtil;

    FZIPPER.anyRead = false;

import java.io.IOException;

        .build();
    volatile Codec delegate;
    // Assert that compression took place
    volatile boolean anyWritten;
 * you may not use this file except in compliance with the License.
    assertTrue(FZIPPER.anyWritten);
import io.grpc.ServerCall;
    NettyChannelBuilder builder = NettyChannelBuilder.forAddress(getListenAddress())
                  @Override
public class TransportCompressionTest extends AbstractInteropTest {
            .setBody(ByteString.copyFrom(new byte[314159])))
  private volatile boolean expectFzip;
import org.junit.BeforeClass;
    InternalNettyChannelBuilder.setStatsEnabled(builder, false);
        }
    }
  public void beforeTests() {
                setMessageCompression(true);
        .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE)
                    }
            final ClientCall<ReqT, RespT> call = next.newCall(method, callOptions);
import io.grpc.ClientInterceptor;

    expectFzip = true;
                  @Override
}
        }
    NettyServerBuilder builder = NettyServerBuilder.forPort(0, InsecureServerCredentials.create())
/*

import io.grpc.Codec;
        .maxInboundMessageSize(AbstractInteropTest.MAX_MESSAGE_SIZE)
import io.grpc.netty.NettyServerBuilder;
  }
import org.junit.runners.JUnit4;
import io.grpc.ServerCallHandler;
                    if (expectFzip) {

   */
 * See the License for the specific language governing permissions and
import org.junit.runner.RunWith;
    @Override

            @Override
        public void write(int b) throws IOException {
            public <ReqT, RespT> Listener<ReqT> interceptCall(ServerCall<ReqT, RespT> call,
        .usePlaintext();
              call.setMessageCompression(true);
                  }
  }
import java.io.OutputStream;
          });
    return builder.addStreamTracerFactory(createCustomCensusTracerFactory());

import com.google.protobuf.ByteString;
          int total = super.read(b, off, len);
import io.grpc.InsecureServerCredentials;
  @BeforeClass
      this.actualName = actualName;
            .setBody(ByteString.copyFrom(new byte[271828])))
              protected ClientCall<ReqT, RespT> delegate() {
        @Override
                  public void onHeaders(Metadata headers) {
    FZIPPER.anyWritten = false;
import io.grpc.netty.InternalNettyServerBuilder;
          return val;
    // Disable the default census stats interceptor, use testing interceptor instead.
              public void start(
    public InputStream decompress(InputStream is) throws IOException {
    @Override
  @Before

          anyWritten = true;
import io.grpc.ForwardingClientCall;
        .decompressorRegistry(decompressors)
  /**

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import static org.junit.Assert.assertEquals;
        .decompressorRegistry(decompressors)
                Metadata headers, ServerCallHandler<ReqT, RespT> next) {
        .setPayload(Payload.newBuilder()
      return new FilterInputStream(delegate.decompress(is)) {

        .setResponseCompressed(BoolValue.newBuilder().setValue(true))
    public Fzip(String actualName, Codec delegate) {
 *
  protected NettyChannelBuilder createChannelBuilder() {
          public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
        .intercept(new ServerInterceptor() {

import io.grpc.MethodDescriptor;
  }

import org.junit.Test;
                return call;
                      String encoding = headers.get(GrpcUtil.MESSAGE_ENCODING_KEY);
              }
@RunWith(JUnit4.class)
import java.io.FilterOutputStream;
import io.grpc.testing.integration.Messages.BoolValue;
                super.start(listener, headers);
      .with(Codec.Identity.NONE, false)
import io.grpc.DecompressorRegistry;

              @Override
    }
                  final ClientCall.Listener<RespT> responseListener, Metadata headers) {
import io.grpc.ServerCall.Listener;

        @Override
  public static void registerCompressors() {
import io.grpc.ServerInterceptor;

    compressors.register(FZIPPER);
                  }
  // Masquerade as identity.

import io.grpc.ForwardingClientCallListener;
 * limitations under the License.
              // TODO(carl-mastrangelo): check that encoding was set.
    @Override
  @Override
import io.grpc.ClientCall;
        .build();
      return new FilterOutputStream(delegate.compress(os)) {
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.CompressorRegistry;
import io.grpc.testing.integration.Messages.Payload;
 * Tests that compression is turned on.
import io.grpc.Channel;
          anyRead = true;
            }
                      assertEquals(encoding, FZIPPER.getMessageEncoding());
  }

              return listener;

  protected ServerBuilder<?> getServerBuilder() {
   * Fzip is a custom compressor.
              }
    assertEquals(goldenResponse, blockingStub.unaryCall(request));
import io.grpc.netty.InternalNettyChannelBuilder;
        }
    public String getMessageEncoding() {
 *
      this.delegate = delegate;
import io.grpc.netty.NettyChannelBuilder;
          super.write(b);
    // Disable the default census stats tracer, use testing tracer instead.
    return builder.intercept(createCensusStatsClientInterceptor());
    }

 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.ServerBuilder;
      .with(FZIPPER, true);
import org.junit.Before;
    }
 */

              @Override
    final SimpleResponse goldenResponse = SimpleResponse.newBuilder()
    public OutputStream compress(OutputStream os) throws IOException {
    private final String actualName;
  }
import io.grpc.testing.integration.Messages.SimpleResponse;
/**
    volatile boolean anyRead;
package io.grpc.testing.integration;
 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.CallOptions;
  }
import static org.junit.Assert.assertTrue;
        public int read(byte[] b, int off, int len) throws IOException {

import java.io.InputStream;
            };
 *
        .compressorRegistry(compressors)
        .intercept(new ClientInterceptor() {
          }
