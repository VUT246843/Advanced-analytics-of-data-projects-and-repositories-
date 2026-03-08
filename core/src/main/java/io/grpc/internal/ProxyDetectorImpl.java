  }
 */
  // Validate the username and password, you should see OK printed:
    if (proxies.size() > 1) {
  // To test with passwords:
            proxyAddr.getHostString(),
      try {
  // http_access deny CONNECT !SSL_ports
import java.net.ProxySelector;
  // The endpoint runs an instance of TestServiceGrpc, see
 * credentials using {@link Authenticator}.
 */
import java.net.InetSocketAddress;
  //
  // Add these additional lines to the beginning of squid.conf (the ordering matters):
  // acl Safe_ports port 70
  };
  // acl Safe_ports port 210
        .setUsername(auth.getUserName())
            promptString,
        @Override


        public ProxySelector get() {
  // $ /usr/lib/squid3/basic_ncsa_auth /etc/squid/passwd
  // auth_param basic children 5
  //
  // http_access allow ncsa_users
  // Set the contents of /etc/squid/squid.conf to be:
import java.util.List;
  // http_access allow localhost manager
  // coredump_dir /var/spool/squid
  private final AuthenticationProvider authenticationProvider;
              null, /* userInfo */
    this.authenticationProvider = checkNotNull(authenticationProvider);
  @Nullable
      return builder.build();
  // $ curl -U myuser1:pass1 -x http://localhost:3128 -L grpc.io
  // Restart squid:
    // The prompt string should be the realm as returned by the server.

  //
/**
    }
  // UNBREAK THE CONFIG FILE.
  // AbstractInteropTest for an example how to run a
  // We want an HTTPS proxy, which operates on the entire data stream (See IETF rfc2817).
        String prompt,

  //
      };
  //
  private final Supplier<ProxySelector> proxySelector;
    if (!(targetServerAddress instanceof InetSocketAddress)) {
  // acl Safe_ports port 488
    if (proxySelector == null) {
import com.google.common.annotations.VisibleForTesting;
        String protocol,
import java.net.Authenticator;
  // refresh_pattern -i (/cgi-bin/|\?) 0 0% 0
import io.grpc.HttpConnectProxiedSocketAddress;


      return Authenticator.requestPasswordAuthentication(
   * {@link ProxyDetectorImpl.AuthenticationProvider} to detect proxy parameters.
      log.log(Level.FINE, "proxy selector is null, so continuing without proxy lookup");
  }
  // The instructions below assume Squid 3.5.23 and a recent

 * Unless required by applicable law or agreed to in writing, software
  private static final Supplier<ProxySelector> DEFAULT_PROXY_SELECTOR =
      resolvedProxyAddr = new InetSocketAddress(resolvedAddress, proxyAddr.getPort());
  private ProxiedSocketAddress detectProxy(InetSocketAddress targetAddr) throws IOException {
              host,
  // Make the file readable to squid:
            null);
      uri =
  /**
            PROXY_SCHEME,
 *
  /**
    }
  // acl Safe_ports port 1025-65535
          new URI(
      return null;
  // $ sudo tail -f /var/log/squid/access.log
  // acl SSL_ports port 443
  //
  //
    String promptString = "";
    URI uri;
    }
  // http_access deny !Safe_ports
    PasswordAuthentication auth =
    } else {
 * A utility class that detects proxies using {@link ProxySelector} and detects authentication
      URL url = null;
import java.net.InetAddress;

import java.net.URI;
  // refresh_pattern . 0 20% 4320
import javax.annotation.Nullable;
              null, /* path */
import java.net.URL;
  //
  // try to communicate with grpc-test.sandbox.googleapis.com:443.

  static final String PROXY_SCHEME = "https";
    if (auth == null) {
  // http_port 3128
  // acl Safe_ports port 280
  }

class ProxyDetectorImpl implements ProxyDetector {
    PasswordAuthentication requestPasswordAuthentication(
        .setPassword(auth.getPassword() == null ? null : new String(auth.getPassword()))
  // $ sudo /etc/init.d/squid restart
  // http_access deny manager
  // acl Safe_ports port 591
    HttpConnectProxiedSocketAddress.Builder builder =
import java.util.logging.Logger;
      new Supplier<ProxySelector>() {
import java.io.IOException;
    Proxy proxy = proxies.get(0);
      Supplier<ProxySelector> proxySelector,
          "Failed to construct URI for proxy lookup, proceeding without proxy",
    }
        .setTargetAddress(targetAddr)
 *
        int port,
   * This interface makes unit testing easier by avoiding direct calls to static methods.
import java.net.SocketAddress;

  // To validate this code: set up a local squid proxy instance, and
    return builder
import static com.google.common.base.Preconditions.checkNotNull;
/*
 * distributed under the License is distributed on an "AS IS" BASIS,
        String scheme);

      AuthenticationProvider authenticationProvider) {


  interface AuthenticationProvider {
            "failed to create URL for Authenticator: {0} {1}", new Object[] {protocol, host});
      return null;
  private static final Logger log = Logger.getLogger(ProxyDetectorImpl.class.getName());
 * Copyright 2017 The gRPC Authors
  // auth_param basic credentialsttl 2 hours
    final InetSocketAddress resolvedProxyAddr;
            proxyAddr.getPort(),
    try {
        // let url be null
  // Run this command and follow the instructions to set up a user/pass:
import java.net.PasswordAuthentication;
      log.log(
            proxyAddr.getAddress(),
  // Restart squid:
  // refresh_pattern ^ftp: 1440 20% 10080
    if (proxy.type() == Proxy.Type.DIRECT) {
            Level.WARNING,
 * You may obtain a copy of the License at
        authenticationProvider.requestPasswordAuthentication(
   */
  // http_access deny all
   * A proxy selector that uses the global {@link ProxySelector#getDefault()} and
    @Override
  // In both cases, start the JVM with -Dhttps.proxyHost=127.0.0.1 -Dhttps.proxyPort=3128 to
    }
  public ProxyDetectorImpl() {
 * you may not use this file except in compliance with the License.
   */
      } catch (MalformedURLException e) {
  // It may be helpful to monitor the squid access logs:
  // Testing with curl, no password:
}
import io.grpc.ProxiedSocketAddress;
    } catch (final URISyntaxException e) {
          host, addr, port, protocol, prompt, scheme, url, Authenticator.RequestorType.PROXY);
import io.grpc.ProxyDetector;
  }
        String host, InetAddress addr, int port, String protocol, String prompt, String scheme) {

  // $ sudo htpasswd -c /etc/squid/passwd myuser1
      log.warning("More than 1 proxy detected, gRPC will select the first one");
  ProxyDetectorImpl(
 *
  // acl CONNECT method CONNECT
  // version of Debian.
  @VisibleForTesting
  // refresh_pattern ^gopher: 1440 0% 1440
 * Licensed under the Apache License, Version 2.0 (the "License");
    if (proxyAddr.isUnresolved()) {
    this(DEFAULT_PROXY_SELECTOR, DEFAULT_AUTHENTICATOR);
 * limitations under the License.
  //
  // auth_param basic realm Squid proxy-caching web server

 * See the License for the specific language governing permissions and
    List<Proxy> proxies = proxySelector.select(uri);

  public ProxiedSocketAddress proxyFor(SocketAddress targetServerAddress) throws IOException {
      }
  // acl Safe_ports port 777
    InetSocketAddress proxyAddr = (InetSocketAddress) proxy.address();
          Level.WARNING,
        url = new URL(protocol, host, port, "");
      return null;
  // $ sudo chmod 644 /etc/squid/passwd
        .build();
  // Do not hard code a ProxySelector because the global default ProxySelector can change
    String host = targetAddr.getHostString();
  // $ sudo /etc/init.d/squid restart
  // Testing with curl, with password:
import java.net.URISyntaxException;
  // WARNING: THESE CONFIGS HAVE NOT BEEN REVIEWED FOR SECURITY, DO
              null, /* query */
        HttpConnectProxiedSocketAddress.newBuilder()
  // configure the proxy. For passwords, use java.net.Authenticator.setDefault().
    // We don't have it because we are avoiding the full handshake.
  // NOT USE OUTSIDE OF TESTING. COMMENT OUT THIS WARNING TO
  //
    }
  // auth_param basic program /usr/lib/squid3/basic_ncsa_auth /etc/squid/passwd
  private static final AuthenticationProvider DEFAULT_AUTHENTICATOR = new AuthenticationProvider() {
package io.grpc.internal;
  //
  // http_access allow localhost
    }
          e);
  // $ curl -U myuser1:pass1 -x http://localhost:3128 -L grpc.io
              targetAddr.getPort(),
        .setProxyAddress(resolvedProxyAddr);
              PROXY_SCHEME,
 *     http://www.apache.org/licenses/LICENSE-2.0
  //
  // acl Safe_ports port 80
import java.net.MalformedURLException;
  // acl Safe_ports port 21
        InetAddress addr,
  // acl Safe_ports port 443
  }
      resolvedProxyAddr = proxyAddr;
        String host,
  // myuser1 <your password here>
  // TestService.EmptyCall RPC.
 *
              null /* fragment */);
    public PasswordAuthentication requestPasswordAuthentication(
    this.proxySelector = checkNotNull(proxySelector);
import java.util.logging.Level;
    ProxySelector proxySelector = this.proxySelector.get();
    }
      InetAddress resolvedAddress = InetAddress.getByName(proxyAddr.getHostName());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
          return ProxySelector.getDefault();
  @Override
      return null;
  // acl ncsa_users proxy_auth REQUIRED
import java.net.Proxy;
import com.google.common.base.Supplier;


    return detectProxy((InetSocketAddress) targetServerAddress);
        log.log(
        }
