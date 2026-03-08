        .build();
}
        .setProxyAddress(proxyAddress)
    assertNotEquals(address1.hashCode(), address2.hashCode());

  public void toStringContainsHeaders() {
                .build())
        .setProxyAddress(proxyAddress)
    HttpConnectProxiedSocketAddress address = HttpConnectProxiedSocketAddress.newBuilder()
                .setProxyAddress(proxyAddress)
        .setProxyAddress(proxyAddress)
  private final InetSocketAddress targetAddress = 
/*
  public void multipleHeadersSupported() {

        .setHeaders(headers)
                .setTargetAddress(targetAddress)
  }
        () -> HttpConnectProxiedSocketAddress.newBuilder()
    assertThat(address.getHeaders()).containsEntry("X-Header-1", "value1");
        .build();

    headers2.put("header", "value2");
            HttpConnectProxiedSocketAddress.newBuilder()
    Map<String, String> headers = new HashMap<>();
    assertThat(toString).contains("hasPassword=true");



package io.grpc;



  @Test
    assertThat(address.getHeaders()).containsEntry("X-Header-3", "value3");
      InetSocketAddress.createUnresolved("example.com", 443);
        .setPassword("secret")
        .setTargetAddress(targetAddress)
        .setProxyAddress(proxyAddress)
  public void hashCodeDependsOnHeaders() {
        .setTargetAddress(targetAddress)
        .setTargetAddress(targetAddress)
 * you may not use this file except in compliance with the License.
    assertThat(address.getPassword()).isNull();
                .build(),
                .setUsername("user")
    headers.put("X-Test", "test-value");


                .setHeaders(differentHeaders)
    assertThat(address.getHeaders()).containsEntry("X-Custom-Header", "custom-value");
                .setUsername("user")
 */
    assertThat(address.getTargetAddress()).isEqualTo(targetAddress);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        .build();
        .setTargetAddress(targetAddress)
    assertThat(address.getProxyAddress()).isEqualTo(proxyAddress);
  }
        .setHeaders(headers1)
        .setHeaders(headers2)
import java.util.Map;
 * limitations under the License.
    assertThrows(UnsupportedOperationException.class,
        .build();
    headers1.put("header", "value");
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(address.getHeaders()).hasSize(2);
        .build();
    Map<String, String> headers = new HashMap<>();
    String toString = address.toString();
        .setUsername("user")

                .setTargetAddress(targetAddress)
            HttpConnectProxiedSocketAddress.newBuilder()
                .setPassword("pass")
import java.util.Collections;
    assertThat(address.getHeaders()).isEmpty();
    headers.put("X-Header-2", "value2");

  private final InetSocketAddress proxyAddress = 

  public void returnedHeadersAreUnmodifiable() {
            HttpConnectProxiedSocketAddress.newBuilder()


        .addEqualityGroup(
  public void buildWithEmptyHeaders() {
    HttpConnectProxiedSocketAddress address = HttpConnectProxiedSocketAddress.newBuilder()
                .setProxyAddress(proxyAddress)
        .build();
    headers.put("key", "value");

    assertThat(address.getProxyAddress()).isEqualTo(proxyAddress);
    Map<String, String> headers2 = new HashMap<>();
    assertThat(address.getUsername()).isNull();
        .setHeaders(Collections.emptyMap())
    headers1.put("header", "value1");
import static com.google.common.truth.Truth.assertThat;

  public void buildWithAllFields() {
    Map<String, String> headers = new HashMap<>();
    HttpConnectProxiedSocketAddress address = HttpConnectProxiedSocketAddress.newBuilder()
  }
  @Test

        .setProxyAddress(proxyAddress)
import static org.junit.Assert.assertThrows;

  }
    HttpConnectProxiedSocketAddress address = HttpConnectProxiedSocketAddress.newBuilder()
        .build();
    assertThat(address.getTargetAddress()).isEqualTo(targetAddress);
    assertThat(address.getPassword()).isEqualTo("pass");
        .testEquals();

    assertThat(toString).contains("hasPassword=false");

                .setProxyAddress(proxyAddress)
    assertThat(toString).doesNotContain("secret");
                .setTargetAddress(targetAddress)
  @Test
    assertThat(toString).contains("headers");
        .setProxyAddress(proxyAddress)
  }
    assertThat(address.getUsername()).isEqualTo("user");
  }
        .setProxyAddress(proxyAddress)
        .setProxyAddress(proxyAddress)
        .build();

    Map<String, String> headers = new HashMap<>();
@RunWith(JUnit4.class)
                .setHeaders(headers2)
                .build())
  @Test
 * distributed under the License is distributed on an "AS IS" BASIS,
    Map<String, String> differentHeaders = new HashMap<>();
        .setTargetAddress(targetAddress)
    HttpConnectProxiedSocketAddress address = HttpConnectProxiedSocketAddress.newBuilder()
 *
        .setHeaders(headers)

                .setTargetAddress(targetAddress)
    differentHeaders.put("different", "header");
  @Test
 * See the License for the specific language governing permissions and
    Map<String, String> headers1 = new HashMap<>();

        () -> address.getHeaders().put("newKey", "newValue"));


            .setHeaders(null)
  }
  public void buildWithoutOptionalFields() {
        .setTargetAddress(targetAddress)
                .setPassword("pass")
    Map<String, String> headers1 = new HashMap<>();
    assertThat(toString).contains("X-Test");

                .build())
 *
        .setTargetAddress(targetAddress)
    assertThat(address.getHeaders()).isEmpty();
                .setPassword("pass")
    headers.put("key1", "value1");

import org.junit.runners.JUnit4;
        .setHeaders(headers)
            .setTargetAddress(targetAddress)
  }
  }
        .build();
    headers.put("X-Custom-Header", "custom-value");
  @Test
import java.net.InetAddress;
                .setHeaders(headers1)
 * Unless required by applicable law or agreed to in writing, software
        .addEqualityGroup(
  public void toStringWithoutPassword() {
    headers.put("key2", "value2");
    headers.put("X-Header-1", "value1");

  }
import java.net.InetSocketAddress;
        .setTargetAddress(targetAddress)

import com.google.common.testing.EqualsTester;
  public void equalsAndHashCode() {
 *

  @Test
        .setUsername("user")
        .build();
  @Test
        .setProxyAddress(proxyAddress)
    HttpConnectProxiedSocketAddress address = HttpConnectProxiedSocketAddress.newBuilder()

 *     http://www.apache.org/licenses/LICENSE-2.0
        .setHeaders(headers)
  @Test
    assertThat(address.getHeaders()).containsEntry("Proxy-Authorization", "Bearer token");

        .setTargetAddress(targetAddress)
      new InetSocketAddress(InetAddress.getLoopbackAddress(), 8080);
    assertThrows(NullPointerException.class,
    headers.put("Proxy-Authorization", "Bearer token");
    HttpConnectProxiedSocketAddress address = HttpConnectProxiedSocketAddress.newBuilder()
        .setProxyAddress(proxyAddress)
    assertThat(address.getHeaders()).containsEntry("X-Header-2", "value2");
    new EqualsTester()
    HttpConnectProxiedSocketAddress address = HttpConnectProxiedSocketAddress.newBuilder()
    assertThat(address.getHeaders()).doesNotContainKey("key2");
  public void nullHeadersThrowsException() {
import org.junit.Test;
    assertThat(address.getHeaders()).containsEntry("key1", "value1");
  @Test

    assertThat(address.getHeaders()).hasSize(1);
                .setProxyAddress(proxyAddress)
  }
public class HttpConnectProxiedSocketAddressTest {
        .setHeaders(headers)

            .build());
 * Copyright 2025 The gRPC Authors
    HttpConnectProxiedSocketAddress address2 = HttpConnectProxiedSocketAddress.newBuilder()
    assertThat(address.getHeaders()).hasSize(3);
import org.junit.runner.RunWith;
  @Test
        .setTargetAddress(targetAddress)
    Map<String, String> headers2 = new HashMap<>();
    headers.put("X-Header-3", "value3");

    headers2.put("header", "value");
        .addEqualityGroup(
    HttpConnectProxiedSocketAddress address1 = HttpConnectProxiedSocketAddress.newBuilder()
    Map<String, String> headers = new HashMap<>();
import static org.junit.Assert.assertNotEquals;
                .setUsername("user")
            HttpConnectProxiedSocketAddress.newBuilder()
        .setPassword("pass")
import java.util.HashMap;
 * You may obtain a copy of the License at
            .setProxyAddress(proxyAddress)
    String toString = address.toString();
  public void headersAreImmutable() {

