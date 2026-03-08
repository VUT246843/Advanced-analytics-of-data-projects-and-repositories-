 * distributed under the License is distributed on an "AS IS" BASIS,
      this.serverSecurityPolicy = checkNotNull(serverSecurityPolicy, "serverSecurityPolicy");
     * <p>Optional, {@link SecurityPolicies#serverInternalOnly()} is the default.
      return this;
@ThreadSafe
    }
    hostServiceBinder = new LeakSafeOneWayBinder(this);
import io.grpc.internal.GrpcUtil;
    this.serverPolicyChecker = BinderInternal.createPolicyChecker(builder.serverSecurityPolicy);
    ServerSecurityPolicy serverSecurityPolicy = SecurityPolicies.serverInternalOnly();
  @Override
                  .set(Grpc.TRANSPORT_ATTR_LOCAL_ADDR, listenAddress)
  public IBinder getHostBinder() {
import javax.annotation.Nullable;
     */
    public boolean handleTransaction(int code, Parcel parcel) {
      return this;
                  .set(BinderTransport.REMOTE_UID, callingUid)
  public InternalInstrumented<SocketStats> getListenSocketStats() {
 * A gRPC InternalServer which accepts connections via a host AndroidService.
  /** Fluent builder of {@link BinderServer} instances. */
                  .set(BinderTransport.INBOUND_PARCELABLE_POLICY, inboundParcelablePolicy);
  @GuardedBy("this")
    return null;
public final class BinderServer implements InternalServer, LeakSafeOneWayBinder.TransactionHandler {
  @GuardedBy("this")

    }
package io.grpc.binder.internal;
    if (code == BinderTransport.SETUP_TRANSPORT) {
                  .set(Grpc.TRANSPORT_ATTR_REMOTE_ADDR, new BoundClientAddress(callingUid))
              BinderServerTransport.create(
import com.google.errorprone.annotations.concurrent.GuardedBy;
import io.grpc.binder.ServerSecurityPolicy;
 * <p>Multiple incoming connections transports may be active at a time.
  @Override
  private Executor executor;
import java.util.logging.Level;
  private boolean shutdown;
        ImmutableList.copyOf(checkNotNull(builder.streamTracerFactories, "streamTracerFactories"));

import java.util.List;
     * <p>Required.
     * <p>Required.
      this.listenAddress = listenAddress;
          try (ParcelHolder goAwayReply = ParcelHolder.obtain()) {
      this.streamTracerFactories = streamTracerFactories;
    }
import io.grpc.internal.ServerListener;
import io.grpc.binder.AndroidComponentAddress;
      }
     */
  static final class GoAwayHandler implements LeakSafeOneWayBinder.TransactionHandler {
            callbackBinder.transact(SHUTDOWN_TRANSPORT, goAwayReply.get(), null, FLAG_ONEWAY);

     * Sets the {@link ServerSecurityPolicy} to be used for built servers.
            logger.log(Level.WARNING, "Couldn't reply to post-shutdown() SETUP_TRANSPORT.", re);
  @Override
  }
import javax.annotation.concurrent.ThreadSafe;
      executorService = executorServicePool.returnObject(executorService);
    }

    listener = new ActiveTransportTracker(serverListener, this::onTerminated);
        if (callbackBinder != null) {
      return this;

  private final ImmutableList<ServerStreamTracer.Factory> streamTracerFactories;
    public BinderServer build() {
import static io.grpc.binder.internal.BinderTransport.SHUTDOWN_TRANSPORT;
    executor = executorPool.getObject();
      shutdown = true;
    public Builder setInboundParcelablePolicy(InboundParcelablePolicy inboundParcelablePolicy) {
    @Nullable List<? extends ServerStreamTracer.Factory> streamTracerFactories;
 * See the License for the specific language governing permissions and
              checkNotNull(executor, "Not started?"));
     * Sets the "listen" address for this server.
          checkNotNull(inboundParcelablePolicy, "inboundParcelablePolicy");
              callingUid,
        List<? extends ServerStreamTracer.Factory> streamTracerFactories) {
     */

    public Builder setListenAddress(AndroidComponentAddress listenAddress) {
  public synchronized boolean handleTransaction(int code, Parcel parcel) {
     */

  private BinderServer(Builder builder) {
  public List<? extends SocketAddress> getListenSocketAddresses() {
      this.executorServicePool = checkNotNull(executorServicePool, "executorServicePool");
     */
 * https://github.com/grpc/proposal/blob/master/L73-java-binderchannel/wireformat.md

import java.net.SocketAddress;
  @Override

          } catch (RemoteException re) {
  public synchronized void shutdown() {
  @Override
    /**

  }
 * You may obtain a copy of the License at
import java.io.IOException;
     * Sets the executor to be used for calling into the application.
    }
import io.grpc.internal.SharedResourcePool;

              Attributes.newBuilder()
    /**
    }
  private synchronized void onTerminated() {
  private final InboundParcelablePolicy inboundParcelablePolicy;

      return this;
  private final ObjectPool<? extends Executor> executorPool;
  private final AndroidComponentAddress listenAddress;
          BinderServerTransport transport =
    this.inboundParcelablePolicy = builder.inboundParcelablePolicy;
      return false;
     *
     * <p>Optional. A process-wide default executor will be used if unset.
    return "BinderServer[" + listenAddress + "]";
    @Nullable ObjectPool<? extends Executor> executorPool;
 * <p><b>IMPORTANT</b>: This implementation must comply with this published wire format.
  }

      if (shutdown) {
import android.os.RemoteException;
     * <p>This is somewhat of a grpc-java formality. Binder servers don't really listen, rather,
    @Nullable AndroidComponentAddress listenAddress;
import io.grpc.Attributes;
          transport.start(listener.transportCreated(transport));

 *
    executorService = executorServicePool.getObject();
import io.grpc.binder.BinderInternal;
import static com.google.common.base.Preconditions.checkNotNull;
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      // If the client-provided version is more recent, we accept the connection,
 * Unless required by applicable law or agreed to in writing, software
      int version = parcel.readInt();
     *
    /**

  }
                  executorServicePool,
  }
    }
import io.grpc.InternalInstrumented;
      // TODO(jdcormie): Shouldn't this happen in onTerminated()? Is this even used anywhere?
  @Nullable // Before start() and after termination.
      return new BinderServer(this);
  }
    return false;
        IBinder callbackBinder = parcel.readStrongBinder();
    /**

    }
      // but specify the older version which we support.
}
import android.os.Parcel;
      return this;
                  .set(BinderTransport.SERVER_AUTHORITY, listenAddress.getAuthority())
import java.util.concurrent.Executor;

    public Builder setExecutorPool(ObjectPool<? extends Executor> executorPool) {
  }
          // Create a new transport and let our listener know about it.
                  streamTracerFactories,
import com.google.common.collect.ImmutableList;
 * you may not use this file except in compliance with the License.
  }
/*
      return this;
     * <p>Required.

import io.grpc.internal.InternalServer;
        return GoAwayHandler.INSTANCE.handleTransaction(code, parcel);
    }

 * Licensed under the Apache License, Version 2.0 (the "License");
 */
      hostServiceBinder.setHandler(GoAwayHandler.INSTANCE);
          return true;
    this.executorPool = checkNotNull(builder.executorPool);
 *
  @Nullable
            goAwayReply.get().writeInt(0);

     *
    static final GoAwayHandler INSTANCE = new GoAwayHandler();
    public Builder setStreamTracerFactories(
        int version = parcel.readInt();
    this.streamTracerFactories =
    this.executorServicePool = builder.executorServicePool;
    public Builder setExecutorServicePool(
    /**
          int callingUid = Binder.getCallingUid();
              serverPolicyChecker,
  public synchronized void start(ServerListener serverListener) throws IOException {
        }
import io.grpc.InternalChannelz.SocketStats;
          }
    return null;
 * Copyright 2020 The gRPC Authors
  }
    this.listenAddress = checkNotNull(builder.listenAddress);
import android.os.IBinder;
  @Override
                  callbackBinder);
        if (version >= BinderTransport.EARLIEST_SUPPORTED_WIRE_FORMAT_VERSION) {
    }
    InboundParcelablePolicy inboundParcelablePolicy = InboundParcelablePolicy.DEFAULT;
/**
  public List<InternalInstrumented<SocketStats>> getListenSocketStatsList() {
      }
    return listenAddress;
      // Break the connection to the binder. We'll receive no more transactions.
     *
  private ServerListener listener;

import java.util.concurrent.ScheduledExecutorService;

import static android.os.IBinder.FLAG_ONEWAY;
        SharedResourcePool.forResource(GrpcUtil.TIMER_SERVICE);

        // ourself as TransactionHandler in #shutdown(). So we must check for shutdown again here.
import io.grpc.Grpc;

                  OneWayBinderProxy.IDENTITY_DECORATOR,
  private final ObjectPool<ScheduledExecutorService> executorServicePool;
  public static class Builder {
     * Sets the source for {@link ServerStreamTracer}s that will be installed on all new streams.
     * <p>Optional, {@link InboundParcelablePolicy#DEFAULT} is the default.
  @Override
    public Builder setServerSecurityPolicy(ServerSecurityPolicy serverSecurityPolicy) {
  }
    @Override
  @GuardedBy("this")
    executor = executorPool.returnObject(executor);
  private final BinderTransportSecurity.ServerPolicyChecker serverPolicyChecker;


     */
            // Send empty flags to avoid a memory leak linked to empty parcels (b/207778694).
import io.grpc.ServerStreamTracer;

      listener.serverShutdown();
      this.executorPool = executorPool;
import io.grpc.internal.ObjectPool;
import java.util.logging.Logger;
      if (code == BinderTransport.SETUP_TRANSPORT) {
import android.os.Binder;
          IBinder callbackBinder = parcel.readStrongBinder();
 *
  @Override
        ObjectPool<ScheduledExecutorService> executorServicePool) {
        // An incoming SETUP_TRANSPORT transaction may have already been in-flight when we removed
  @GuardedBy("this")
                  attrsBuilder.build(),
 * limitations under the License.
      this.inboundParcelablePolicy =
import io.grpc.binder.SecurityPolicies;
     *
 */

  private final LeakSafeOneWayBinder hostServiceBinder;
  /** Return the binder we're listening on. */
 *     http://www.apache.org/licenses/LICENSE-2.0

    return ImmutableList.of(listenAddress);
  public String toString() {
  }
     * Sets the executor to be used for scheduling channel timers.
  public SocketAddress getListenSocketAddress() {
    return hostServiceBinder;
     * Android creates and destroys them according to client needs.

  }
  private static final Logger logger = Logger.getLogger(BinderServer.class.getName());
              attrsBuilder,
 *
          BinderTransportSecurity.attachAuthAttrs(
    if (!shutdown) {

      if (version >= BinderTransport.EARLIEST_SUPPORTED_WIRE_FORMAT_VERSION) {

 *
  private ScheduledExecutorService executorService;
    /**
     *
        }
      }
          Attributes.Builder attrsBuilder =
    ObjectPool<ScheduledExecutorService> executorServicePool =
     *
import io.grpc.binder.InboundParcelablePolicy;
     * Sets the {@link InboundParcelablePolicy} to be used for built servers.
