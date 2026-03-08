    @GuardedBy("lock")

import io.grpc.internal.SharedResourceHolder;
          refCount = 0;
                  bootstrapInfo, target, metricRecorder, transportCallCredentials);
  }
        refCount--;
          xdsClient.shutdown();
 * See the License for the specific language governing permissions and
  @VisibleForTesting
  SharedXdsClientPoolProvider() {
  public ObjectPool<XdsClient> get(String target) {
  }
        return xdsClient;

                  TimeProvider.SYSTEM_TIME_PROVIDER,
      bootstrapInfo = GrpcBootstrapperImpl.defaultBootstrap();
  private static final ExponentialBackoffPolicy.Provider BACKOFF_POLICY_PROVIDER =
    XdsClient getXdsClientForTest() {
    private final BootstrapInfo bootstrapInfo;
    private final CallCredentials transportCallCredentials;
import java.util.concurrent.ConcurrentHashMap;
          scheduler = SharedResourceHolder.get(GrpcUtil.TIMER_SERVICE);
 *     http://www.apache.org/licenses/LICENSE-2.0
                  scheduler,
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;
 * you may not use this file except in compliance with the License.
      MetricRecorder metricRecorder,
        if (ref == null) {
          log.log(Level.SEVERE, "Negative reference count. File a bug", new Exception());
 *
final class SharedXdsClientPoolProvider implements XdsClientPoolFactory {
 */
      throws XdsInitializationException {
  }

 *
    private ScheduledExecutorService scheduler;
  }

    }
    return ImmutableList.copyOf(targetToXdsClientMap.keySet());
  @Deprecated
  public ImmutableList<String> getTargets() {
                  BACKOFF_POLICY_PROVIDER,
          metricReporter.setXdsClient(xdsClient);
  @Nullable
      }
/**
    @VisibleForTesting
          targetToXdsClientMap.put(target, ref);
        String target,
import io.grpc.xds.internal.security.TlsContextManagerImpl;
      }
 * Unless required by applicable law or agreed to in writing, software
  @Override
    @GuardedBy("lock")
  private final Bootstrapper bootstrapper;
              new XdsClientImpl(
import java.util.logging.Logger;
          metricReporter.close();
  private final Object lock = new Object();
      String target, MetricRecorder metricRecorder, CallCredentials transportCallCredentials)
/*
import javax.annotation.Nullable;
    private final Object lock = new Object();
      this.metricRecorder = checkNotNull(metricRecorder, "metricRecorder");
    this(null);

    }
  }
    public XdsClient getObject() {
          ref =
    } else {
  }
                  MessagePrinter.INSTANCE,
 * The global factory for creating a singleton {@link XdsClient} instance to be used by all gRPC
    return targetToXdsClientMap.get(target);

        BootstrapInfo bootstrapInfo,
    }
          GrpcXdsTransportFactory xdsTransportFactory =
      synchronized (lock) {

  public ObjectPool<XdsClient> getOrCreate(


    }
import java.util.Map;
import io.grpc.xds.client.XdsClient;
          metricReporter = new XdsClientMetricReporterImpl(metricRecorder, target);

}
      CallCredentials transportCallCredentials) {
    return getOrCreate(target, bootstrapInfo, metricRecorder, transportCallCredentials);
 */
  @VisibleForTesting
 * clients in the process.

 *
        return null;
          }
        }
@ThreadSafe
  static SharedXdsClientPoolProvider getDefaultProvider() {
  @Override
                  GrpcUtil.STOPWATCH_SUPPLIER,
    @VisibleForTesting
 * You may obtain a copy of the License at

    BootstrapInfo bootstrapInfo;
    @VisibleForTesting
    }
    private final MetricRecorder metricRecorder;
      synchronized (lock) {
      synchronized (lock) {
import io.grpc.internal.ExponentialBackoffPolicy;
  }
        ref = targetToXdsClientMap.get(target);
          assert false; // We want our tests to fail
 * Copyright 2020 The gRPC Authors
    private final String target; // The target associated with the xDS client.
        refCount++;
import java.util.concurrent.ScheduledExecutorService;
        } else if (refCount < 0) {
        }
    return SharedXdsClientPoolProviderHolder.instance;

    private XdsClientMetricReporterImpl metricReporter;
import com.google.errorprone.annotations.concurrent.GuardedBy;
          xdsClient = null;
      System.getenv("GRPC_LOG_XDS_NODE_ID"));
      String target,

  public ObjectPool<XdsClient> getOrCreate(
  }
          xdsClient =
    @Override
    if (bootstrapper != null) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import static com.google.common.base.Preconditions.checkNotNull;
 * distributed under the License is distributed on an "AS IS" BASIS,
        if (refCount == 0) {
    public XdsClient returnObject(Object object) {
import io.grpc.internal.GrpcUtil;
    @Override
        BootstrapInfo bootstrapInfo, String target, MetricRecorder metricRecorder) {
  public ObjectPool<XdsClient> getOrCreate(
      return target;
    RefCountedXdsClientObjectPool(
import io.grpc.xds.client.Bootstrapper;
              new GrpcXdsTransportFactory(transportCallCredentials);
    public String getTarget() {
import javax.annotation.concurrent.ThreadSafe;
import io.grpc.MetricRecorder;
    RefCountedXdsClientObjectPool(
 * limitations under the License.

    return ref;

    @GuardedBy("lock")
      bootstrapInfo = bootstrapper.bootstrap();
                  xdsTransportFactory,
      this.transportCallCredentials = transportCallCredentials;
  }
    }

  @Nullable
          targetToXdsClientMap.remove(target);
    this.bootstrapper = bootstrapper;

    if (ref == null) {
import io.grpc.CallCredentials;
  private static class SharedXdsClientPoolProviderHolder {
        CallCredentials transportCallCredentials) {
  private static final Logger log = Logger.getLogger(XdsClientImpl.class.getName());
    ObjectPool<XdsClient> ref = targetToXdsClientMap.get(target);
  private static final boolean LOG_XDS_NODE_ID = Boolean.parseBoolean(
    @Nullable
  class RefCountedXdsClientObjectPool implements ObjectPool<XdsClient> {
import com.google.common.collect.ImmutableList;
import io.grpc.internal.ObjectPool;
    }
          metricReporter = null;

import io.grpc.xds.client.XdsClientImpl;
  SharedXdsClientPoolProvider(@Nullable Bootstrapper bootstrapper) {
        if (refCount == 0) {

      this(bootstrapInfo, target, metricRecorder, null);
 * Licensed under the Apache License, Version 2.0 (the "License");
import com.google.common.annotations.VisibleForTesting;
      BootstrapInfo bootstrapInfo,
      String target, BootstrapInfo bootstrapInfo, MetricRecorder metricRecorder) {
      }


          if (LOG_XDS_NODE_ID) {
    private int refCount;
      synchronized (lock) {
import io.grpc.xds.client.XdsInitializationException;
          scheduler = SharedResourceHolder.release(GrpcUtil.TIMER_SERVICE, scheduler);
        }
import java.util.logging.Level;
    private XdsClient xdsClient;
      }
  @ThreadSafe
      new ExponentialBackoffPolicy.Provider();
import io.grpc.internal.TimeProvider;
    return getOrCreate(target, bootstrapInfo, metricRecorder, null);
  @Override
  private final Map<String, ObjectPool<XdsClient>> targetToXdsClientMap = new ConcurrentHashMap<>();
            log.log(Level.INFO, "xDS node ID: {0}", bootstrapInfo.node().getId());
    private static final SharedXdsClientPoolProvider instance = new SharedXdsClientPoolProvider();
    @GuardedBy("lock")
        return xdsClient;
              new RefCountedXdsClientObjectPool(
      this.bootstrapInfo = checkNotNull(bootstrapInfo, "bootstrapInfo");

                  bootstrapInfo,
                  metricReporter);
    }
package io.grpc.xds;
        MetricRecorder metricRecorder,
                  new TlsContextManagerImpl(bootstrapInfo),
      this.target = target;
  }
