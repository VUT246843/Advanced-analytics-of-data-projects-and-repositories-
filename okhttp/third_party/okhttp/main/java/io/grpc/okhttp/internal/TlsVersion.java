 * limitations under the License.
  TLS_1_3("TLSv1.3"), // 2016.
 * You may obtain a copy of the License at

 * Unless required by applicable law or agreed to in writing, software
 * Forked from OkHttp 2.5.0

 *
    }

 */
  private TlsVersion(String javaName) {
    } else  if ("SSLv3".equals(javaName)) {
 *      http://www.apache.org/licenses/LICENSE-2.0
/*
 */
      return TLS_1_3;

/*
 * Licensed under the Apache License, Version 2.0 (the "License");
 */
  final String javaName;
 * See the License for the specific language governing permissions and
    } else if ("TLSv1.1".equals(javaName)) {
 * {@link SSLSocket#setEnabledProtocols}.
      return TLS_1_0;
 * you may not use this file except in compliance with the License.
      return SSL_3_0;
    if ("TLSv1.3".equals(javaName)) {
 *
 *
  }
    this.javaName = javaName;

      return TLS_1_2;

    } else if ("TLSv1".equals(javaName)) {
  ;

 * Copyright (C) 2014 Square, Inc.
  }
import javax.net.ssl.SSLSocket;
public enum TlsVersion {
 * Versions of TLS that can be offered when negotiating a secure socket. See
    throw new IllegalArgumentException("Unexpected TLS version: " + javaName);
  public static TlsVersion forJavaName(String javaName) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      return TLS_1_1;
    } else if ("TLSv1.2".equals(javaName)) {
}
  TLS_1_0("TLSv1"),   // 1999.
package io.grpc.okhttp.internal;
    return javaName;
  TLS_1_2("TLSv1.2"), // 2008.
  SSL_3_0("SSLv3"),   // 1996.
  }
  public String javaName() {
 * distributed under the License is distributed on an "AS IS" BASIS,
  TLS_1_1("TLSv1.1"), // 2006.
/**
