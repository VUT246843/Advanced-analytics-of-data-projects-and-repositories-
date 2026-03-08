  }
import io.netty.handler.ssl.ClientAuth;

import io.netty.handler.ssl.SslContextBuilder;
  }
  }
import io.grpc.xds.internal.security.trust.XdsTrustManagerFactory;
    return tlsContext.getCommonTlsContext();
  /** Returns the DownstreamTlsContext in this SslContextProvider if this is server side. **/
    callback.executor.execute(
    @VisibleForTesting protected abstract void onException(Throwable throwable);
          @Override
import io.grpc.xds.EnvoyServerProtoData.UpstreamTlsContext;
 * You may obtain a copy of the License at
            }
import java.io.IOException;
  /** Closes this provider and releases any resources. */
  protected final void performCallback(
  /** Allows implementations to compute or get SslContext. */

  protected SslContextProvider(BaseTlsContext tlsContext) {
    return ((DownstreamTlsContext)tlsContext);
          }
    AbstractMap.SimpleImmutableEntry<SslContext,X509TrustManager> get() throws Exception;
import java.util.AbstractMap;
}
  public abstract void addCallback(Callback callback);

    checkState(tlsContext instanceof DownstreamTlsContext,

    if (xdsTrustManagerFactory != null) {
  }
        });
  @Override
  /** Returns the UpstreamTlsContext in this SslContextProvider if this is client side. **/
      sslContextBuilder.trustManager(xdsTrustManagerFactory);
        "expected DownstreamTlsContext");

import static com.google.common.base.Preconditions.checkNotNull;
    checkNotNull(callback, "callback");
  protected void setClientAuthValues(
  protected interface SslContextGetter {

import io.envoyproxy.envoy.extensions.transport_sockets.tls.v3.CommonTlsContext;
      throws CertificateException, IOException, CertStoreException {
  protected CommonTlsContext getCommonTlsContext() {
                  sslContextGetter.get();
    /** Informs callee of new/updated SslContext. */


 */
 *
              callback.onException(e);
  /**
/*
  }
      SslContextBuilder sslContextBuilder, XdsTrustManagerFactory xdsTrustManagerFactory)
              AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> sslContextAndTm =
 * stream that is receiving the requested secret(s) or it could represent file-system based
  protected final BaseTlsContext tlsContext;
 * Copyright 2019 The gRPC Authors
 * obtain an SslContext, so is not part of the public API of gRPC. This "container" may represent a
 *
    }
        "expected UpstreamTlsContext");
          downstreamTlsContext.isRequireClientCertificate()
import io.netty.handler.ssl.SslContext;
import io.grpc.xds.EnvoyServerProtoData.DownstreamTlsContext;
    @VisibleForTesting public abstract void updateSslContextAndExtendedX509TrustManager(

public abstract class SslContextProvider implements Closeable {
/**
import java.util.concurrent.Executor;
    checkState(tlsContext instanceof UpstreamTlsContext,
   * Registers a callback on the given executor. The callback will run when SslContext becomes
      sslContextBuilder.clientAuth(
          final SslContextGetter sslContextGetter, final Callback callback) {
    protected Callback(Executor executor) {
 * secret(s) that are dynamic.
    private final Executor executor;

  }
      this.executor = executor;
      sslContextBuilder.clientAuth(ClientAuth.NONE);
import static com.google.common.base.Preconditions.checkState;
  public abstract void close();
    @VisibleForTesting public Executor getExecutor() {
 * distributed under the License is distributed on an "AS IS" BASIS,
              ? ClientAuth.REQUIRE
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 */
 * Unless required by applicable law or agreed to in writing, software
    /** Informs callee of an exception that was generated. */


        AbstractMap.SimpleImmutableEntry<SslContext, X509TrustManager> sslContext);



        new Runnable() {
import io.grpc.xds.EnvoyServerProtoData.BaseTlsContext;
          public void run() {
              callback.updateSslContextAndExtendedX509TrustManager(sslContextAndTm);
import io.grpc.Internal;
  }
@Internal
    }

import java.security.cert.CertificateException;
    return ((UpstreamTlsContext)tlsContext);
   * available or immediately if the result is already available.
            } catch (Throwable e) {
  public DownstreamTlsContext getDownstreamTlsContext() {
 * limitations under the License.
 * A SslContextProvider is a "container" or provider of SslContext. This is used by gRPC-xds to
 * Licensed under the Apache License, Version 2.0 (the "License");

    } else {
 * See the License for the specific language governing permissions and
    this.tlsContext = checkNotNull(tlsContext, "tlsContext");
package io.grpc.xds.internal.security;
            try {
   */
    checkNotNull(sslContextGetter, "sslContextGetter");
    DownstreamTlsContext downstreamTlsContext = getDownstreamTlsContext();
 * you may not use this file except in compliance with the License.
    }
  public UpstreamTlsContext getUpstreamTlsContext() {

              : ClientAuth.OPTIONAL);
      return executor;
import com.google.common.annotations.VisibleForTesting;
 *
  @VisibleForTesting public abstract static class Callback {
import javax.net.ssl.X509TrustManager;
import java.security.cert.CertStoreException;
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
