  /**
  @Nullable
          "Can not initialize. The env variable GRPC_BINARY_LOG_CONFIG must be valid.", e);

    if (helperForMethod == null) {
  @Nullable
  }
import io.grpc.ServerInterceptor;
 * See the License for the specific language governing permissions and
    if (helperForMethod == null) {
 * Licensed under the Apache License, Version 2.0 (the "License");
    this(sink, System.getenv("GRPC_BINARY_LOG_CONFIG"));
  }
  /**
   */
 *
  public ServerInterceptor getServerInterceptor(String fullMethodName) {
class BinaryLogProviderImpl extends BinaryLogProvider {
      // parsing the conf string may throw if it is blank or contains errors


    BinlogHelper helperForMethod = factory.getLog(fullMethodName);
  private final BinlogHelper.Factory factory;
    try {
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Creates an instance.
   * @throws IOException if initialization failed.
    this(new TempFileSink(), System.getenv("GRPC_BINARY_LOG_CONFIG"));
    }
package io.grpc.protobuf.services;
  @Override
      String fullMethodName, CallOptions callOptions) {
 * limitations under the License.
  private final BinaryLogSink sink;
   * Deprecated and will be removed in a future version of gRPC.
    BinlogHelper helperForMethod = factory.getLog(fullMethodName);
      throw new IOException(
 *
 * You may obtain a copy of the License at
    this.sink = Preconditions.checkNotNull(sink);
import com.google.common.base.Preconditions;
 * you may not use this file except in compliance with the License.

      sink.close();
      return null;
import java.io.IOException;
  // avoid using 0 because proto3 long fields default to 0 when unset
/**
 * distributed under the License is distributed on an "AS IS" BASIS,
  public BinaryLogProviderImpl(BinaryLogSink sink, String configStr) throws IOException {
 * The default implementation of a {@link BinaryLogProvider}.
   * @param sink ownership is transferred to this class.
import io.grpc.CallOptions;

  @Override
    sink.close();
  private static final AtomicLong counter = new AtomicLong(1);
import javax.annotation.Nullable;
  public BinaryLogProviderImpl(BinaryLogSink sink) throws IOException {

 */
  }
  @SuppressWarnings("InlineMeSuggester") // Only called internally; don't care
import java.util.concurrent.atomic.AtomicLong;
}
  public BinaryLogProviderImpl() throws IOException {
/*

    } catch (RuntimeException e) {
 */
   */
  }
    }
   * @param configStr config string to parse to determine logged methods and msg size limits.
      factory = new BinlogHelper.FactoryImpl(sink, configStr);
  @Override
import io.grpc.ClientInterceptor;
  public ClientInterceptor getClientInterceptor(
    return helperForMethod.getServerInterceptor(counter.getAndIncrement());
    return helperForMethod.getClientInterceptor(counter.getAndIncrement());
      return null;

 * Copyright 2018 The gRPC Authors

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
  }
 *

  public void close() throws IOException {
  }
 * Unless required by applicable law or agreed to in writing, software
  @Deprecated
