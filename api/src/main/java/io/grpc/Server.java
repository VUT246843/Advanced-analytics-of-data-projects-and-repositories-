
   *
   *
  public abstract boolean isShutdown();
   * implementation.
 *
   */
import java.io.IOException;
 * See the License for the specific language governing permissions and
import java.util.concurrent.TimeUnit;
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2222")

   * forceful, the shutdown process is still not instantaneous; {@link #isTerminated()} will likely


   * Bind and start the server.  After this call returns, clients may begin connecting to the
  /**
import java.util.List;
   * @see #shutdown()
   * The list is unmodifiable.
  /**
   * relevant resources released (like TCP connections).

   * Key for accessing the {@link Server} instance inside server RPC {@link Context}. It's
   * @since 1.0.0

 */
   * wait for existing calls to finish.
   * listening socket(s).
   * {@link #awaitTermination()} or {@link #awaitTermination(long, TimeUnit)} needs to be called to
  /**
   *
    return Collections.emptyList();
 * you may not use this file except in compliance with the License.
   * Returns whether the server is terminated. Terminated servers have no running calls and

   */
   * server has released the listening socket(s) and may be reused by another server.
   * Initiates a forceful shutdown in which preexisting and new calls are rejected. Although
 *
   * Initiates an orderly shutdown in which preexisting calls continue but new calls are rejected.
   * another server.
   * @since 1.0.0
  public abstract Server start() throws IOException;
   * <p>Calling this method before {@code start()} will shut down and terminate the server like
   * have some calls being processed.
   */
  public abstract boolean isTerminated();
   * Returns mutable services registered with the server, or an empty list if not supported by the
   * Returns a list of listening sockets for this server.  May be different than the originally
  /**
   * <p>Calling this method before {@code start()} or {@code shutdown()} is permitted and does not
   * implementation.
   * @return whether the server is terminated, as would be done by {@link #isTerminated()}.
   * Returns all services registered with the server, or an empty list if not supported by the
  public abstract Server shutdown();
   * @return {@code this} object
   * <p>Calling this method before {@code start()} will shut down and terminate the server like
   * @since 1.1.0
   * port or the result otherwise does not make sense.  Result is undefined after the server is
   * @since 1.1.0
import javax.annotation.concurrent.ThreadSafe;
 * Licensed under the Apache License, Version 2.0 (the "License");
   * @since 1.0.0
/**

  public List<ServerServiceDefinition> getImmutableServices() {
  }
@ThreadSafe
   * @see #isTerminated()
   * @see #isShutdown()
  public List<? extends SocketAddress> getListenSockets() {
import java.net.SocketAddress;
   */
   * implementation.
  }
    throw new UnsupportedOperationException();
  /**
   */
  /**
   *
    return -1;
   * change its behavior.
   * After this call returns, this server has released the listening socket(s) and may be reused by


   */
/*
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2222")
   * <p>Calling this method before {@code start()} or {@code shutdown()} is permitted and does not

   * Implementations are encouraged to return the same port on each call.
   *
   *
   * @throws IllegalStateException if the server has not yet been started.
   *
   */
  /**
 * You may obtain a copy of the License at
   */
package io.grpc;
   * @since 1.1.0

   * Returns whether the server is shutdown. Shutdown servers reject any new calls, but may still
   * @return {@code this} object
   * @return {@code this} object
   * @throws IllegalStateException if the server has not yet been started.
public abstract class Server {
  }
  /**
   *
  /**
 * Server for listening for and dispatching incoming calls. It is not expected to be implemented by
   * Returns immutable services registered with the server, or an empty list if not supported by the
   *

   * Waits for the server to become terminated.

   * @throws IllegalStateException if already started or shut down
   *
   * @since 1.0.0
   * change its behavior.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      Context.key("io.grpc.Server");
 *     http://www.apache.org/licenses/LICENSE-2.0
   * return {@code false} immediately after this method returns. After this call returns, this
import java.util.Collections;


   * @since 1.0.0
  }
   * @throws IOException if unable to bind
  public abstract boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException;
   * normal, but prevents starting the server in the future.
   *
 * limitations under the License.
  public List<ServerServiceDefinition> getServices() {
   */
 *
  public abstract void awaitTermination() throws InterruptedException;
  public abstract Server shutdownNow();
   * Waits for the server to become terminated, giving up if the timeout is reached.
   */
 * application code or interceptors.

   * unclear to us what users would need. If you think you need to use this, please file an
   */
   *
  public int getPort() {
   *
   */
   * issue for us to discuss a public API.
   *
}
    return Collections.emptyList();
   * @since 1.19.0
  static final Context.Key<Server> SERVER_CONTEXT_KEY =
 */
  }
   * requested sockets (e.g. listening on port '0' may end up listening on a different port).
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/2222")
   * @see #getListenSockets()
  /**
 * Unless required by applicable law or agreed to in writing, software
   * <p>Note that this method will not wait for preexisting calls to finish before returning.
 * distributed under the License is distributed on an "AS IS" BASIS,
  /**
   * terminated.  If there are multiple possible ports, this will return one arbitrarily.
  /**
   *
    return Collections.emptyList();
   *
 * Copyright 2014 The gRPC Authors
   */
   *
   * @since 1.0.0
   * Returns the port number the server is listening on.  This can return -1 if there is no actual
   * normal, but prevents starting the server in the future.
  public List<ServerServiceDefinition> getMutableServices() {
   * @since 1.0.0
  /**
