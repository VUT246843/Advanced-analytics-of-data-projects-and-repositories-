/*
 *     http://www.apache.org/licenses/LICENSE-2.0
  static synchronized boolean isJettyAlpnConfigured() {

        return null;
  /**
    return jettyAlpnUnavailabilityCause;
    return Java9AlpnUnavailabilityCauseHolder.cause;
      try {
      return true;
import javax.net.ssl.SSLContext;
 * Licensed under the Apache License, Version 2.0 (the "License");
  static boolean isJava9AlpnAvailable() {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
 * limitations under the License.
      boolean discard = isJettyNpnConfigured();
      jettyNpnUnavailabilityCause = e;
  static Throwable getJava9AlpnUnavailabilityCause() {
  /** Indicates whether or not the Jetty NPN jar is installed in the boot classloader. */

    @SuppressWarnings("StaticAssignmentOfThrowable")
/**
        SSLEngine engine = context.createSSLEngine();
    } catch (ClassNotFoundException e) {
    if (jettyNpnUnavailabilityCause == null) {
  private static Throwable jettyNpnUnavailabilityCause;
 * See the License for the specific language governing permissions and
  }
        return t;

    return getJava9AlpnUnavailabilityCause() == null;
    return jettyNpnUnavailabilityCause;
        Method getApplicationProtocol = SSLEngine.class.getMethod("getApplicationProtocol");

  }
 *
  private JettyTlsUtil() {
import java.lang.reflect.Method;
 */
  /** Indicates whether or not the Jetty ALPN jar is installed in the boot classloader. */
      return false;
      return true;
  private static class Java9AlpnUnavailabilityCauseHolder {
    static Throwable checkAlpnAvailability() {
 * Unless required by applicable law or agreed to in writing, software
   * Indicates whether Java 9 ALPN is available.
 * Copyright 2015 The gRPC Authors
      boolean discard = isJettyAlpnConfigured();
      return false;
    }
  @SuppressWarnings("StaticAssignmentOfThrowable")
    // This case should be unlikely
  }
      } catch (Throwable t) {
  static synchronized boolean isJettyNpnConfigured() {
    }

    } catch (ClassNotFoundException e) {
    try {
 *
        context.init(null, null, null);
  }
  }
 * you may not use this file except in compliance with the License.
  @SuppressWarnings("StaticAssignmentOfThrowable")
 *
  private static Throwable jettyAlpnUnavailabilityCause;
    try {
  static synchronized Throwable getJettyAlpnUnavailabilityCause() {
  static synchronized Throwable getJettyNpnUnavailabilityCause() {
      @SuppressWarnings("UnusedVariable")
import javax.net.ssl.SSLEngine;
      @SuppressWarnings("UnusedVariable")
    }
 */
}
    }
 * Utility class for determining support for Jetty TLS ALPN/NPN.

        getApplicationProtocol.invoke(engine);


    // This case should be unlikely
        SSLContext context = SSLContext.getInstance("TLS");
final class JettyTlsUtil {
    static final Throwable cause = checkAlpnAvailability();
      Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
      jettyAlpnUnavailabilityCause = e;

package io.grpc.netty;
      Class.forName("org.eclipse.jetty.npn.NextProtoNego", true, null);
      }
  }



  }
    }

    if (jettyAlpnUnavailabilityCause == null) {
