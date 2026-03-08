

      builder.addOption("SO_SNDBUF", socket.getSendBufferSize());
    } catch (SocketException e) {
 *     http://www.apache.org/licenses/LICENSE-2.0
    } catch (SocketException e) {
 */

  static final int CONNECTION_STREAM_ID = 0;
   *         If {@code spec} is not with TLS
    }
 * you may not use this file except in compliance with the License.
import io.grpc.InternalChannelz;
      log.log(Level.SEVERE, "Exception caught while reading socket option", e);
    }
import io.grpc.internal.TransportFrameUtil;
    }
      builder.addOption("SO_REUSEADDR", socket.getReuseAddress());
 * Copyright 2014 The gRPC Authors
      tlsVersions[i] = tlsVersionList.get(i).javaName();
  public static Metadata convertHeaders(List<Header> http2Headers) {
      log.log(Level.SEVERE, "Exception caught while reading socket option", e);
    }
import com.google.errorprone.annotations.CheckReturnValue;
    try {
      log.log(Level.SEVERE, "Exception caught while reading socket option", e);
    return InternalMetadata.newMetadata(convertHeadersToArray(http2Headers));
    }
      builder.addOption("SO_RECVBUF", "channelz_internal_error");
    } catch (Exception e) {
    try {
 * Common utility methods for OkHttp transport.
    InternalChannelz.SocketOptions.Builder builder = new InternalChannelz.SocketOptions.Builder();
  }
  private static final Logger log = Logger.getLogger(Utils.class.getName());

    // Prevents instantiation
   * that of {@link ConnectionSpec} in the current package.
import com.google.common.base.Preconditions;
import io.grpc.okhttp.internal.framed.Header;
        .supportsTlsExtensions(spec.supportsTlsExtensions())
import java.util.logging.Level;
      builder.addOption("IP_TOS", "channelz_internal_error");
    } catch (SocketException e) {
    CipherSuite[] cipherSuites = new CipherSuite[cipherSuiteList.size()];
  static final float DEFAULT_WINDOW_UPDATE_RATIO = 0.5f;
    for (int i = 0; i < tlsVersions.length; i++) {
    } catch (SocketException e) {
   */
      headerValues[i++] = header.name.toByteArray();
import io.grpc.Metadata;

      builder.addOption("SO_KEEPALIVE", socket.getKeepAlive());

    List<com.squareup.okhttp.CipherSuite> cipherSuiteList = spec.cipherSuites();
class Utils {
   * is sent to expand the window.
    }
    } catch (SocketException e) {
 * You may obtain a copy of the License at


  static final int DEFAULT_WINDOW_SIZE = 65535;
      log.log(Level.SEVERE, "Exception caught while reading socket option", e);
  private Utils() {
  private static byte[][] convertHeadersToArray(List<Header> http2Headers) {
  }
      builder.addOption("SO_TIMEOUT", "channelz_internal_error");
import java.util.logging.Logger;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
   */
/**
      log.log(Level.SEVERE, "Exception caught while reading socket option", e);
    try {
      builder.addOption("SO_OOBINLINE", "channelz_internal_error");
    try {
      log.log(Level.SEVERE, "Exception caught while reading socket option", e);
    } catch (SocketException e) {
    return new ConnectionSpec.Builder(spec.isTls())
    for (Header header : http2Headers) {

    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      builder.setSocketOptionTimeoutMillis(socket.getSoTimeout());
 *
      builder.addOption("TCP_NODELAY", "channelz_internal_error");
    for (int i = 0; i < cipherSuites.length; i++) {

    try {
    }
      builder.addOption("SO_REUSEADDR", "channelz_internal_error");
    }
      builder.addOption("SO_LINGER", "channelz_internal_error");

    return TransportFrameUtil.toRawSerializedHeaders(headerValues);
 * limitations under the License.
  static InternalChannelz.SocketOptions getSocketOptions(Socket socket) {
 * See the License for the specific language governing permissions and
    Preconditions.checkArgument(spec.isTls(), "plaintext ConnectionSpec is not accepted");
import java.util.List;
import java.net.Socket;
      builder.addOption("IP_TOS", socket.getTrafficClass());
  @CheckReturnValue
      log.log(Level.SEVERE, "Exception caught while reading socket option", e);
    int i = 0;
   * log the error to the logger and report the value as an error in the response.

      log.log(Level.SEVERE, "Exception caught while reading socket option", e);
    try {
    try {
      builder.addOption("SO_RECVBUF", socket.getReceiveBufferSize());
    try {
 * Unless required by applicable law or agreed to in writing, software
/*
 */
   */

    } catch (SocketException e) {


  }
    return InternalMetadata.newMetadata(convertHeadersToArray(http2Headers));
      builder.addOption("SO_KEEPALIVE", "channelz_internal_error");
 *
    }

   * Converts an instance of {@link com.squareup.okhttp.ConnectionSpec} for a secure connection into
    String[] tlsVersions = new String[tlsVersionList.size()];
        .build();
   * @throws IllegalArgumentException
  /**
}
  /**
      headerValues[i++] = header.value.toByteArray();

      log.log(Level.SEVERE, "Exception caught while reading socket option", e);

      cipherSuites[i] = CipherSuite.valueOf(cipherSuiteList.get(i).name());
import io.grpc.okhttp.internal.ConnectionSpec;
  }
    }
  /**
      builder.setSocketOptionLingerSeconds(socket.getSoLinger());
  }
    List<com.squareup.okhttp.TlsVersion> tlsVersionList = spec.tlsVersions();
      builder.addOption("TCP_NODELAY", socket.getTcpNoDelay());
import io.grpc.okhttp.internal.CipherSuite;
   * The default ratio of window size to initial window size below which a {@code WINDOW_UPDATE}
    try {

    return builder.build();
    }
        .cipherSuites(cipherSuites)
package io.grpc.okhttp;
   *
  }
    } catch (SocketException e) {

      builder.addOption("SO_SNDBUF", "channelz_internal_error");
import io.grpc.InternalMetadata;

      builder.addOption("SO_OOBINLINE", socket.getOOBInline());
  public static Metadata convertTrailers(List<Header> http2Headers) {
import java.net.SocketException;
   * Attempts to capture all known socket options and return the results as a
        .tlsVersions(tlsVersions)
   * {@link InternalChannelz.SocketOptions}. If getting a socket option threw an exception,
    byte[][] headerValues = new byte[http2Headers.size() * 2][];
  static ConnectionSpec convertSpec(com.squareup.okhttp.ConnectionSpec spec) {
