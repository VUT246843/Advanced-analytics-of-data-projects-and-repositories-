  }
    this.listener = serverListener;
import io.grpc.internal.ServerTransportListener;


  public void shutdown() {
    }
    this.maxInboundMetadataSize = builder.maxInboundMetadataSize;
  }
    return listener.transportCreated(transport);
      return ((AnonymousInProcessSocketAddress) addr).getServer();
   * Only used to make sure the scheduler has at least one reference. Since child transports can

  @Override
 * limitations under the License.
  }
  }
  }
  @Override

  private final int maxInboundMetadataSize;

  public String toString() {
    registerInstance();

    return schedulerPool;
    return listenAddress;
  static InProcessServer findServer(SocketAddress addr) {
  private void unregisterInstance() {

      listener.serverShutdown();
  @Override
   * outlive this server, they must get their own reference.
}
   */
  @Override
    return null;

import java.util.concurrent.ScheduledExecutorService;


 *
  private void registerInstance() throws IOException {
    return maxInboundMetadataSize;
      if (registry.putIfAbsent(name, this) != null) {


  private final ObjectPool<ScheduledExecutorService> schedulerPool;
  public List<? extends SocketAddress> getListenSocketAddresses() {
      String name = ((InProcessSocketAddress) listenAddress).getName();
import io.grpc.internal.InternalServer;
  List<ServerStreamTracer.Factory> getStreamTracerFactories() {

import javax.annotation.concurrent.ThreadSafe;
        throw new AssertionError();
    this.scheduler = schedulerPool.getObject();
    // Must be last, as channels can start connecting after this point.
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
    }
import java.util.concurrent.ConcurrentHashMap;
      return null;
    this.schedulerPool = builder.schedulerPool;
    if (listenAddress instanceof AnonymousInProcessSocketAddress) {
      shutdown = true;
  }
  public InternalInstrumented<SocketStats> getListenSocketStats() {

  int getMaxInboundMetadataSize() {

  }

    if (shutdown) {
    }
import java.util.List;
  }
      List<? extends ServerStreamTracer.Factory> streamTracerFactories) {
      String name = ((InProcessSocketAddress) listenAddress).getName();
    } else if (addr instanceof InProcessSocketAddress) {
  public List<InternalInstrumented<SocketStats>> getListenSocketStatsList() {
/*
      }
 * you may not use this file except in compliance with the License.
  public SocketAddress getListenSocketAddress() {
      throw new AssertionError();
    if (listenAddress instanceof AnonymousInProcessSocketAddress) {
    synchronized (this) {
  InProcessServer(
  /** Defaults to be a SharedResourcePool. */
  private boolean shutdown;
  }
 * Unless required by applicable law or agreed to in writing, software
        throw new IOException("name already registered: " + name);
      }
  ObjectPool<ScheduledExecutorService> getScheduledExecutorServicePool() {
        Collections.unmodifiableList(checkNotNull(streamTracerFactories, "streamTracerFactories"));
 *     http://www.apache.org/licenses/LICENSE-2.0
    } else {
  synchronized ServerTransportListener register(InProcessTransport transport) {
    }
import io.grpc.ServerStreamTracer;
      ((AnonymousInProcessSocketAddress) listenAddress).setServer(this);
    } else if (listenAddress instanceof InProcessSocketAddress) {
    scheduler = schedulerPool.returnObject(scheduler);
 *

  }

      return registry.get(((InProcessSocketAddress) addr).getName());
import io.grpc.internal.ServerListener;
  @Override
    return null;

      = new ConcurrentHashMap<>();
import io.grpc.InternalChannelz.SocketStats;
  private final List<ServerStreamTracer.Factory> streamTracerFactories;
import io.grpc.internal.ObjectPool;
  }
  /**
  private static final ConcurrentMap<String, InProcessServer> registry
import java.util.concurrent.ConcurrentMap;
      if (!registry.remove(name, this)) {
    }
  }
      ((AnonymousInProcessSocketAddress) listenAddress).clearServer(this);
  private ServerListener listener;
  }
 */

import java.net.SocketAddress;
  public void start(ServerListener serverListener) throws IOException {
      throw new AssertionError();
    return Collections.singletonList(getListenSocketAddress());
@ThreadSafe
 * You may obtain a copy of the License at
    unregisterInstance();
    return null;
      InProcessServerBuilder builder,
    } else if (listenAddress instanceof InProcessSocketAddress) {
package io.grpc.inprocess;
import java.io.IOException;
  private ScheduledExecutorService scheduler;
  private final SocketAddress listenAddress;
final class InProcessServer implements InternalServer {
import static com.google.common.base.Preconditions.checkNotNull;
import com.google.common.base.MoreObjects;
 * Copyright 2015 The gRPC Authors
    if (addr instanceof AnonymousInProcessSocketAddress) {
 * distributed under the License is distributed on an "AS IS" BASIS,
    this.streamTracerFactories =
 *
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.util.Collections;
  @Override
    } else {
    return MoreObjects.toStringHelper(this).add("listenAddress", listenAddress).toString();
  }
    return streamTracerFactories;
 * See the License for the specific language governing permissions and
import io.grpc.InternalInstrumented;
    this.listenAddress = builder.listenAddress;
