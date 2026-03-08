  private static NameResolverRegistry getTestRegistry(String expectedScheme) {
      }
import static org.junit.Assert.fail;

  public void validTargetStartingWithSlash() throws Exception {
    @Override
import java.net.SocketAddress;
 * limitations under the License.
 *
  }
    protected int priority() {
        "127.0.0.1:1234",
        "defaultscheme:///%5B::1%5D:1234",
          .checkAddressTypes(Collections.singleton(CustomSocketAddress.class));
    testValidTarget(
  @Test
      return expectedScheme;
      assertThat(e)
        "/target",
            .setPath("/foo.googleapis.com:8080")
            .build());
  }
      ManagedChannelImplBuilder.ResolvedNameResolver resolved =
 * Unless required by applicable law or agreed to in writing, software
    }
            .setHost("")
  @Test
  @Test
      ManagedChannelImplBuilder.getNameResolverProviderRfc3986(
    }
    final URI uri;
    testInvalidTarget("defaultscheme:///[invalid]");

        Uri.newBuilder().setScheme("dns").setHost("").setPath("/[::1]:1234").build());
            .setScheme("scheme")
    testInvalidTarget("dns://[::1%eth0]:53/host");
    public String getDefaultScheme() {


 * Licensed under the Apache License, Version 2.0 (the "License");
    }
  }

 *     http://www.apache.org/licenses/LICENSE-2.0
    }
    @Override
    } catch (IllegalArgumentException e) {
      fail("Should fail");
  public void invalidUnescapedSquareBracketsInRfc3986UriQuery() {
    testValidTarget(
    NameResolverRegistry nameResolverRegistry = getTestRegistry(expectedUri.getScheme());
 *
    testInvalidTarget("defaultscheme://8.8.8.8/host#section[1]");
      ManagedChannelImplBuilder.getNameResolverProviderRfc3986(
  @Test

  private static class FakeNameResolver extends NameResolver {
        "dns:///127.0.0.1:1234",
  public void validTargetProviderAddrTypesNotSupported() {
  }
  private static class CustomSocketAddress extends SocketAddress {}
  private static class FakeNameResolverProvider extends NameResolverProvider {
  @Test
  public void validIpv6AuthorityTarget() throws Exception {
      fail("Should have failed, but got resolver provider " + nameResolverProvider);
  @Test
import static io.grpc.internal.UriWrapper.wrap;
        Uri.newBuilder().setScheme("defaultscheme").setHost("").setPath("/[::1]:1234").build());



        "foo.googleapis.com:8080",
    assertThat(resolved.targetUri).isEqualTo(wrap(expectedUri));
    }
        "scheme:///foo.googleapis.com:8080",

  public void validIpv6UriTarget() throws Exception {
        "dns:///127.0.0.1:1234",
    public void shutdown() {}
    testValidTarget(
  }
    testInvalidTarget("dns://8.8.8.8/path?section=[1]");
import org.junit.runners.JUnit4;

import io.grpc.Uri;
    FakeNameResolverProvider nameResolverProvider = new FakeNameResolverProvider(expectedScheme);
import static com.google.common.truth.Truth.assertThat;
            .setHost("")
  }
    testValidTarget(
        Uri.newBuilder().setScheme("defaultscheme").setHost("").setPath("/127.0.0.1:1234").build());
        "defaultscheme:////target",
            .setScheme("defaultscheme")
      return 5;
import io.grpc.NameResolverProvider;
      return true;
    FakeNameResolver(URI uri) {

      FakeNameResolverProvider nameResolverProvider = (FakeNameResolverProvider) resolved.provider;
  }
@RunWith(JUnit4.class)
        "scheme:///foo.googleapis.com:8080",
  public void validIpv4UriTarget() throws Exception {
    NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();
package io.grpc.internal;
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    nameResolverRegistry.register(nameResolverProvider);

import java.util.Collections;
  @Test
    }

    assertThat(resolved.provider).isInstanceOf(FakeNameResolverProvider.class);
  public void validTargetNoProvider() {
        Uri.newBuilder().setScheme("defaultscheme").setHost("").setPath("/[valid]").build());
    }
    }
  public void validTargetWithInvalidDnsName() throws Exception {
 * You may obtain a copy of the License at
  public void validAuthorityTarget() throws Exception {
            .build());
      this.expectedScheme = expectedScheme;
        Uri.newBuilder().setScheme("defaultscheme").setHost("").setPath("//target").build());
  }

  public void invalidUnescapedSquareBracketsInRfc3986UriFragment() {
              "testscheme:///foo.googleapis.com:8080", nameResolverRegistry)

    @Override
          .hasMessageThat()
    NameResolverRegistry nameResolverRegistry = new NameResolverRegistry();
    } catch (IllegalArgumentException e) {
        Uri.newBuilder()
      this.uri = uri;
import java.net.URI;
    ManagedChannelImplBuilder.ResolvedNameResolver resolved =
      // expected
        "[valid]",
        "dns:///%5B::1%5D:1234",
        ManagedChannelImplBuilder.getNameResolverProviderRfc3986(target, nameResolverRegistry);
      return uri.getAuthority();
    testValidTarget(
              "Address types of NameResolver 'testscheme' for "
    NameResolverRegistry nameResolverRegistry = getTestRegistry("testscheme");
        "[::1]:1234",
 * See the License for the specific language governing permissions and
 *
  public void invalidUriTarget() {
  }
public class ManagedChannelImplGetNameResolverRfc3986Test {
      fail("Should fail");
  }
  @Test

    return nameResolverRegistry;
    @Override
      // expected
    testValidTarget(
        return new FakeNameResolver(targetUri);
  }

    testValidTarget(
    public String getServiceAuthority() {
  @Test
          "foo.googleapis.com:8080", nameResolverRegistry);

  public void validIpv4AuthorityTarget() throws Exception {
  }
    @Override
  }
                  + "'testscheme:///foo.googleapis.com:8080' not supported by transport");
import io.grpc.NameResolver;

  }
  }

    FakeNameResolverProvider(String expectedScheme) {
  @Test

  }
    }
  public void invalidIpv6UriTarget() throws Exception {
    try {
 * you may not use this file except in compliance with the License.


  private void testValidTarget(String target, String expectedUriString, Uri expectedUri) {


    try {
      if (expectedScheme.equals(targetUri.getScheme())) {
 */
  private void testInvalidTarget(String target) {
import org.junit.runner.RunWith;
    }
/** Unit tests for ManagedChannelImplBuilder#getNameResolverProviderNew(). */
  public void invalidIpv6UriWithUnescapedScope() {


    NameResolverRegistry nameResolverRegistry = getTestRegistry("dns");
  @Test
  }
    @Override
    public void start(final Listener2 listener) {}
        "defaultscheme:///127.0.0.1:1234",
  @Test
        Uri.newBuilder()
    testInvalidTarget("dns:///[::1]:1234");
    testValidTarget(
 * Copyright 2015 The gRPC Authors

    @Override
import org.junit.Test;
  @Test

    try {
        "defaultscheme:///foo.googleapis.com:8080",
    assertThat(resolved.targetUri.toString()).isEqualTo(expectedUriString);

  public void validUriTarget() throws Exception {
          ManagedChannelImplBuilder.getNameResolverProviderRfc3986(target, nameResolverRegistry);
      return null;
    public NameResolver newNameResolver(URI targetUri, NameResolver.Args args) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
}
  @Test
          .isEqualTo(
    protected boolean isAvailable() {
  }
import io.grpc.NameResolverRegistry;

            .setPath("/foo.googleapis.com:8080")
  @Test
/*
        Uri.newBuilder().setScheme("dns").setHost("").setPath("/127.0.0.1:1234").build());
        "defaultscheme:///%5Bvalid%5D",
    final String expectedScheme;
        "dns:///%5B::1%5D:1234",
  }
    } catch (IllegalArgumentException e) {


