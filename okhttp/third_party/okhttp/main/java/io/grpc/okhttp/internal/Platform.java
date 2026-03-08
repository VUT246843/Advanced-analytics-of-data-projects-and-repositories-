  /** Returns the TLS extension type available (ALPN and NPN, NPN, or None). */
  private static class JettyNegoProvider implements InvocationHandler {
    } catch (KeyManagementException ignored) {
      } else if (methodName.equals("protocols") && args.length == 0) {
    }

   *     server-side handshakes.

      }
    }
}
        for (int i = 0, size = peerProtocols.size(); i < size; i++) {
    try {
    }
 *
        this.selected = (String) args[0]; // Server selected this protocol.
  private static boolean isAtLeastAndroid5() {

          androidOrAppEngineProvider,
      } catch (IllegalAccessException ignored) {
      } else if (methodName.equals("unsupported") && void.class == returnType) {
      }
        setApplicationProtocols.invoke(

      } catch (IllegalAccessException e) {
    public String getSelectedProtocol(SSLSocket socket) {
   * Handle the methods of ALPN's ClientProvider and ServerProvider
      try {
 */
        int connectTimeout) throws IOException {

    } catch (NoSuchAlgorithmException nsae) {
      Protocol protocol = protocols.get(i);
      this.getApplicationProtocol = getApplicationProtocol;
      // On older Java
/**
    @Override public void configureTlsExtensions(
          return null;
        return null;

      super(provider);
      Class<?> providerClass = Class.forName(negoClassName + "$Provider");

 *
    Buffer result = new Buffer();
 * you may not use this file except in compliance with the License.
          = new OptionalMethod<>(null, "setUseSessionTickets", boolean.class);
      if (!getAlpnSelectedProtocol.isSupported(socket)) return null;
  }
import java.lang.reflect.Proxy;
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void tagSocket(Socket socket) throws SocketException {
 *
    }
    }
 * <p>Supported on OpenJDK 9+.
    return TlsExtensionType.NONE;
    }

        throw new AssertionError();
        args = Util.EMPTY_STRING_ARRAY;
  /** Android 2.3 or better, or AppEngine with Conscrypt. */
   * {@link Security#getProviders}.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      } catch (NoSuchMethodException ignored) {
  /** Prefix used on custom headers. */
      } catch (InvocationTargetException ex) {
      }
  public String getSelectedProtocol(SSLSocket socket) {
    public void configureTlsExtensions(
      Class<?> serverProviderClass = Class.forName(negoClassName + "$ServerProvider");

  public void configureTlsExtensions(SSLSocket sslSocket, String hostname,
      logger.log(Level.FINE, "Can't find class", e);
    public JettyNegoProvider(List<String> protocols) {
    @Override public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
   * OpenJDK 7+ with {@code org.mortbay.jetty.alpn/alpn-boot} in the boot class path.
          trafficStatsTagSocket,
  }

  /**
    }
    NONE,
      for (String providerClassName : ANDROID_SECURITY_PROVIDERS) {

        "org.conscrypt.OpenSSLProvider",

 * Supported on Android 2.3+.


      new String[] {

      }
      context.init(null, null, null);
    }
            parameters, new Object[] {names.toArray(new String[names.size()])});
        // On older Android
    }

        Provider provider,
    }
 * <h3>Session Tickets</h3>
    return null;
          setAlpnProtocols,
      } catch (SecurityException se) {
    Provider sslProvider;
 *
    return false;
    }
            (JettyNegoProvider) Proxy.getInvocationHandler(getMethod.invoke(null, socket));
  public Platform(Provider sslProvider) {
    @Override
    }

    }
    private final Method getApplicationProtocol;

        throw new RuntimeException(e);
    /** Set when remote peer notifies ALPN is unsupported. */
 * <h3>Android Traffic Stats (Socket Tagging)</h3>
        throw new RuntimeException(e);
    this.sslProvider = sslProvider;
      byte[] alpnResult = (byte[]) getAlpnSelectedProtocol.invokeWithoutCheckedException(socket);
          new OptionalMethod<>(null, "setAlpnProtocols", byte[].class);
    System.out.println(warning);
import java.security.KeyManagementException;
  private static class JdkAlpnPlatform extends Platform {
    for (int i = 0, size = protocols.size(); i < size; i++) {
import java.util.ArrayList;
      this.serverProviderClass = serverProviderClass;
      return new JdkAlpnPlatform(sslProvider, setApplicationProtocols, getApplicationProtocol);
      } catch (IllegalAccessException e) {
    private final OptionalMethod<Socket> setAlpnProtocols;
    return new Platform(sslProvider);
      } else if ((methodName.equals("protocolSelected") || methodName.equals("selected"))
    private final OptionalMethod<Socket> setUseSessionTickets;
        tlsExtensionType = TlsExtensionType.NPN;
          sslProvider);

  public void untagSocket(Socket socket) throws SocketException {
      }
        socket.connect(address, connectTimeout);
    private final Method setApplicationProtocols;
        if (!provider.unsupported && provider.selected == null) {
      try {
        }
   */

      } catch (ClassNotFoundException ignored) {
  /**
 * Copyright (C) 2012 The Android Open Source Project
    @Override public String getSelectedProtocol(SSLSocket socket) {
      SSLEngine engine = context.createSSLEngine();
  public TlsExtensionType getTlsExtensionType() {
    }
      }
      String methodName = method.getName();

  public String getPrefix() {
      } catch (InvocationTargetException e) {
import java.lang.reflect.InvocationTargetException;

        @SuppressWarnings("unchecked")

 *
import java.security.NoSuchAlgorithmException;
        Method trafficStatsTagSocket,
      } catch (InvocationTargetException e) {
 * Unless required by applicable law or agreed to in writing, software
      if (trafficStatsUntagSocket == null) return;
 * limitations under the License.
      if (methodName.equals("supports") && boolean.class == returnType) {
    private final TlsExtensionType tlsExtensionType;
        trafficStatsUntagSocket = trafficStats.getMethod("untagSocket", Socket.class);

  }
        throw new AssertionError();
    /** This peer's supported protocols. */

      Method getMethod = negoClass.getMethod("get", SSLSocket.class);
package io.grpc.okhttp.internal;
      result.writeUtf8(protocol.toString());
    }
      }
      // On older Java

import java.util.List;
      try {
      } catch (IllegalAccessException e) {
    }
      // dummy SSLEngine and verify the method does not throw.
  public void logW(String warning) {
  }
      } else if ((methodName.equals("selectProtocol") || methodName.equals("select"))
  }

        setHostname.invokeOptionalWithoutCheckedException(sslSocket, hostname);
      sslSocket.setSSLParameters(parameters);
        return selected = protocols.get(0); // On no intersection, try peer's first protocol.
      }

        SSLSocket sslSocket, String hostname, List<Protocol> protocols) {
      }
      if (protocol == Protocol.HTTP_1_0) continue; // No HTTP/1.0 for ALPN.
      List<Protocol> protocols) {
    private String selected;

        throw new RuntimeException(e.getCause());

  }
    }
  public enum TlsExtensionType {
    } catch (ClassNotFoundException e) {
    private final OptionalMethod<Socket> setHostname;
    // Find JDK9+ ALPN support
        removeMethod.invoke(null, sslSocket);
    @Override
        throw new RuntimeException(e);
   * Select the first recognized security provider according to the preference order returned by
      this.setHostname = setHostname;
  private static Platform findPlatform() {

    @Override public void afterHandshake(SSLSocket sslSocket) {
    } catch (ClassNotFoundException ignored) {
      } else {
   */
   * http://tools.ietf.org/html/draft-agl-tls-nextprotoneg-04#page-4
 * Forked from OkHttp 2.5.0
      return TlsExtensionType.ALPN_AND_NPN;

        OptionalMethod<Socket> setUseSessionTickets,
    } catch (NoSuchAlgorithmException ignored) {
  /** Attempt to match the host runtime to a capable Platform implementation. */
      return true;
    private final Class<?> serverProviderClass;

    return result.readByteArray();
      // No Jetty ALPN
import java.security.Security;
      for (Protocol protocol : protocols) {
        trafficStatsUntagSocket.invoke(null, socket);
    }
    private final List<String> protocols;
        tlsExtensionType = TlsExtensionType.ALPN_AND_NPN;
      Platform.class
        throw new AssertionError(e);
    }
      }
        List<String> peerProtocols = (List) args[0];
          getAlpnSelectedProtocol,
      // On older Java
    private final OptionalMethod<Socket> getAlpnSelectedProtocol;
  /**
        "com.google.android.libraries.stitch.sslguard.SslGuardProvider"
        OptionalMethod<Socket> getAlpnSelectedProtocol,
   * Configure TLS extensions on {@code sslSocket} for {@code route}.
        setUseSessionTickets.invokeOptionalWithoutCheckedException(sslSocket, true);
      result.writeByte(protocol.toString().length());
      } catch (InvocationTargetException e) {
      int connectTimeout) throws IOException {
      };
  }
      SSLContext context = SSLContext.getInstance("TLS", sslProvider);
 *
    } catch (ClassNotFoundException e) {
        if (providerClassName.equals(availableProvider.getClass().getName())) {
      }
      // Attempt to find Android 2.3+ APIs.
      Method getApplicationProtocol = SSLSocket.class.getMethod("getApplicationProtocol");
        tlsExtensionType = TlsExtensionType.NONE;
import javax.net.ssl.SSLEngine;
        SSLSocket sslSocket, String hostname, List<Protocol> protocols) {
    }
  /** OpenJDK 9+. */
   * #configureTlsExtensions}.
    @Override
    } catch (IllegalAccessException ignored) {
      super(provider);
    } catch (NoSuchMethodException ignored) {
        ioException.initCause(se);
  /**
    return null;
   */
          return availableProvider;
    try {
      } catch (InvocationTargetException e) {
import java.security.Provider;
      Class<?> clientProviderClass = Class.forName(negoClassName + "$ClientProvider");
    private boolean unsupported;
    @Override
      // Enable SNI and session tickets.
          && String.class == returnType && args.length == 1 && args[0] instanceof List) {
  }
      }
      TlsExtensionType tlsExtensionType;
    return "OkHttp";
  private final Provider sslProvider;
          && args.length == 1) {
    return false;
  }
      Method trafficStatsTagSocket = null;
    public TlsExtensionType getTlsExtensionType() {
        OptionalMethod<Socket> setHostname,
        Protocol protocol = protocols.get(i);
      try {
        JettyNegoProvider provider =
 * Copyright (C) 2012 Square, Inc.
 *
  }
          trafficStatsUntagSocket,
      }
        names.add(protocol.toString());
      }
      Method trafficStatsUntagSocket = null;
  }
    try {
      logger.log(Level.FINE, "Can't find class", e);
   * without a compile-time dependency on those interfaces.
      } catch (IllegalAccessException e) {
        if (protocol == Protocol.HTTP_1_0) continue; // No HTTP/1.0 for ALPN.

  public void connectSocket(Socket socket, InetSocketAddress address,
        IOException ioException = new IOException("Exception in connect");
    // Find Jetty's ALPN extension for OpenJDK.
 * See the License for the specific language governing permissions and
      this.setApplicationProtocols = setApplicationProtocols;
  private static final Platform PLATFORM = findPlatform();
      super(provider);
    }
      return true;
import java.net.Socket;
  public Provider getProvider() {

  /**
          }
        // This would be very surprising and there's not much to do about it
  }
        throw new AssertionError(e);
      if (args == null) {
  }
  public void afterHandshake(SSLSocket sslSocket) {
    Provider androidOrAppEngineProvider = getAndroidSecurityProvider();
    @Override public void connectSocket(Socket socket, InetSocketAddress address,
        Object[] parameters = { concatLengthPrefixed(protocols) };
import java.lang.reflect.Method;
    @Override
      return TlsExtensionType.ALPN_AND_NPN;
  }
          .loadClass("android.app.ActivityOptions"); // Arbitrary class added in Android 4.1.
      for (int i = 0, size = protocols.size(); i < size; i++) {
   */
    /** Returns the negotiated protocol, or null if no protocol was negotiated. */
          logger.log(Level.INFO, "ALPN callback dropped: SPDY and HTTP/2 are disabled. "
        Provider provider, Method setApplicationProtocols, Method getApplicationProtocol) {
   * Returns the concatenation of 8-bit, length prefixed protocol names.
              + "Is alpn-boot on the boot class path?");
          new OptionalMethod<>(byte[].class, "getAlpnSelectedProtocol");
      Class<?> returnType = method.getReturnType();
      try {

      this.getAlpnSelectedProtocol = getAlpnSelectedProtocol;
  public static final Logger logger = Logger.getLogger(Platform.class.getName());
  }
      // Enable ALPN.
      List<String> names = new ArrayList<>(protocols.size());
      } catch (InvocationTargetException e) {
    Provider[] providers = Security.getProviders();
    }
          .loadClass("android.net.Network"); // Arbitrary class added in Android 5.0.

    } catch (NoSuchMethodException ignored) {
        throw new RuntimeException(e);

          putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass,
        "com.android.org.conscrypt.OpenSSLProvider",

          setUseSessionTickets,
            return selected = peerProtocols.get(i);
        TlsExtensionType tlsExtensionType) {
      this.trafficStatsUntagSocket = trafficStatsUntagSocket;

  private static final String[] ANDROID_SECURITY_PROVIDERS =
      throw new RuntimeException(nsae);
        "org.apache.harmony.xnet.provider.jsse.OpenSSLProvider",
 * unstable.
import java.net.SocketException;

      OptionalMethod<Socket> setUseSessionTickets
      try {

        return method.invoke(this, args);
  }
 * <h3>ALPN (Application Layer Protocol Negotiation)</h3>
    @Override public String getSelectedProtocol(SSLSocket socket) {
    for (Provider availableProvider : providers) {
      if (setAlpnProtocols.isSupported(sslSocket)) {
        throw new RuntimeException(e);
      }
      }
        throw new AssertionError();
 * <p>Supported on OpenJDK 7 and 8 (via the JettyALPN-boot library).

   */
        throw new RuntimeException(e.getCause());
    NPN,

      this.getMethod = getMethod;
      if (trafficStatsTagSocket == null) return;
  }
   * Called after the TLS handshake to release resources allocated by {@link
      } catch (InvocationTargetException e) {

        Class<?> clientProviderClass, Class<?> serverProviderClass, Provider provider) {
public class Platform {

      return new Android(
      this.setUseSessionTickets = setUseSessionTickets;
      try {
 * Supported on Android 2.3+.
import java.util.logging.Level;
        return true; // ALPN is supported.

      this.removeMethod = removeMethod;
import javax.net.ssl.SSLContext;
    return sslProvider;
      OptionalMethod<Socket> setAlpnProtocols =
import java.util.logging.Logger;
          logger.log(Level.FINE, "Found registered provider {0}", providerClassName);
    private final Method trafficStatsTagSocket;
        names.add(protocol.toString());
    @Override public void configureTlsExtensions(
      this.protocols = protocols;
 * Supported on Android 5.0+. The APIs were present in Android 4.4, but that implementation was
    }
        // if opening a socket resulted in an EACCES error.
          || androidOrAppEngineProvider.getName().equals("Conscrypt")
      sslProvider = SSLContext.getDefault().getProvider();
  }
    ALPN_AND_NPN,
    @Override public void tagSocket(Socket socket) throws SocketException {
      try {
 *
  private static Provider getAndroidSecurityProvider() {

    socket.connect(address, connectTimeout);
 *
        putMethod.invoke(null, sslSocket, provider);

  private static boolean isAtLeastAndroid41() {
   */
        SSLSocket sslSocket, String hostname, List<Protocol> protocols) {
 *
      } else {
  /**
          setHostname,
      } else if (isAtLeastAndroid5()) {
  public static Platform get() {
      return new JdkWithJettyBootPlatform(
    public JdkWithJettyBootPlatform(Method putMethod, Method getMethod, Method removeMethod,
      OptionalMethod<Socket> getAlpnSelectedProtocol =
import okio.Buffer;
      }
        if (protocol == Protocol.HTTP_1_0) continue; // No HTTP/1.0 for ALPN.
    }
    } catch (InvocationTargetException ignored) {
        trafficStatsTagSocket.invoke(null, socket);
      getEngineApplicationProtocol.invoke(engine);
    }
        // See https://developer.android.com/training/articles/security-gms-provider.html
    if (androidOrAppEngineProvider != null) {
 */
      Method setApplicationProtocols =
 */
        this.unsupported = true; // Peer doesn't support ALPN.
      return tlsExtensionType;
      } else if (isAtLeastAndroid41()) {
import javax.net.ssl.SSLParameters;
            new Class<?>[] { clientProviderClass, serverProviderClass }, new JettyNegoProvider(names));
      Method removeMethod = negoClass.getMethod("remove", SSLSocket.class);
          if (protocols.contains(peerProtocols.get(i))) {
  }

    /** The protocol the server selected. */

        return protocols; // Client advertises these protocols.

        throw new RuntimeException(e);
        Object provider = Proxy.newProxyInstance(Platform.class.getClassLoader(),
/*
        trafficStatsTagSocket = trafficStats.getMethod("tagSocket", Socket.class);
        // On older Android
        return provider.unsupported ? null : provider.selected;

      OptionalMethod<Socket> setHostname


      Platform.class
   * preference order returned by {@link Security#getProviders} will be selected.
      // Weird Jetty ALPN
        Class<?> trafficStats = Class.forName("android.net.TrafficStats");
 *
        logger.log(Level.FINE, "Failed to remove SSLSocket from Jetty ALPN", ex);
   */
      this.setAlpnProtocols = setAlpnProtocols;
        setAlpnProtocols.invokeWithoutCheckedException(sslSocket, parameters);
      if (androidOrAppEngineProvider.getName().equals("GmsCore_OpenSSL")
    private JdkAlpnPlatform(
 * You may obtain a copy of the License at
          || androidOrAppEngineProvider.getName().equals("Ssl_Guard")) {
    public TlsExtensionType getTlsExtensionType() {
      // On older Java
    public Android(
        "com.google.android.gms.org.conscrypt.OpenSSLProvider",
    private final Method getMethod;
    private final Method trafficStatsUntagSocket;
          = new OptionalMethod<>(null, "setHostname", String.class);
import java.net.InetSocketAddress;
 * Access to platform-specific features.
 *
  }
  }
          tlsExtensionType);


  /**
      // Attempt to find Android 4.0+ APIs.
 * <h3>Server name indication (SNI)</h3>
  }
import java.io.IOException;
        }
        OptionalMethod<Socket> setAlpnProtocols,
      this.putMethod = putMethod;
        tlsExtensionType = TlsExtensionType.ALPN_AND_NPN;
   *
        Method trafficStatsUntagSocket,
      this.tlsExtensionType = tlsExtensionType;
    private final Method removeMethod;
      if (hostname != null) {

          .getClassLoader()
 * Supported on Android 4.0+.
      // getApplicationProtocol() may throw UnsupportedOperationException, so first construct a
    try {
      List<String> names = new ArrayList<>(protocols.size());
      } catch (IllegalAccessException e) {
    return PLATFORM;
    }
        return null;
   * @param hostname non-null for client-side handshakes; null for
import java.lang.reflect.InvocationHandler;
        throw ioException;
    try {
        return (String) getApplicationProtocol.invoke(socket);

    private final Class<?> clientProviderClass;
        // Pick the first known protocol the peer advertises.
 * distributed under the License is distributed on an "AS IS" BASIS,
      String negoClassName = "org.eclipse.jetty.alpn.ALPN";
   * List of recognized security providers. The first recognized security provider according to the
    @Override public void untagSocket(Socket socket) throws SocketException {
    private final Method putMethod;
        // Before android 4.3, socket.connect could throw a SecurityException
    // Non-null on Android 4.0+.
  /** Returns the negotiated protocol, or null if no protocol was negotiated. */
  public static byte[] concatLengthPrefixed(List<Protocol> protocols) {
      // On older Java
      Method putMethod = negoClass.getMethod("put", SSLSocket.class, providerClass);
      Class<?> negoClass = Class.forName(negoClassName);
    public TlsExtensionType getTlsExtensionType() {
import javax.net.ssl.SSLSocket;
      this.trafficStatsTagSocket = trafficStatsTagSocket;
    // TODO(ericgribkoff) Return null here
 *      http://www.apache.org/licenses/LICENSE-2.0
      this.clientProviderClass = clientProviderClass;
      Method getEngineApplicationProtocol = SSLEngine.class.getMethod("getApplicationProtocol");
      } catch (IllegalAccessException e) {
  private static class JdkWithJettyBootPlatform extends Platform {
          .getClassLoader()
 *

/*
          SSLParameters.class.getMethod("setApplicationProtocols", String[].class);
  private static class Android extends Platform {
    // Non-null on Android 5.0+.
      try {
        }
      return alpnResult != null ? new String(alpnResult, Util.UTF_8) : null;
      SSLParameters parameters = sslSocket.getSSLParameters();
