 *


    }
        return next.newCall(method, callOptions);
   * this interceptor checks with the {@link BinaryLogProvider} to see if logging should happen
  @Override
      return total;
        }
    MethodDescriptor<byte[], byte[]> binMethod =
      }
 * you may not use this file except in compliance with the License.
import io.grpc.CallOptions;

import com.google.common.annotations.VisibleForTesting;
import io.grpc.ManagedChannel;
   * Returns a {@link ServerInterceptor} for binary logging. gRPC is free to cache the interceptor,
  @Override
        Channel next) {
    }
import io.grpc.ServerInterceptor;
                binlogInterceptor,
    private static final int MAX_BUFFER_LENGTH = 16384;
import io.grpc.InternalClientInterceptors;
      if (binlogInterceptor == null) {
                BYTEARRAY_MARSHALLER)

    private byte[] parseHelper(InputStream stream) throws IOException {
  public void close() throws IOException {

      String fullMethodName, CallOptions callOptions);
  }
    /** Copies the data from input stream to output stream. */
  protected abstract ServerInterceptor getServerInterceptor(String fullMethodName);
  }
  }
        if (r == -1) {
        InternalServerInterceptors.interceptCallHandlerCreate(
 */
import io.grpc.ClientInterceptors;
    public static long copy(InputStream from, OutputStream to) throws IOException {
 *
        InternalServerInterceptors.wrapMethod(oMethodDef, binMethod);
import java.io.ByteArrayInputStream;
  // Creating a named class makes debugging easier
            .interceptCall(method, callOptions, next);
   */
      } catch (IOException e) {
   */
   * so the interceptor must be reusable across calls. At runtime, the request and response
  private static MethodDescriptor<byte[], byte[]> toByteBufferMethod(
import com.google.common.base.Preconditions;
 *

   * This shim interceptor should always be installed as a placeholder. When a call starts,
   */
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.Channel;
    public InputStream stream(byte[] value) {
  }
   * so the interceptor must be reusable across calls. At runtime, the request and response
 * Unless required by applicable law or agreed to in writing, software
  @Nullable
    // default impl: noop
import java.io.IOException;

   * for this particular {@link ClientCall}'s method.

 * limitations under the License.
import io.grpc.BinaryLog;
  }
   */
  public static final Marshaller<byte[]> BYTEARRAY_MARSHALLER = new ByteArrayMarshaller();
  public final <ReqT, RespT> ServerMethodDefinition<?, ?> wrapMethodDefinition(
    }
  protected abstract ClientInterceptor getClientInterceptor(
  @Nullable
    @Override
        to.write(buf, 0, r);
    }
      ClientInterceptor binlogInterceptor = getClientInterceptor(
        return parseHelper(stream);
    ServerMethodDefinition<byte[], byte[]> binDef =
  /**
      return new ByteArrayInputStream(value);
import javax.annotation.Nullable;
  private static final class ByteArrayMarshaller implements Marshaller<byte[]> {
  private static final class IoUtils {
  @Override
/*
   * Returns a {@link ClientInterceptor} for binary logging. gRPC is free to cache the interceptor,
 * distributed under the License is distributed on an "AS IS" BASIS,
import java.io.InputStream;
}
import io.grpc.ServerCallHandler;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        int r = from.read(buf);
      ByteArrayOutputStream out = new ByteArrayOutputStream();
    return ClientInterceptors.intercept(channel, binaryLogShim);
    public <ReqT, RespT> ClientCall<ReqT, RespT> interceptCall(
      byte[] buf = new byte[MAX_BUFFER_LENGTH];
   * Returns {@code null} if this method is not binary logged.
      }
  }
      ServerMethodDefinition<ReqT, RespT> oMethodDef) {
  // TODO(zpencer): ensure the interceptor properly handles retries and hedging
    public static byte[] toByteArray(InputStream in) throws IOException {
  // TODO(zpencer): ensure the interceptor properly handles retries and hedging
  /**
    }
      } finally {
    /** Returns the byte array. */
    /** maximum buffer to be read is 16 KB. */
 * Copyright 2017 The gRPC Authors
      Preconditions.checkNotNull(from);
    }
    @Override
        return IoUtils.toByteArray(stream);
            .wrapClientInterceptor(
  @VisibleForTesting
        total += r;
        getServerInterceptor(oMethodDef.getMethodDescriptor().getFullMethodName());

      MethodDescriptor<?, ?> method) {
          break;
    if (binlogInterceptor == null) {


  }
  public final Channel wrapChannel(Channel channel) {
      }
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Wraps a {@link ServerMethodDefinition} such that it performs binary logging if needed.
@Internal

        throw new RuntimeException(e);
    return ServerMethodDefinition.create(binMethod, binlogHandler);
      copy(in, out);
    ServerCallHandler<byte[], byte[]> binlogHandler =
   */
  // Copied from internal
   * marshallers are always {@code Marshaller<InputStream>}.
public abstract class BinaryLogProvider extends BinaryLog {
import io.grpc.MethodDescriptor.Marshaller;
      try {
   * The pipeline of interceptors is hard coded when the {@link ManagedChannel} is created.
    return method.toBuilder(BYTEARRAY_MARSHALLER, BYTEARRAY_MARSHALLER).build();

                BYTEARRAY_MARSHALLER,
// TODO(zpencer): rename class to AbstractBinaryLog
      while (true) {
        stream.close();
import io.grpc.ClientInterceptor;
import io.grpc.Internal;
  /**

      long total = 0;


  private final ClientInterceptor binaryLogShim = new BinaryLogShim();
   * Wraps a channel to provide binary logging on {@link ClientCall}s as needed.
      } else {
      return out.toByteArray();
      Preconditions.checkNotNull(to);
      return oMethodDef;
import io.grpc.ServerMethodDefinition;
    // TODO(zpencer): make BinaryLogProvider provide a BinaryLog, and this method belongs there
import java.io.ByteArrayOutputStream;
import io.grpc.MethodDescriptor;
import java.io.OutputStream;
        BinaryLogProvider.toByteBufferMethod(oMethodDef.getMethodDescriptor());
    ServerInterceptor binlogInterceptor =
   * Returns {@code null} if this method is not binary logged.
   * marshallers are always {@code Marshaller<InputStream>}.
      }
          method.getFullMethodName(), callOptions);

        return InternalClientInterceptors
 * See the License for the specific language governing permissions and
  /**
  /**
        MethodDescriptor<ReqT, RespT> method,
  private final class BinaryLogShim implements ClientInterceptor {
            binlogInterceptor, binDef.getServerCallHandler());
import io.grpc.InternalServerInterceptors;
import io.grpc.ClientCall;
    public byte[] parse(InputStream stream) {
 * You may obtain a copy of the License at
    }
package io.grpc.protobuf.services;
      try {
    @Override
      // Copied from guava com.google.common.io.ByteStreams because its API is unstable (beta)
        CallOptions callOptions,
