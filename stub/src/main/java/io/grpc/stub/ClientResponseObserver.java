 *
/*
   *     public void beforeStart(final ClientCallStreamObserver&lt;Req&gt; requestStream) {
 *
  void beforeStart(final ClientCallStreamObserver<ReqT> requestStream);

 * Licensed under the Apache License, Version 2.0 (the "License");
/**
 */
   */
 * distributed under the License is distributed on an "AS IS" BASIS,
public interface ClientResponseObserver<ReqT, RespT> extends StreamObserver<RespT> {
 * advanced features of a call such as flow-control.
 * Copyright 2016 The gRPC Authors
   * Called by the runtime prior to the start of a call to provide a reference to the
   * {@link ClientCallStreamObserver#disableAutoRequestWithInitial(int)} may be called within
   * <pre>
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   *
   * this callback
}
 * Specialization of {@link StreamObserver} implemented by clients in order to interact with the
   * </pre>
   *   // Copy an iterator to the request stream under flow-control
   *       StreamObservers.copyWithFlowControl(someIterator, requestStream);
 * Unless required by applicable law or agreed to in writing, software
   * onReady events, disable auto inbound flow and perform other advanced functions.
package io.grpc.stub;
   *   });
   *   someStub.fullDuplexCall(new ClientResponseObserver&lt;ReqT, RespT&gt;() {
   * <p>Only the methods {@link ClientCallStreamObserver#setOnReadyHandler(Runnable)} and
 * You may obtain a copy of the License at
 * you may not use this file except in compliance with the License.
  /**
 * See the License for the specific language governing permissions and
 *
   * {@link ClientCallStreamObserver} for the outbound stream. This can be used to listen to
 * limitations under the License.
 */
 *     http://www.apache.org/licenses/LICENSE-2.0

   *
