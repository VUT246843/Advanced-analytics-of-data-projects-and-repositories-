    }
/*

  }
   * handler.
   */
    @Override
    public abstract ServerStreamTracer newServerStreamTracer(
 *
    public abstract Attributes getAttributes();

}
import javax.annotation.Nullable;
    }
     * <p>Called right before the stream is created
      extends ForwardingServerCall<ReqT, RespT> {
  public abstract static class ServerCallInfo<ReqT, RespT> {
  @Deprecated
    }
    }
  private static final class ReadOnlyServerCall<ReqT, RespT>
    }

    return context;
    public String getAuthority() {
   * handler.
 * Licensed under the Apache License, Version 2.0 (the "License");

  /**
   * @deprecated Will be deleted when {@link #serverCallStarted(ServerCall)} is removed.
   * the {@code ServerCall}.  Called after {@link #filterContext} and before the application call
  public void serverCallStarted(ServerCallInfo<?, ?> callInfo) {
  /**

 * distributed under the License is distributed on an "AS IS" BASIS,
    public boolean isReady() {
    @Override
   * A data class with info about the started {@link ServerCall}.
    private static <ReqT, RespT> ReadOnlyServerCall<ReqT, RespT> create(
    @Override
  }
      return callInfo.getAuthority();

   * Called when {@link ServerCall} is created.  This is for the tracer to access information about
  /**
      return callInfo.getMethodDescriptor();
   * @deprecated Implement {@link #serverCallStarted(ServerCallInfo)} instead. This method will be
   */
    public Attributes getAttributes() {
 *
    @Override
   * Called before the interceptors and the call handlers and make changes to the Context object
    @Override
    private ReadOnlyServerCall(ServerCallInfo<ReqT, RespT> callInfo) {
     *        It should not be saved because it is not safe for read or write after the method
    public boolean isCancelled() {
import javax.annotation.concurrent.ThreadSafe;

     * @param fullMethodName the fully qualified method name
      // a dummy value
   * This class exists solely to help transition to the {@link ServerCallInfo} based API.
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/2861")
   */
    private final ServerCallInfo<ReqT, RespT> callInfo;
    public abstract MethodDescriptor<ReqT, RespT> getMethodDescriptor();
    }
  @Deprecated
    @Override
     *
    public MethodDescriptor<ReqT, RespT> getMethodDescriptor() {
     * Creates a {@link ServerStreamTracer} for a new server stream.
     *        returns.
  /**
/**
package io.grpc;
   * if needed.
  }
 */
public abstract class ServerStreamTracer extends StreamTracer {
  }
   *
 * Listens to events on a stream to collect metrics.
 * you may not use this file except in compliance with the License.

      throw new UnsupportedOperationException();
 * limitations under the License.
@ThreadSafe
    @Nullable
 *
   *     removed in a future release of gRPC.
 */
    }

 * You may obtain a copy of the License at

      // a dummy value
      return new ReadOnlyServerCall<>(callInfo);
   */

    public abstract String getAuthority();

        String fullMethodName, Metadata headers);

  /**
  }
      return false;

 * Unless required by applicable law or agreed to in writing, software
    /**
    serverCallStarted(ReadOnlyServerCall.create(callInfo));
        ServerCallInfo<ReqT, RespT> callInfo) {
   * Called when {@link ServerCall} is created.  This is for the tracer to access information about
     *
      this.callInfo = callInfo;
 *     http://www.apache.org/licenses/LICENSE-2.0
     * @param headers the received request headers.  It can be safely mutated within this method.

    protected ServerCall<ReqT, RespT> delegate() {
   * the {@code ServerCall}.  Called after {@link #filterContext} and before the application call
  public Context filterContext(Context context) {
  public abstract static class Factory {
    }
      return callInfo.getAttributes();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @SuppressWarnings("deprecation")


   *
 * See the License for the specific language governing permissions and
     */
  public void serverCallStarted(ServerCall<?, ?> call) {
   */
  }
      return false;
 * Copyright 2017 The gRPC Authors

