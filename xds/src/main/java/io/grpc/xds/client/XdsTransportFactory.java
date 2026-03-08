   * Represents transport for xDS communication (e.g., a gRPC channel).
 * distributed under the License is distributed on an "AS IS" BASIS,
    void start(EventHandler<RespT> eventHandler);
 * You may obtain a copy of the License at
     */
    void sendError(Exception e);

   * An interface for handling events on a streaming call.
    void onReady();


    /**
     * Sends a message on the stream.
 *     http://www.apache.org/licenses/LICENSE-2.0


package io.grpc.xds.client;
    /**
  }
     * Application is free to ignore it.
 * See the License for the specific language governing permissions and
/**
     */
 */
     * An error is encountered. Sends the error.
  interface EventHandler<RespT> {
   * Represents a bidi streaming RPC call.
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/10823")
     * Called when status is received on the stream.
  /**
  XdsTransport create(Bootstrapper.ServerInfo serverInfo);
  interface StreamingCall<ReqT, RespT> {
    void onRecvMessage(RespT message);

     * Called when the stream is ready to send additional messages. If called the library use this
     * also {@link EventHandler#onReady()}. Application is free to ignore it.
   */
     */
     * handler to trigger resource arrival timeout, also see {@link StreamingCall#isReady()}.
     * Requests a message to be received.
     * messages will not be sent until this one is done.
  }
 * limitations under the License.
import io.grpc.MethodDescriptor;
 *
         MethodDescriptor.Marshaller<RespT> respMarshaller);
     * excessive buffering internally. Used for resource initial fetch timeout notification. See
    void sendMessage(ReqT message);
    boolean isReady();

  /**
 * you may not use this file except in compliance with the License.
         String fullMethodName, MethodDescriptor.Marshaller<ReqT> reqMarshaller,
 *
     */
 * A factory for creating new XdsTransport instances.

     */
    void onStatusReceived(Status status);
import io.grpc.ExperimentalApi;
}
    void shutdown();

 * Copyright 2024 The gRPC Authors
    /**
  interface XdsTransport {
    <ReqT, RespT> StreamingCall<ReqT, RespT> createStreamingCall(
 * Licensed under the Apache License, Version 2.0 (the "License");

     */
  }
    /**

 */

    /**
 *
   */

     * Called when a message is received on the stream.
    /**
    /** Indicates whether call is capable of sending additional messages without requiring
import io.grpc.Status;
 * Unless required by applicable law or agreed to in writing, software
public interface XdsTransportFactory {
   **/
  /**
     * Only one message will be in flight at a time; subsequent
    void startRecvMessage();

/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     */
