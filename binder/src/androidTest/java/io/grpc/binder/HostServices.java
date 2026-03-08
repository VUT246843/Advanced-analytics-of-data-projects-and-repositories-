    for (Class<?> cls : hostServiceClasses) {
  public abstract static class ServiceParams {
      checkState(activeServices.isEmpty());
      super.onCreate();
  @AutoValue
   */
import java.util.concurrent.CountDownLatch;
 *
    // NOTE: Even though we have a context object, we intentionally don't use a "local",
          }
import javax.annotation.Nullable;
import android.content.Intent;

  @GuardedBy("HostServices.class")
 * <p>Currently only supports two servers at a time. If more are required, define a new class, add
import android.os.Binder;
          return binderSupplier.get();

        checkState(serviceParams.containsKey(cls));
      this.executor = executor;
import java.util.HashMap;
          binderSupplier = params.rawBinderSupplier();
    throw new AssertionError("This test helper only supports two services at a time.");
  /** Wraps an IBinder to send incoming transactions to a different thread. */
/**
import android.app.Service;
  }
      if (!serviceAddresses.containsKey(cls)) {
          () -> {
   * services).
            try {


import java.io.IOException;
        HostService1.class, HostService2.class,
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
import com.google.common.base.Supplier;
 * See the License for the specific language governing permissions and
 * Copyright 2020 The gRPC Authors
    public final IBinder onBind(Intent intent) {
  @Nullable
            throw new AssertionError("Insufficient params for host service");
      }
    if (latch != null) {
  public static synchronized AndroidComponentAddress allocateService(Context appContext) {
      super.onDestroy();
 * A test helper class for creating android services to host gRPC servers.
    }
import java.util.Map;
        serviceAddresses.remove(getClass());
            throw new AssertionError("Failed to start server", ioe);
   * ensure the next test is able to use this class again (since Android itself is in control of the
      // annotation.
    @Nullable private Server server;
  private static final Map<Class<?>, ServiceParams> serviceParams = new HashMap<>();
      return new AutoValue_HostServices_ServiceParams.Builder();
      synchronized (HostServices.class) {
import android.os.RemoteException;

      checkState(serviceAddresses.isEmpty());

          });
  private static class ProxyBinder extends Binder {
      if (!latch.await(10, SECONDS)) {
 */
        }
    }

    @Override
import android.os.Parcel;
      }
      return true;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * Configure an allocated hosting service.

    protected boolean onTransact(int code, Parcel parcel, Parcel reply, int flags) {
            } catch (RemoteException re) {
  /**
    public abstract Builder toBuilder();
import static java.util.concurrent.TimeUnit.SECONDS;
  @GuardedBy("HostServices.class")
      // Calling super here is a little weird (it returns null), but there's a @CallSuper
        checkState(!serviceParams.containsKey(cls));
 *
          }
        throw new AssertionError("Failed to shut down services");
  private static final Map<Class<?>, AndroidComponentAddress> serviceAddresses = new HashMap<>();


    }
    }
        serviceParams.remove(getClass());
        latch = new CountDownLatch(activeServices.size());
 *
import static com.google.common.base.Preconditions.checkState;
    }

import android.os.IBinder;
      }
    @Nullable private Supplier<IBinder> binderSupplier;
  /** An Android Service to host each gRPC server. */
    @Override
      serviceShutdownLatch = null;

          server.shutdown();
 *
  public static final class HostService1 extends HostService {}
        return;
/*
      }
    private final IBinder delegate;
    // and that would limit the effectiveness of tests.

      synchronized (HostServices.class) {
    @Nullable private ServiceParams params;
   * @param androidComponentAddress The address of the service.
        } else {
    @Override
  public static synchronized void configureService(
      };
        HostService removed = activeServices.remove(getClass());
  /**


  }
        if (server != null) {
    abstract Supplier<IBinder> rawBinderSupplier();
      synchronized (HostServices.class) {
 * Unless required by applicable law or agreed to in writing, software
 * you may not use this file except in compliance with the License.

        checkState(removed == this);
      /**
    abstract Executor transactionExecutor();
  private static final Logger logger = Logger.getLogger(HostServices.class.getName());
            server.start();

package io.grpc.binder;
   *
        }
        AndroidComponentAddress address = hostServiceAddress(appContext, cls);
  public interface ServerFactory {

        checkState(!activeServices.containsKey(cls));
    public final void onCreate() {
        }
import java.util.concurrent.Executor;

    synchronized (HostServices.class) {
   * @return The AndroidComponentAddress of the service.
    @Override
import android.content.Context;

          server = factory.createServer(this, receiver);

    }
    // address, since doing so would mark the address with our UID for security purposes,
      serviceAddresses.clear();
  private static final Class<?>[] hostServiceClasses =
    abstract ServerFactory serverFactory();
  }
        if (serviceShutdownLatch != null) {
    @Nullable
    throw new AssertionError("Unable to find service for address " + androidComponentAddress);
        serviceAddresses.put(cls, address);
            }
    public final void onDestroy() {
    CountDownLatch latch = null;
          try {
}
          return new ProxyBinder(binderSupplier.get(), executor);
          binderSupplier = () -> receiver.get();
 * it to the manifest, and the hostServiceClasses array.

 * distributed under the License is distributed on an "AS IS" BASIS,

      Class<?> cls = getClass();
import androidx.lifecycle.LifecycleService;
      executor.execute(
    public static Builder builder() {
        activeServices.put(cls, this);
  }
    return ServiceParams.builder();
      public abstract ServiceParams build();
      checkState(serviceParams.isEmpty());

 */
   */

    ProxyBinder(IBinder delegate, Executor executor) {
  /** Create the address for a host-service. */
 * You may obtain a copy of the License at
    @Nullable
    private final Executor executor;
   * @param params The parameters used to build the service.
  /**

        if (factory != null) {
       * be used to simulate delayed, re-ordered, or dropped packets.
  /** The first concrete host service */
  }
import io.grpc.Server;
      }

      new Class<?>[] {
        Executor executor = params.transactionExecutor();
    return AndroidComponentAddress.forRemoteComponent(appContext.getPackageName(), cls.getName());
              logger.log(Level.WARNING, "Exception in proxybinder", re);
      public abstract Builder setServerFactory(ServerFactory serverFactory);
   */
    }

    }
        params = serviceParams.get(cls);
    public abstract static class Builder {
        ServerFactory factory = params.serverFactory();
  private static final Map<Class<?>, HostService> activeServices = new HashMap<>();
    }

import com.google.auto.value.AutoValue;
import java.util.logging.Level;
import java.util.logging.Logger;
      if (serviceAddresses.get(cls).equals(androidComponentAddress)) {
    Server createServer(Service service, IBinderReceiver receiver);
        serviceShutdownLatch = latch;
          IBinderReceiver receiver = new IBinderReceiver();


    // Using this API forces us to rely on Binder.getCallingUid.
  private abstract static class HostService extends LifecycleService {
  /** Create a new {@link ServiceParams} builder. */
       * If set, this executor will be used to pass any inbound transactions to the server. This can
          if (binderSupplier == null) {
      }
        if (executor != null) {
          server = null;
  @GuardedBy("HostServices.class")


          } catch (IOException ioe) {

      AndroidComponentAddress androidComponentAddress, ServiceParams params) {

    }
        return address;
  }
public final class HostServices {
  private static CountDownLatch serviceShutdownLatch;
   * Allocate a new host service.
      public abstract Builder setTransactionExecutor(Executor transactionExecutor);
        } else {
    synchronized (HostServices.class) {
  private static AndroidComponentAddress hostServiceAddress(Context appContext, Class<?> cls) {
  public static void awaitServiceShutdown() throws InterruptedException {
        }
      super.onBind(intent);
       */
   * @param appContext The application context.
      public abstract Builder setRawBinderSupplier(Supplier<IBinder> binderSupplier);
  public static ServiceParams.Builder serviceParamsBuilder() {
    }
import com.google.errorprone.annotations.concurrent.GuardedBy;
  }
      serviceParams.clear();
      }
              delegate.transact(code, parcel, reply, flags);
  }

  }
      if (serviceShutdownLatch == null && !activeServices.isEmpty()) {
        serviceParams.put(cls, params);
    @Nullable
          serviceShutdownLatch.countDown();
  @GuardedBy("HostServices.class")
    @AutoValue.Builder
  /** The second concrete host service */
    for (Class<?> cls : hostServiceClasses) {
  private HostServices() {}
      this.delegate = delegate;
 * limitations under the License.
   *
  public static final class HostService2 extends HostService {}
   * Wait for all services to shutdown. This should be called from a test's tearDown method, to
