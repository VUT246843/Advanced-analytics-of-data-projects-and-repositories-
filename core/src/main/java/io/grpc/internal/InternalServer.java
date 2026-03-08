import java.util.List;

   *
  /**
import javax.annotation.concurrent.ThreadSafe;

 * distributed under the License is distributed on an "AS IS" BASIS,
   * able to service any connections created after returning.
 */
 * You may obtain a copy of the License at
 *
 */
  /**

  @Nullable List<InternalInstrumented<SocketStats>> getListenSocketStatsList();
 * This would commonly encapsulate a bound socket that {@code accept()}s new connections.
   * asynchronously.
  @Nullable InternalInstrumented<SocketStats> getListenSocketStats();
   * interrupted, this method will not wait for the close to complete, but it will happen

 * See the License for the specific language governing permissions and
   * @param listener non-{@code null} listener of server events
   * Returns a list of listen socket stats of this server. May return {@code null}.
   */
 * Copyright 2015 The gRPC Authors
 *
/**
   * method may only be called once.  Blocks until the listening socket(s) have been closed.  If

 * you may not use this file except in compliance with the License.
 *
package io.grpc.internal;
import io.grpc.InternalChannelz.SocketStats;
   */
  /**
public interface InternalServer {
 * limitations under the License.
  List<? extends SocketAddress> getListenSocketAddresses();
  SocketAddress getListenSocketAddress();
   * will not be created (once {@link ServerListener#serverShutdown()} callback is called). This
   * Returns the first listening socket address.  May change after {@link #start(ServerListener)} is
 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
import java.net.SocketAddress;
   */
 * An object that accepts new incoming connections on one or more listening socket addresses.
  /**
   * returns. The method only returns after it has done the equivalent of bind()ing, so it will be
   * called.
   * Initiates an orderly shutdown of the server. Existing transports continue, but new transports
 * Licensed under the Apache License, Version 2.0 (the "License");

   */
   * Returns the first listen socket stats of this server. May return {@code null}.

  void shutdown();
  /**
}
   * @throws IOException if unable to bind
   * Starts transport. Implementations must not call {@code listener} until after {@code start()}
  void start(ServerListener listener) throws IOException;
 * Unless required by applicable law or agreed to in writing, software
@ThreadSafe
   */

   * is called.
import io.grpc.InternalInstrumented;
import javax.annotation.Nullable;
import java.io.IOException;
   */
/*
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Returns a list of listening socket addresses.  May change after {@link #start(ServerListener)}

