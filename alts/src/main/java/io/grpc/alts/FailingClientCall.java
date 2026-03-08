  @Override
  public void sendMessage(ReqT message) {}
 *


  @Override
  public void cancel(String message, Throwable cause) {}
  public void start(ClientCall.Listener<RespT> listener, Metadata headers) {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override
/*
    listener.onClose(error, new Metadata());
 *     http://www.apache.org/licenses/LICENSE-2.0

  @Override
import io.grpc.ClientCall;
  private final Status error;
import io.grpc.Metadata;
 * limitations under the License.

 * See the License for the specific language governing permissions and
    this.error = error;

 *
  public void request(int numMessages) {}
 */
  }



 * Unless required by applicable law or agreed to in writing, software
  public FailingClientCall(Status error) {
final class FailingClientCall<ReqT, RespT> extends ClientCall<ReqT, RespT> {
 * you may not use this file except in compliance with the License.
  }
 * You may obtain a copy of the License at

 * Copyright 2018 The gRPC Authors
  public void halfClose() {}

package io.grpc.alts;
/** An implementation of {@link ClientCall} that fails when started. */
}
import io.grpc.Status;
