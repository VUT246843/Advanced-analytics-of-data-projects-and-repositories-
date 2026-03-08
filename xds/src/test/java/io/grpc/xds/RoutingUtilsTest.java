            PathMatcher.fromPrefix("/FooService", false),
            Collections.emptyList(), null);
        .isEqualTo(vHost1);
        null);
    List<Route> routes = Collections.emptyList();
        .isTrue();
        Collections.singletonList(
 *
    headers.put(Metadata.Key.of("authority", Metadata.ASCII_STRING_MARSHALLER),
    assertThat(RoutingUtils.matchRoute(routeMatch3, "/FooService/barMethod", headers, random))
            HeaderMatcher.forRange(
    headers.put(Metadata.Key.of("user-agent", Metadata.ASCII_STRING_MARSHALLER), "gRPC-Java");
import io.grpc.xds.VirtualHost.Route.RouteMatch.PathMatcher;
    assertThat(RoutingUtils.matchRoute(routeMatch6, "/FooService/barMethod", headers, random))
        RouteMatch.create(
    RouteMatch routeMatch1 =
        Collections.singletonList("*.googleapis.com"), routes,
    assertThat(RoutingUtils.findVirtualHostForHostName(virtualHosts, hostname))

    RouteMatch routeMatch1 = RouteMatch.create(
    VirtualHost vHost2 = VirtualHost.create("virtualhost02.googleapis.com",
            Collections.emptyList(), null);
        Collections.singletonList(HeaderMatcher.forPresent("user-agent", false, true)), // inverted
 * Unless required by applicable law or agreed to in writing, software
    assertThat(RoutingUtils.matchRoute(routeMatch3, "/FooService/barMethod", headers, random))
 * See the License for the specific language governing permissions and
        ImmutableMap.of());
            HeaderMatcher.forSuffix("custom-key", "value2", false)),
        .isTrue();
            PathMatcher.fromRegEx(Pattern.compile(".*Foo.*")),
        .isFalse();
import io.grpc.xds.internal.Matchers.HeaderMatcher;
        pathMatcher,
        ImmutableMap.of());
        ImmutableMap.of());
        routeMatch8, "/FooService/barMethod", new Metadata(), random)).isTrue();
                "content-length", HeaderMatcher.Range.create(100, 10000), false),
        Collections.singletonList("*"), routes,
    VirtualHost vHost3 = VirtualHost.create("virtualhost03.googleapis.com",
            PathMatcher.fromPath("/FooService/barMethod", false),
  }
    assertThat(RoutingUtils.matchRoute(
            HeaderMatcher.forSafeRegEx("authority", Pattern.compile(".*googleapis.*"), false),
    List<VirtualHost> virtualHosts = Arrays.asList(vHost1, vHost2, vHost3);
        pathMatcher,
 * distributed under the License is distributed on an "AS IS" BASIS,
    headers.put(Metadata.Key.of("grpc-encoding", Metadata.ASCII_STRING_MARSHALLER), "gzip");
    ThreadSafeRandom random = mock(ThreadSafeRandom.class);
}
            HeaderMatcher.forExactValue("content-type", "application/grpc", false)),
import java.util.Arrays;
    assertThat(RoutingUtils.matchRoute(routeMatch2, "/FooService/barMethod", headers, random))
    assertThat(RoutingUtils.matchRoute(routeMatch1, "/FooService/barMethod", headers, random))

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
            HeaderMatcher.forExactValue("custom-key!", "custom-value1,custom-value2", false)),
        .isFalse();
            Collections.emptyList(), null);
    String hostname = "a.googleapis.com";

            HeaderMatcher.forExactValue("grpc-encoding", "gzip", false),
  public void routeMatching_pathOnly() {
    List<VirtualHost> virtualHosts = Arrays.asList(vHost1, vHost2);
         .isEqualTo(vHost1);
        Collections.singletonList("*"), routes,
 * You may obtain a copy of the License at
        .isTrue();
        Arrays.asList(
  @Test
    assertThat(RoutingUtils.matchRoute(routeMatch1, "/fooservice/barmethod", headers, random))
        ImmutableMap.of());
        pathMatcher,
        Collections.singletonList("b.googleapis.com"), routes,
    VirtualHost vHost1 = VirtualHost.create("virtualhost01.googleapis.com",
    RouteMatch routeMatch9 = RouteMatch.create(
        ImmutableMap.of());
  @Test
        .isTrue();


    RouteMatch routeMatch6 = RouteMatch.create(
import org.junit.Test;
    headers.put(Metadata.Key.of("custom-key", Metadata.ASCII_STRING_MARSHALLER), "custom-value1");
    RouteMatch routeMatch5 = RouteMatch.create(
  @Test
  public void routeMatching_withHeaders() {
  public void findVirtualHostForHostName_exactMatchFirst() {
    assertThat(RoutingUtils.findVirtualHostForHostName(virtualHosts, hostname))
        .isTrue();
  }

    ThreadSafeRandom random = mock(ThreadSafeRandom.class);

package io.grpc.xds;
import static com.google.common.truth.Truth.assertThat;
        .isTrue();
        Collections.singletonList(HeaderMatcher.forPresent("user-agent", false, false)),
 * limitations under the License.
    headers.put(Metadata.Key.of("content-length", Metadata.ASCII_STRING_MARSHALLER), "1000");
import io.grpc.xds.VirtualHost.Route;
        "foo.googleapis.com");
        RouteMatch.create(
    VirtualHost vHost2 = VirtualHost.create("virtualhost02.googleapis.com",
        null);

    assertThat(RoutingUtils.matchRoute(routeMatch1, "/FooService/bazMethod", headers, random))
import java.util.Collections;

        Collections.singletonList(
/*
        .isTrue();
    assertThat(RoutingUtils.matchRoute(routeMatch1, "/FooService/barMethod", headers, random))
    assertThat(RoutingUtils.findVirtualHostForHostName(virtualHosts, hostname))
    RouteMatch routeMatch7 = RouteMatch.create(
    List<VirtualHost> virtualHosts = Arrays.asList(vHost1, vHost2, vHost3);
    RouteMatch routeMatch4 = RouteMatch.create(
            HeaderMatcher.forSafeRegEx("authority", Pattern.compile(".*googleapis.*"), true)),
        Collections.singletonList(
  @Test
    VirtualHost vHost3 = VirtualHost.create("virtualhost03.googleapis.com",
        .isEqualTo(vHost1);
            PathMatcher.fromPrefix("/FooService/", true),
    String hostname = "a.googleapis.com";
  }


  }
import org.junit.runner.RunWith;
    Metadata headers = new Metadata();
    Metadata headers = new Metadata();
/** Unit tests for {@link RoutingUtils }. */
        RouteMatch.create(
        pathMatcher,
        null);
import io.grpc.Metadata;

    ThreadSafeRandom random = mock(ThreadSafeRandom.class);
  @Test
import io.grpc.xds.VirtualHost.Route.RouteMatch;
    assertThat(RoutingUtils.matchRoute(routeMatch2, "/FooService/bazMethod", headers, random))
    assertThat(RoutingUtils.matchRoute(routeMatch7, "/FooService/barMethod", headers, random))

        null);
    assertThat(RoutingUtils.matchRoute(routeMatch2, "/BarService/bazMethod", headers, random))
            null);
        Arrays.asList("*.googleapis.com", "b.googleapis.com"), routes,

    RouteMatch routeMatch2 = RouteMatch.create(
  }
        .isFalse();
 *     http://www.apache.org/licenses/LICENSE-2.0
    headers.put(Metadata.Key.of("custom-key", Metadata.ASCII_STRING_MARSHALLER), "custom-value2");

        .isFalse();
        .isFalse();
        .isFalse();
    String hostname = "a.googleapis.com";
        .isFalse();
    VirtualHost vHost1 = VirtualHost.create("virtualhost01.googleapis.com",
        ImmutableMap.of());
    RouteMatch routeMatch2 =
public class RoutingUtilsTest {
            HeaderMatcher.forPrefix("custom-key", "custom-", false),
    RouteMatch routeMatch1 =
        Collections.singletonList(
import org.junit.runners.JUnit4;
        null);
    assertThat(RoutingUtils.matchRoute(routeMatch4, "/FooService/barMethod", headers, random))
        RouteMatch.create(

  }
        Collections.singletonList(
        RouteMatch.create(
    assertThat(RoutingUtils.matchRoute(routeMatch2, "/fooservice/barmethod", headers, random))
        null);
    RouteMatch routeMatch3 = RouteMatch.create(
        Collections.singletonList(HeaderMatcher.forPresent("user-agent", true, true)),
            Collections.emptyList(), null);

        null);

            HeaderMatcher.forExactValue("user-agent", "gRPC-Go", false)), null);
    assertThat(RoutingUtils.matchRoute(routeMatch5, "/FooService/barMethod", headers, random))
  public void findVirtualHostForHostName_preferSuffixDomainOverPrefixDomain() {


    List<Route> routes = Collections.emptyList();
        Collections.singletonList("a.googleapis.*"), routes,
    VirtualHost vHost2 = VirtualHost.create("virtualhost02.googleapis.com",
 *

 * Licensed under the Apache License, Version 2.0 (the "License");
            HeaderMatcher.forExactValue("custom-key", "custom-value1,custom-value2", false)),
  @Test
import java.util.List;
@RunWith(JUnit4.class)

  public void routeMatching_pathOnly_caseInsensitive() {
    PathMatcher pathMatcher = PathMatcher.fromPath("/FooService/barMethod", true);
import com.google.common.collect.ImmutableMap;
        pathMatcher,
        pathMatcher,

 */
        pathMatcher,
        ImmutableMap.of());
 *
    RouteMatch routeMatch2 =
    assertThat(RoutingUtils.matchRoute(routeMatch9, "/FooService/barMethod", headers, random))
    VirtualHost vHost1 = VirtualHost.create("virtualhost01.googleapis.com",
        Arrays.asList("a.googleapis.com", "b.googleapis.com"), routes,
    List<Route> routes = Collections.emptyList();
        pathMatcher,
        pathMatcher,
        .isTrue();

            Collections.emptyList(), null);
  public void findVirtualHostForHostName_asteriskMatchAnyDomain() {
    Metadata headers = new Metadata();
        Collections.singletonList("*"), routes,
            HeaderMatcher.forPresent("user-agent", true, false),
        .isTrue();
import static org.mockito.Mockito.mock;
    RouteMatch routeMatch3 =
        ImmutableMap.of());
 * Copyright 2020 The gRPC Authors
    assertThat(RoutingUtils.matchRoute(routeMatch2, "/FooService/barMethod", headers, random))
            PathMatcher.fromPath("/FooService/barMethod", true),
    RouteMatch routeMatch8 = RouteMatch.create(
import com.google.re2j.Pattern;
 * you may not use this file except in compliance with the License.
