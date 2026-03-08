import java.lang.reflect.Constructor;
 *
      Method sslSocketsSetUseSessionTicketsMethod = null;
      logger.log(Level.FINE, "Unable to find Conscrypt. Skipping", e1);
            sslSockets.getMethod("isSupportedSocket", SSLSocket.class);
    // Non-null on Android 10.0+.
    } catch (ClassNotFoundException e1) {
 * You may obtain a copy of the License at
              && SNI_HOST_NAME != null
        try {
import io.grpc.okhttp.internal.OptionalMethod;
          }
  }
    List<String> result = new ArrayList<>();
    } finally {
    // byte[] getNpnSelectedProtocol()
    @Override
        // old methods.
        throw new RuntimeException(e);
            // If calling SSLSocket.getApplicationProtocol() throws UnsupportedOperationException,
/**
    // SSLParameters.getApplicationProtocols()
            + " install the Google Play Services Dynamic Security Provider to use TLS");
            sslParameters.getMethod("setApplicationProtocols", String[].class);
      return null;
    return result.toArray(new String[0]);
  private static final Platform DEFAULT_PLATFORM = Platform.get();
import java.util.logging.Logger;
      }
      }
  public static OkHttpProtocolNegotiator get() {
  OkHttpProtocolNegotiator(Platform platform) {

 *
    AndroidNegotiator(Platform platform) {
    // Non-null on Android 7.0+.
    /**
          byte[] npnResult =

      Method setServerNamesMethod = null;
import java.lang.reflect.InvocationTargetException;
    private static final Method SSL_SOCKETS_SET_USE_SESSION_TICKET;
    }
  }
        // Hostname is normally validated in the builder (see checkAuthority) and it should
            sslSockets.getMethod("setUseSessionTickets", SSLSocket.class, boolean.class);
              && (boolean) SSL_SOCKETS_IS_SUPPORTED_SOCKET.invoke(null, sslSocket)) {
    // setNpnProtocol(byte[])
      GET_APPLICATION_PROTOCOLS = getApplicationProtocolsMethod;
   * Start and wait until the negotiation is done, returns the negotiated protocol.
      try {
 * distributed under the License is distributed on an "AS IS" BASIS,
import javax.annotation.Nullable;
    }
        // virtually always succeed. Check again here to avoid troubles (e.g., hostname with

      try {
        // Enable SNI and session tickets.
        setApplicationProtocolsMethod =
    // SSLSockets.setUseSessionTickets(SSLSocket, boolean)

      if (platform.getTlsExtensionType() == TlsExtensionType.ALPN_AND_NPN) {
import io.grpc.okhttp.internal.Platform.TlsExtensionType;
    for (Protocol protocol : protocols) {
}
          // In some implementations, querying selected protocol before the handshake will fail with
        ? new AndroidNegotiator(DEFAULT_PLATFORM)
    public String getSelectedProtocol(SSLSocket socket) {
        new OptionalMethod<>(null, "setHostname", String.class);
        loader.loadClass("org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl");
  protected final Platform platform;
      return negotiatedProtocol;
    }
    // setAlpnProtocol(byte[])
    // GrpcUtil.checkAuthority() depends on URI implementation, while Android's URI implementation
          }
          // In some implementations, querying selected protocol before the handshake will fail with


      String negotiatedProtocol = getSelectedProtocol(sslSocket);
      }
     * use reflection to call hidden APIs. Beginning in Q, there is public API for all of these
          if (SET_SERVER_NAMES != null
        }
            GET_APPLICATION_PROTOCOL.invoke(sslSocket);
            SSL_SOCKETS_SET_USE_SESSION_TICKET.invoke(null, sslSocket, true);
        } catch (IllegalAccessException e) {
 *     http://www.apache.org/licenses/LICENSE-2.0
              (byte[]) GET_NPN_SELECTED_PROTOCOL.invokeWithoutCheckedException(socket);


            return;
import com.google.common.annotations.VisibleForTesting;
          }
            } else {

            // ALPN in the fashion of SSLParameters.setApplicationProtocols(). Fall back to


  static boolean isValidHostName(String name) {
      if (negotiatedProtocol == null) {
    // byte[] getAlpnSelectedProtocol()
          }
          String[] configuredProtocols =
  }
      if (negotiatedProtocol == null) {
    }
    try {
    // allows underscore in hostname. Manually disallow hostname with underscore to avoid troubles.
          } else {
          // exception.
     *

      Method sslSocketsIsSupportedSocketMethod = null;
    // setUseSessionTickets(boolean)
    private static final Method SET_SERVER_NAMES;
          Throwable targetException = e.getTargetException();

        // Workaround for Conscrypt bug: https://github.com/google/conscrypt/issues/832
                .invoke(sslParams, Collections.singletonList(SNI_HOST_NAME.newInstance(hostname)));
              && !InetAddresses.isInetAddress(HostAndPort.fromString(hostname).getHost())) {
          } catch (InvocationTargetException e) {
        setServerNamesMethod = SSLParameters.class.getMethod("setServerNames", List.class);
      if (platform.getTlsExtensionType() == TlsExtensionType.ALPN_AND_NPN) {

    }
      // Force handshake.
      String negotiatedProtocol = getSelectedProtocol(sslSocket);
    private static final OptionalMethod<Socket> SET_ALPN_PROTOCOLS =
      }
    @Override
import io.grpc.okhttp.internal.Util;
   * Creates corresponding negotiator according to whether on Android.
        logger.log(Level.FINE, "Unable to find any OpenSSLSocketImpl. Skipping", e2);
        new OptionalMethod<>(null, "setNpnProtocols", byte[].class);
            return new String(alpnResult, Util.UTF_8);
      if (platform.getTlsExtensionType() != TlsExtensionType.NONE) {
 */
        throw new RuntimeException(e);
          }
  private static String[] protocolIds(List<Protocol> protocols) {
      SET_SERVER_NAMES = setServerNamesMethod;
      } catch (NoSuchMethodException e) {
    }
import java.net.Socket;
          byte[] alpnResult =
 *
      }
      if (GET_APPLICATION_PROTOCOL != null) {
  @VisibleForTesting
   *
            // use old hidden methods.
      // provided SSLSocketFactory has already done the handshake when creates the SSLSocket.
    private static final OptionalMethod<Socket> GET_ALPN_SELECTED_PROTOCOL =
    private static final Method SET_APPLICATION_PROTOCOLS;
      return false;

      super(platform);
 * you may not use this file except in compliance with the License.


    try {
        throw new RuntimeException(e);
        // See b/154375837.
        getApplicationProtocolsMethod = sslParameters.getMethod("getApplicationProtocols");
        logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
        logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", e);
   * @throws RuntimeException if the negotiation completed, but no protocol was selected.

        } catch (Exception e) {
      } catch (ClassNotFoundException e2) {

  }
import java.util.Arrays;
            Throwable targetException = e.getTargetException();
        throws IOException {
  /**
 * Unless required by applicable law or agreed to in writing, software
      } catch (ClassNotFoundException e) {
     * old reflective API.
    boolean android = true;
import com.google.common.net.HostAndPort;
              logger.log(Level.FINER, "setApplicationProtocol unsupported, will try old methods");
    if (name.contains("_")) {
import javax.net.ssl.SSLSocket;
        }
      // First check if a protocol has already been selected, since it's possible that the user
    return platform.getSelectedProtocol(socket);
    @Override
    // See b/154375837.
        getApplicationProtocolMethod = SSLSocket.class.getMethod("getApplicationProtocol");
      SET_APPLICATION_PROTOCOLS = setApplicationProtocolsMethod;
        // Older platform before being unbundled.
      return negotiatedProtocol;
      try {
        new OptionalMethod<>(null, "setAlpnProtocols", byte[].class);

            alpnEnabled = true;
      SSL_SOCKETS_SET_USE_SESSION_TICKET = sslSocketsSetUseSessionTicketsMethod;
 * Licensed under the Apache License, Version 2.0 (the "License");
  @VisibleForTesting

    try {
import java.util.logging.Level;
      // Attempt to find Android 10.0+ APIs.
            SET_SERVER_NAMES
      }
          } else {
    this.platform = checkNotNull(platform, "platform");
        new OptionalMethod<>(byte[].class, "getAlpnSelectedProtocol");
  /** Returns the negotiated protocol, or null if no protocol was negotiated. */
        new OptionalMethod<>(null, "setUseSessionTickets", Boolean.TYPE);
 * See the License for the specific language governing permissions and
import io.grpc.okhttp.internal.Protocol;
 * limitations under the License.
      createNegotiator(OkHttpProtocolNegotiator.class.getClassLoader());
  private static final Logger logger = Logger.getLogger(OkHttpProtocolNegotiator.class.getName());
    platform.configureTlsExtensions(sslSocket, hostname, protocols);
    }
import java.util.List;
              throw e;
    private static final Method GET_APPLICATION_PROTOCOL;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
    return android
    private static final Method GET_APPLICATION_PROTOCOLS;
            SET_APPLICATION_PROTOCOLS.invoke(sslParams, (Object) protocolNames);
          throw new RuntimeException(e);
  public String getSelectedProtocol(SSLSocket socket) {
 * A helper class located in package com.squareup.okhttp.internal for TLS negotiation.

package io.grpc.okhttp;
        SET_NPN_PROTOCOLS.invokeWithoutCheckedException(sslSocket, parameters);
  /**
    private static final OptionalMethod<Socket> SET_HOSTNAME =
    // setHostname(String)
      }
      result.add(protocol.toString());
   * @throws IOException if an IO error was encountered during the handshake.
      return false;
  public String negotiate(
        sslSocket.setSSLParameters(sslParams);
        if (alpnEnabled && GET_APPLICATION_PROTOCOLS != null) {
              (byte[]) GET_ALPN_SELECTED_PROTOCOL.invokeWithoutCheckedException(socket);
        SET_ALPN_PROTOCOLS.invokeWithoutCheckedException(sslSocket, parameters);
  }
  }
/*
import java.util.Collections;
    if (protocols != null) {
    static {
      GrpcUtil.checkAuthority(name);
          logger.log(Level.FINE, "Failed calling getAlpnSelectedProtocol()", e);
import static com.google.common.base.Preconditions.checkNotNull;
        boolean alpnEnabled = false;
              (String[]) GET_APPLICATION_PROTOCOLS.invoke(sslSocket.getSSLParameters());
      } catch (NoSuchMethodException e) {
        Class<?> sslParameters = SSLParameters.class;
import java.io.IOException;
      }
  @VisibleForTesting

            throw new RuntimeException(e);
          }
      SSLSocket sslSocket, String hostname, List<Protocol> protocols) {
                Level.FINER,
          if (npnResult != null) {
 */
import javax.net.ssl.SSLParameters;
    }
    }
    private static final OptionalMethod<Socket> SET_USE_SESSION_TICKETS =
        try {
        throw new RuntimeException("We can not do TLS handshake on this Android version, please"
    // SSLSocket.getApplicationProtocol()
import io.grpc.okhttp.internal.Platform;
  }
     * <p>Note: Prior to Android Q, the standard way of accessing some Conscrypt features was to
          try {
        }
      } catch (ClassNotFoundException e) {
          if (alpnResult != null) {
      GET_APPLICATION_PROTOCOL = getApplicationProtocolMethod;
          // exception.
      Method getApplicationProtocolsMethod = null;
      } else {
      String[] protocolNames = protocolIds(protocols);
        try {
    public String negotiate(SSLSocket sslSocket, String hostname, List<Protocol> protocols)
        if (hostname != null && isValidHostName(hostname)) {
        }
    private static final OptionalMethod<Socket> SET_NPN_PROTOCOLS =
      } catch (InstantiationException e) {
      Method getApplicationProtocolMethod = null;

   */
            // the underlying provider does not implement operations for enabling
     * Override {@link Platform}'s configureTlsExtensions for Android older than 5.0, since OkHttp
      } catch (IllegalAccessException e) {
      try {
import io.grpc.internal.GrpcUtil;
    // SSLSockets.isSupportedSocket(SSLSocket)
        logger.log(Level.FINER, "Failed to find Android 7.0+ APIs", e);
  }
      } catch (InvocationTargetException e) {
            Class.forName("javax.net.ssl.SNIHostName").getConstructor(String.class);
    private static final OptionalMethod<Socket> GET_NPN_SELECTED_PROTOCOL =
        // Check application protocols are configured correctly. If not, configure again with
            SET_HOSTNAME.invokeOptionalWithoutCheckedException(sslSocket, hostname);
      }
  protected void configureTlsExtensions(
      configureTlsExtensions(sslSocket, hostname, protocols);
    private static final Constructor<?> SNI_HOST_NAME;
        // underscore) enabling SNI, which works around cases where checkAuthority is disabled.
      SNI_HOST_NAME = sniHostNameConstructor;
    }
      Constructor<?> sniHostNameConstructor = null;
  static OkHttpProtocolNegotiator createNegotiator(ClassLoader loader) {
      loader.loadClass("com.android.org.conscrypt.OpenSSLSocketImpl");
          logger.log(Level.FINE, "Failed calling getNpnSelectedProtocol()", e);
        } catch (Exception e) {
      // Attempt to find Android 7.0+ APIs.
  static final class AndroidNegotiator extends OkHttpProtocolNegotiator {
  /** Configure TLS extensions. */
     */
        sslSocketsIsSupportedSocketMethod =
      // Attempt to find Android 2.3+ APIs.
        : new OkHttpProtocolNegotiator(DEFAULT_PLATFORM);
      Method setApplicationProtocolsMethod = null;
            SET_USE_SESSION_TICKETS.invokeOptionalWithoutCheckedException(sslSocket, true);
          }
    return NEGOTIATOR;
     * (2.3+) only support such function for Android 5.0+.
    // SSLParameters.setApplicationProtocols(String[])
        } catch (InvocationTargetException e) {
     * features. We attempt to use the public API where possible. Otherwise, fall back to use the
            logger.log(
      SSL_SOCKETS_IS_SUPPORTED_SOCKET = sslSocketsIsSupportedSocketMethod;
            }
        sslSocketsSetUseSessionTicketsMethod =
   */
      platform.afterHandshake(sslSocket);
    protected void configureTlsExtensions(
        sniHostNameConstructor =
        SSLSocket sslSocket, String hostname, List<Protocol> protocols) {
      }
        Class<?> sslSockets = Class.forName("android.net.ssl.SSLSockets");
    // SSLParameters.setServerNames(List<SNIServerName>)
 * Copyright 2015 The gRPC Authors

    } catch (IllegalArgumentException e) {
          if (SSL_SOCKETS_IS_SUPPORTED_SOCKET != null
      return true;
            return new String(npnResult, Util.UTF_8);
        android = false;
        }
          return (String) GET_APPLICATION_PROTOCOL.invoke(socket);
      SSLParameters sslParams = sslSocket.getSSLParameters();
class OkHttpProtocolNegotiator {
      sslSocket.startHandshake();
import java.util.ArrayList;
    // SNIHostName(String)
      SSLSocket sslSocket, String hostname, @Nullable List<Protocol> protocols) throws IOException {
          } else {
        logger.log(Level.FINER, "Failed to find Android 10.0+ APIs", e);
    private static final Method SSL_SOCKETS_IS_SUPPORTED_SOCKET;
      }
            if (targetException instanceof UnsupportedOperationException) {
      Object[] parameters = {Platform.concatLengthPrefixed(protocols)};
        }

                "Socket unsupported for getApplicationProtocol, will try old methods");
  }
  private static OkHttpProtocolNegotiator NEGOTIATOR =
        negotiatedProtocol = super.negotiate(sslSocket, hostname, protocols);
import java.lang.reflect.Method;
        if (GET_APPLICATION_PROTOCOL != null) {
import com.google.common.net.InetAddresses;
          if (Arrays.equals(protocolNames, configuredProtocols)) {
      if (platform.getTlsExtensionType() != TlsExtensionType.NONE) {
        throw new RuntimeException("TLS ALPN negotiation failed with protocols: " + protocols);
        new OptionalMethod<>(byte[].class, "getNpnSelectedProtocol");
  @VisibleForTesting
          if (targetException instanceof UnsupportedOperationException) {
