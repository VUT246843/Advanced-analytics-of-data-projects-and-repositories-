import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CertificateValidationContext;
 * Unless required by applicable law or agreed to in writing, software
  private List<Callback> clonePendingCallbacksAndClear() {
      }
      throw new RuntimeException(e);

import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
      CertificateValidationContext localCertValidationContext =
      sslContextAndTrustManager;
    }
    }
  protected final void updateSslContext() {
import com.google.common.collect.ImmutableList;
  }
      AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager>
    );
      return copy;
      }
import java.security.cert.CertStoreException;
 *     http://www.apache.org/licenses/LICENSE-2.0
        sslContextBuilderAndTm.getKey().applicationProtocolConfig(apn);
      }
  protected final List<Callback> pendingCallbacks = new ArrayList<>();
      AbstractMap.SimpleImmutableEntry<SslContextBuilder, X509TrustManager> sslContextBuilderAndTm =
  }
@Internal
import java.util.List;
  protected DynamicSslContextProvider(
      List<Callback> pendingCallbacksCopy) {
package io.grpc.xds.internal.security;

  }
      callPerformCallback(callback, sslContextCopy);
import io.netty.handler.ssl.ApplicationProtocolConfig;
    }
  public void setAutoSniSanValidationDoesNotApply() {
import static com.google.common.base.Preconditions.checkNotNull;
      CommonTlsContext commonTlsContext = getCommonTlsContext();
  }
    for (Callback callback : pendingCallbacksCopy) {
    } catch (Exception e) {
import io.grpc.xds.EnvoyServerProtoData.BaseTlsContext;
  public final void onError(Status error) {

 *
      synchronized (pendingCallbacks) {
 *
    }
                alpnList);
      BaseTlsContext tlsContext, CertificateValidationContext staticCertValidationContext) {
      pendingCallbacks.clear();

import java.util.AbstractMap;
  protected final void callPerformCallback(
 * limitations under the License.
    return sslContextAndTrustManager;
    for (Callback callback : clonePendingCallbacksAndClear()) {
      if (commonTlsContext != null && commonTlsContext.getAlpnProtocolsCount() > 0) {

/** Base class for dynamic {@link SslContextProvider}s. */
import io.netty.handler.ssl.SslContextBuilder;
public abstract class DynamicSslContextProvider extends SslContextProvider {
      AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager>
      onError(Status.fromThrowable(e));
    checkNotNull(callback, "callback");
import java.io.IOException;
      List<Callback> pendingCallbacksCopy;
        pendingCallbacks.add(callback);
                ApplicationProtocolConfig.SelectorFailureBehavior.NO_ADVERTISE,
      callback.onException(error.asException());


/*
 * See the License for the specific language governing permissions and
    synchronized (pendingCallbacks) {
  }
    performCallback(
        },
          sslContextAndExtendedX509TrustManagerCopy,
      } else {
    this.staticCertificateValidationContext = staticCertValidationContext;

import javax.annotation.Nullable;
            new ApplicationProtocolConfig(
          final AbstractMap.SimpleImmutableEntry<SslContext,X509TrustManager> sslContextAndTmCopy) {
    try {
          getSslContextBuilderAndTrustManager(localCertValidationContext);
import io.grpc.Internal;
  }
  }
      callPerformCallback(callback, sslContextAndExtendedX509TrustManagerCopy);
  }
    }
  @Override
  // this gets called only when requested secrets are ready...
  private final void makePendingCallbacks(
  public final void addCallback(Callback callback) {
    // if there is a computed sslContext just send it
        pendingCallbacksCopy = clonePendingCallbacksAndClear();
      getSslContextAndTrustManager() {
        new SslContextGetter() {
    autoSniSanValidationDoesNotApply = true;
import io.grpc.Status;
                ApplicationProtocolConfig.SelectedListenerFailureBehavior.ACCEPT,
import java.util.ArrayList;
        sslContextCopy = sslContextAndTrustManager;
        callback
 * You may obtain a copy of the License at
  protected abstract AbstractMap.SimpleImmutableEntry<SslContextBuilder, X509TrustManager>
  @Nullable protected final CertificateValidationContext staticCertificateValidationContext;
          public AbstractMap.SimpleImmutableEntry<SslContext,X509TrustManager> get() {
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
        sslContextAndExtendedX09TrustManagerCopy = sslContextAndTrustManager;

 * you may not use this file except in compliance with the License.
  protected abstract CertificateValidationContext generateCertificateValidationContext();
    if (sslContextCopy != null) {
  public AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager>
        List<String> alpnList = commonTlsContext.getAlpnProtocolsList();

      if (sslContextAndTrustManager != null) {
          generateCertificateValidationContext();
}
    AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> sslContextCopy = null;

      makePendingCallbacks(sslContextAndExtendedX09TrustManagerCopy, pendingCallbacksCopy);

import java.security.cert.CertificateException;
        sslContextAndTrustManager = new AbstractMap.SimpleImmutableEntry<>(
            sslContextBuilderAndTm.getKey().build(), sslContextBuilderAndTm.getValue());
      List<Callback> copy = ImmutableList.copyOf(pendingCallbacks);
 * distributed under the License is distributed on an "AS IS" BASIS,
    }
 * Copyright 2020 The gRPC Authors
                ApplicationProtocolConfig.Protocol.ALPN,
        ApplicationProtocolConfig apn =
          Callback callback,
  /** Propagates error to all the callback receivers. */
import io.netty.handler.ssl.SslContext;
          CertificateValidationContext certificateValidationContext)
    super(tlsContext);
      throws CertificateException, IOException, CertStoreException;

          }
            return sslContextAndTmCopy;
  }
  protected boolean autoSniSanValidationDoesNotApply;

      getSslContextBuilderAndTrustManager(
import javax.net.ssl.X509TrustManager;
  @Nullable
  @Nullable protected AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager>
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    synchronized (pendingCallbacks) {
          @Override
 *
          sslContextAndExtendedX09TrustManagerCopy;
  /** Gets a server or client side SslContextBuilder. */

