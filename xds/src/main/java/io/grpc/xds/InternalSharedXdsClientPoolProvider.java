   *     getOrCreate().
   */
/**
  public static void setDefaultProviderBootstrapOverride(Map<String, ?> bootstrap) {
public final class InternalSharedXdsClientPoolProvider {
        .getOrCreate(target, metricRecorder, transportCallCredentials);
  }

   */

    private final ObjectPool<XdsClient> xdsClientPool;
 * you may not use this file except in compliance with the License.

   *
}
    GrpcBootstrapperImpl.setDefaultBootstrapOverride(bootstrap);
  @Deprecated
        .getOrCreate(target, bootstrapInfo, metricRecorder, transportCallCredentials));
   * An ObjectPool, except without exposing io.grpc.internal, which must not be used for
      String target, MetricRecorder metricRecorder, CallCredentials transportCallCredentials)
import java.util.Map;

   * Override the global bootstrap.
   *
import io.grpc.internal.ObjectPool;
  @Deprecated
  public static XdsClientResult getOrCreate(
 * distributed under the License is distributed on an "AS IS" BASIS,
   *     getOrCreate().
 *
      String target, BootstrapInfo bootstrapInfo, MetricRecorder metricRecorder,
import io.grpc.CallCredentials;
 * You may obtain a copy of the License at
import io.grpc.MetricRecorder;
  }
   *


  public static ObjectPool<XdsClient> getOrCreate(String target, MetricRecorder metricRecorder)
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
  private InternalSharedXdsClientPoolProvider() {}
    public XdsClient getObject() {
   * Get an XdsClient pool.
      return xdsClientPool.getObject();
package io.grpc.xds;
  /**
 *

  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
    }
   * @deprecated Use InternalGrpcBootstrapperImpl.parseBootstrap() and pass the result to the other
import io.grpc.xds.client.XdsClient;
import io.grpc.Internal;
   * @deprecated Use InternalGrpcBootstrapperImpl.parseBootstrap() and pass the result to
  /**
   * cross-package APIs.
    return new XdsClientResult(SharedXdsClientPoolProvider.getDefaultProvider()
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Deprecated
    }
  /**
  }

   *
      throws XdsInitializationException {
    XdsClientResult(ObjectPool<XdsClient> xdsClientPool) {
   *     getOrCreate().
      CallCredentials transportCallCredentials) {
   */
 *
   */
import io.grpc.xds.client.Bootstrapper.BootstrapInfo;
   */
      this.xdsClientPool = xdsClientPool;
import io.grpc.xds.client.XdsInitializationException;
 * Accessor for global factory for managing XdsClient instance.
 */
    return getOrCreate(target, metricRecorder, null);
    return SharedXdsClientPoolProvider.getDefaultProvider()
      throws XdsInitializationException {
   * @deprecated Use InternalGrpcBootstrapperImpl.parseBootstrap() and pass the result to the other
  public static ObjectPool<XdsClient> getOrCreate(
 * Copyright 2022 The gRPC Authors
   * @deprecated Use InternalGrpcBootstrapperImpl.parseBootstrap() and pass the result to the other
   * Get an XdsClient pool.
@Internal
   * Get an XdsClient pool.
      return xdsClientPool.returnObject(xdsClient);
  public static ObjectPool<XdsClient> getOrCreate(String target)
   *     getOrCreate().
 * See the License for the specific language governing permissions and
 * limitations under the License.
  // Prevent instantiation
  /**
  public static final class XdsClientResult {
  @Deprecated
/*
    public XdsClient returnObject(XdsClient xdsClient) {

      throws XdsInitializationException {
    }

    return getOrCreate(target, new MetricRecorder() {});

  /**
 * Unless required by applicable law or agreed to in writing, software

 */
