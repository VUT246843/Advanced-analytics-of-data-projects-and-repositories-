  synchronized void clearServer(InProcessServer server) {
 *     http://www.apache.org/licenses/LICENSE-2.0
import static com.google.common.base.Preconditions.checkState;
  @Nullable
/**

 * You may obtain a copy of the License at
 *
    return server;

  }
  @SuppressWarnings("serial")
    if (this.server != null) {
 */
import javax.annotation.Nullable;
  public AnonymousInProcessSocketAddress() { }
  @GuardedBy("this")
}

  }
 * Copyright 2021 The gRPC Authors
import io.grpc.ExperimentalApi;
 * Licensed under the Apache License, Version 2.0 (the "License");
  private void writeObject(ObjectOutputStream out) throws IOException {
  }
    this.server = server;
    throw new NotSerializableException("AnonymousInProcessSocketAddress is not serializable");


  private static final long serialVersionUID = -8567592561863414695L;
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/8626")
  }
import com.google.errorprone.annotations.concurrent.GuardedBy;
 * See the License for the specific language governing permissions and
import java.io.NotSerializableException;

      throw new IOException("Server instance already registered");
 * limitations under the License.
import java.io.ObjectOutputStream;
  /** Creates a new AnonymousInProcessSocketAddress. */
  @Nullable
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  synchronized InProcessServer getServer() {
import java.io.IOException;
    this.server = null;
 * Unless required by applicable law or agreed to in writing, software
 */
 * a server which can only be referenced via this address instance.
  private InProcessServer server;

  synchronized void setServer(InProcessServer server) throws IOException {
 * Custom SocketAddress class for {@link InProcessTransport}, for 
public final class AnonymousInProcessSocketAddress extends SocketAddress {
import java.net.SocketAddress;

 *
package io.grpc.inprocess;
    checkState(this.server == server);


/*
 * you may not use this file except in compliance with the License.
    }
