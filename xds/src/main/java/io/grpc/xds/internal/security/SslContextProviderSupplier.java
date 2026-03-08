        @Override
  }
            @Override
 * limitations under the License.
    }
  @Override
  /** Updates SslContext via the passed callback. */
  private SslContextProvider sslContextProvider;
        .toString();

        : tlsContextManager.findOrCreateServerSslContextProvider(
  @VisibleForTesting public boolean isShutdown() {

        }
        tlsContextManager.releaseServerSslContextProvider(sslContextProvider);
        .add("shutdown", shutdown)
            public void onException(Throwable throwable) {
            @Override
    return Objects.equals(tlsContext, that.tlsContext)
      }
          }
    this.tlsContext = checkNotNull(tlsContext, "tlsContext");
  }
      return false;
    return Objects.hash(tlsContext, tlsContextManager);

 * See the License for the specific language governing permissions and
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
    shutdown = true;
    } catch (final Throwable throwable) {

import com.google.common.annotations.VisibleForTesting;
  private final BaseTlsContext tlsContext;
    checkNotNull(callback, "callback");
    if (this == o) {
        .add("tlsContextManager", tlsContextManager)
              releaseSslContextProvider(toRelease);
            public void updateSslContextAndExtendedX509TrustManager(
 * Copyright 2020 The gRPC Authors
          new SslContextProvider.Callback(callback.getExecutor()) {
              callback.updateSslContextAndExtendedX509TrustManager(sslContextAndTm);
  public boolean equals(Object o) {
 */
      final SslContextProvider toRelease = getSslContextProvider();
  public String toString() {

 * distributed under the License is distributed on an "AS IS" BASIS,
  public SslContextProviderSupplier(
      BaseTlsContext tlsContext, TlsContextManager tlsContextManager) {
 * and communicate it to the consumer i.e. {@link SecurityProtocolNegotiators}
  }
            (DownstreamTlsContext) tlsContext);
    return tlsContext instanceof UpstreamTlsContext
      callback.getExecutor().execute(new Runnable() {

  private SslContextProvider getSslContextProvider() {
        .add("sslContextProvider", sslContextProvider)
  }
 * Unless required by applicable law or agreed to in writing, software

            }
  @Override

public final class SslContextProviderSupplier implements Closeable {
    return tlsContext;
              releaseSslContextProvider(toRelease);
}
 * Licensed under the Apache License, Version 2.0 (the "License");
 *
 *


      }
    return shutdown;
      final SslContextProvider.Callback callback, boolean autoSniSanValidationDoesNotApply) {
      return true;
  }

    this.tlsContextManager = checkNotNull(tlsContextManager, "tlsContextManager");
        ? tlsContextManager.findOrCreateClientSslContextProvider((UpstreamTlsContext) tlsContext)
    }
    } else {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

                AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> sslContextAndTm) {
      if (!shutdown) {
  }

  }
import javax.net.ssl.X509TrustManager;
      } else {
        if (sslContextProvider == null) {
 * you may not use this file except in compliance with the License.
    }
      if (tlsContext instanceof UpstreamTlsContext) {
  public BaseTlsContext getTlsContext() {
    if (o == null || getClass() != o.getClass()) {
          });
  private void releaseSslContextProvider(SslContextProvider toRelease) {
 * cases where the user is not using xDS credentials but the client/server contains a non-default

          if (tlsContext instanceof UpstreamTlsContext && autoSniSanValidationDoesNotApply) {
import com.google.common.base.MoreObjects;
      });

    try {
import io.netty.handler.ssl.SslContext;
    SslContextProviderSupplier that = (SslContextProviderSupplier) o;
  }
  private final TlsContextManager tlsContextManager;
import io.grpc.xds.TlsContextManager;
      // we want to increment the ref-count so call findOrCreate again...
        public void run() {
 */
        && Objects.equals(tlsContextManager, that.tlsContextManager);
  }
/**
/*
 * to lazily evaluate the {@link SslContextProvider}. The supplier prevents credentials leakage in
package io.grpc.xds.internal.security;
import io.grpc.xds.EnvoyServerProtoData.DownstreamTlsContext;
            }
        .add("tlsContext", tlsContext)

 * {@link BaseTlsContext}.
import java.util.Objects;
  private boolean shutdown;
 * You may obtain a copy of the License at
    sslContextProvider = null;
      tlsContextManager.releaseClientSslContextProvider(toRelease);
    }
  }
    }
  public synchronized void updateSslContext(
      toRelease.addCallback(
import java.util.AbstractMap;

 *     http://www.apache.org/licenses/LICENSE-2.0
              callback.onException(throwable);
  public synchronized void close() {
  public int hashCode() {
  @Override
        tlsContextManager.releaseClientSslContextProvider(sslContextProvider);
  @Override
 * Enables Client or server side to initialize this object with the received {@link BaseTlsContext}
import io.grpc.xds.EnvoyServerProtoData.BaseTlsContext;
 *
          sslContextProvider = getSslContextProvider();
  /** Called by consumer when tlsContext changes. */
    if (tlsContext instanceof UpstreamTlsContext) {
          callback.onException(throwable);
import static com.google.common.base.Preconditions.checkNotNull;
            ((DynamicSslContextProvider) sslContextProvider).setAutoSniSanValidationDoesNotApply();
    return MoreObjects.toStringHelper(this)
    if (sslContextProvider != null) {
      tlsContextManager.releaseServerSslContextProvider(toRelease);
        }
