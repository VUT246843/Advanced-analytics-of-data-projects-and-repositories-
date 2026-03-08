    return actualListenAddress;
import io.grpc.internal.ServerListener;
import io.grpc.internal.ObjectPool;
    this.listener = Preconditions.checkNotNull(listener, "listener");
    this.transportExecutorPool =
  @Override
          .add("socket", socket)


    try {
          /*remote=*/ null,
  private static final Logger log = Logger.getLogger(OkHttpServer.class.getName());
    this.actualListenAddress = serverSocket.getLocalSocketAddress();
    }
        }

    public String toString() {
    @Override

      OkHttpServerBuilder builder,
          /*data=*/ null,
 *     http://www.apache.org/licenses/LICENSE-2.0
    this.scheduledExecutorService = scheduledExecutorServicePool.getObject();
          /*security=*/ null));
  private final OkHttpServerTransport.Config transportConfig;
    return Collections.singletonList(getListenSocketStats());
import java.util.logging.Logger;

  private final ObjectPool<Executor> transportExecutorPool;

  private ServerListener listener;
    this.listenInstrumented = new ListenSocket(serverSocket);
  private boolean shutdown;
          if (shutdown) {
 * Copyright 2022 The gRPC Authors
      InternalChannelz channelz) {
import io.grpc.InternalInstrumented;
          socket = serverSocket.accept();
  @Override
  @Override
        try {
  private InternalInstrumented<InternalChannelz.SocketStats> listenInstrumented;
import com.google.common.base.Preconditions;
  public InternalInstrumented<InternalChannelz.SocketStats> getListenSocketStats() {
  private final SocketAddress originalListenAddress;
    listener.serverShutdown();
  public List<InternalInstrumented<InternalChannelz.SocketStats>> getListenSocketStatsList() {
    shutdown = true;
      log.log(Level.SEVERE, "Accept loop failed", t);
import java.net.Socket;

    @Override

import com.google.common.base.MoreObjects;
    return listenInstrumented;
  }
    this.originalListenAddress = Preconditions.checkNotNull(builder.listenAddress, "listenAddress");
          new InternalChannelz.SocketOptions.Builder().build(),
        Preconditions.checkNotNull(
    public ListenableFuture<InternalChannelz.SocketStats> getStats() {
          .add("logId", id.getId())
}
        Preconditions.checkNotNull(builder.transportExecutorPool, "transportExecutorPool");
          throw ex;
import java.util.logging.Level;
    this.transportExecutor = transportExecutorPool.getObject();
 * You may obtain a copy of the License at
import java.util.List;
  public OkHttpServer(
      log.log(Level.WARNING, "Failed closing server socket", serverSocket);
 *
      return;

    } catch (IOException ex) {
            builder.scheduledExecutorServicePool, "scheduledExecutorServicePool");
    @Override
import java.util.concurrent.ScheduledExecutorService;
    transportExecutor.execute(this::acceptConnections);
      return id;
  }


    // Keep reference alive to avoid frequent re-creation by server transports
  }
 * See the License for the specific language governing permissions and
    scheduledExecutorService = scheduledExecutorServicePool.returnObject(scheduledExecutorService);
import com.google.common.util.concurrent.ListenableFuture;
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
    } catch (Throwable t) {

 */
  @Override
import io.grpc.InternalChannelz;
import java.util.Collections;
    this.socketFactory = Preconditions.checkNotNull(builder.socketFactory, "socketFactory");
    }
final class OkHttpServer implements InternalServer {
    try {
  private void acceptConnections() {
  private static final class ListenSocket
    }
 * limitations under the License.
    }
  public List<? extends SocketAddress> getListenSocketAddresses() {
import com.google.common.util.concurrent.Futures;
import io.grpc.InternalLogId;
      return;
      List<? extends ServerStreamTracer.Factory> streamTracerFactories,
    } catch (IOException t) {
    private final ServerSocket socket;
          }
/*
  private final ServerSocketFactory socketFactory;
      this.socket = socket;
        Socket socket;
  }
    }
 * you may not use this file except in compliance with the License.
  private Executor transportExecutor;
package io.grpc.okhttp;
    public ListenSocket(ServerSocket socket) {
    public InternalLogId getLogId() {
  }

    channelz.removeListenSocket(this.listenInstrumented);
    try {


  public void shutdown() {

 * Unless required by applicable law or agreed to in writing, software
import java.net.ServerSocket;
    this.transportConfig = new OkHttpServerTransport.Config(builder, streamTracerFactories);
import io.grpc.internal.InternalServer;
    private final InternalLogId id;
 * distributed under the License is distributed on an "AS IS" BASIS,
    this.serverSocket = serverSocket;
  }
      serverSocket.bind(originalListenAddress);
      this.id = InternalLogId.allocate(getClass(), String.valueOf(socket.getLocalSocketAddress()));
  public SocketAddress getListenSocketAddress() {

        transport.start(listener.transportCreated(transport));
      serverSocket.close();
      throw t;
import java.io.IOException;
 *
import java.net.SocketAddress;
    this.channelz = Preconditions.checkNotNull(channelz, "channelz");
 *
import java.util.concurrent.Executor;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override
  private ServerSocket serverSocket;
    }
  private final ObjectPool<ScheduledExecutorService> scheduledExecutorServicePool;
  private SocketAddress actualListenAddress;
import javax.net.ServerSocketFactory;
    if (shutdown) {
      return Futures.immediateFuture(new InternalChannelz.SocketStats(

    channelz.addListenSocket(this.listenInstrumented);
      while (true) {
  private ScheduledExecutorService scheduledExecutorService;
    this.scheduledExecutorServicePool =
      return MoreObjects.toStringHelper(this)
        } catch (IOException ex) {
    }
  private final InternalChannelz channelz;
    transportExecutor = transportExecutorPool.returnObject(transportExecutor);
    if (serverSocket == null) {
  }
    return Collections.singletonList(getListenSocketAddress());
    ServerSocket serverSocket = socketFactory.createServerSocket();
      implements InternalInstrumented<InternalChannelz.SocketStats> {
          socket.getLocalSocketAddress(),
  public void start(ServerListener listener) throws IOException {
import io.grpc.ServerStreamTracer;

      serverSocket.close();
            break;
  }
  @Override
          .toString();
        OkHttpServerTransport transport = new OkHttpServerTransport(transportConfig, socket);
      }
    }
    }
