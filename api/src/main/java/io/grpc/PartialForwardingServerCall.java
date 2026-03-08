
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/11021")
  }


/*
 *
    delegate().sendHeaders(headers);
  @Override
   */
 * you may not use this file except in compliance with the License.
    return delegate().getAuthority();
    delegate().request(numMessages);

  @Override
 */
  }
    return delegate().isCancelled();

    return delegate().isReady();
 * You may obtain a copy of the License at
abstract class PartialForwardingServerCall<ReqT, RespT> extends ServerCall<ReqT, RespT> {
  public void setOnReadyThreshold(int numBytes) {
  @Override
 *
  public boolean isCancelled() {
 * may have a different sendMessage() message type.
  @Override
 * limitations under the License.
    delegate().setMessageCompression(enabled);
import com.google.common.base.MoreObjects;
 * See the License for the specific language governing permissions and
  @Override

  }
  public String getAuthority() {
  public void setCompression(String compressor) {
  public boolean isReady() {

 * distributed under the License is distributed on an "AS IS" BASIS,
  }


 * Unless required by applicable law or agreed to in writing, software
  }
  }
  public void request(int numMessages) {
   * Returns the delegated {@code ServerCall}.
  public void sendHeaders(Metadata headers) {
  public String toString() {
 *     http://www.apache.org/licenses/LICENSE-2.0

    delegate().setOnReadyThreshold(numBytes);
  protected abstract ServerCall<?, ?> delegate();
  }
  @Override
    return delegate().getAttributes();
package io.grpc;
  public Attributes getAttributes() {
 * Copyright 2015 The gRPC Authors
    delegate().close(status, trailers);

    return MoreObjects.toStringHelper(this).add("delegate", delegate()).toString();
  }
 */
    delegate().setCompression(compressor);
  public void close(Status status, Metadata trailers) {

  @Override
 * A {@link ServerCall} which forwards all of it's methods to another {@link ServerCall} which
  @Override
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/4692")
  }
  public SecurityLevel getSecurityLevel() {
}

  @Override

  @Override
  
  }
  @Override
  }
    return delegate().getSecurityLevel();
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1779")
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/1704")
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Override
  public void setMessageCompression(boolean enabled) {
/**
  /**
 *
  }
