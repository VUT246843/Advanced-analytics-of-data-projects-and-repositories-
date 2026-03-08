 *     http://www.apache.org/licenses/LICENSE-2.0
 * <p>The {@link NameResolver} should invoke the {@link ProxyDetector} retrieved from the {@link
   * resolve it.
}
import javax.annotation.Nullable;

 * underlying transport need to work together.
  @Nullable
 */
 *
 * HttpConnectProxiedSocketAddress} which is returned by the default {@code ProxyDetector}.
   * @param targetServerAddress the target address, which is generally unresolved, because the proxy
 *
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
/*
   *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * NameResolver.Args#getProxyDetector}, and pass the returned {@link ProxiedSocketAddress} to
 * {@link io.grpc.NameResolver}.
 * You may obtain a copy of the License at
   */
 * <p>The default {@code ProxyDetector} uses Java's standard {@link java.net.ProxySelector} and
/**
 * Unless required by applicable law or agreed to in writing, software
 * Netty transport and the OkHttp transport currently only support {@link
   *                            will resolve it.
   *
 *
 * doing so.
 * support whatever type of {@code ProxiedSocketAddress} returned by {@link ProxyDetector}.  The
 * <p>In order for gRPC to use a proxy, {@link NameResolver}, {@link ProxyDetector} and the
   * locally, it should be resolved before it's returned, and this method throws if unable to
 *
   * <p>If the returned {@code ProxiedSocketAddress} contains any address that needs to be resolved
 * {@link java.net.Authenticator} to detect proxies and authentication credentials and produce
 * {@link HttpConnectProxiedSocketAddress}, which is for using an HTTP CONNECT proxy.  A custom
  ProxiedSocketAddress proxyFor(SocketAddress targetServerAddress) throws IOException;
 *
import java.io.IOException;
import java.net.SocketAddress;
 * {@link java.net.SocketAddress}. This class performs network requests to resolve address names,
public interface ProxyDetector {
 * limitations under the License.
 *
 *
   * be used, then return value will be {@code null}.
 * Copyright 2017 The gRPC Authors
  /**
 * you may not use this file except in compliance with the License.

 * See the License for the specific language governing permissions and
 * <p>The {@link ProxiedSocketAddress} is then handled by the transport.  The transport needs to
 * and should only be used in places that are expected to do IO such as the
 * A utility class to detect which proxy, if any, should be used for a given
 * {@code ProxyDetector} can be passed to {@link ManagedChannelBuilder#proxyDetector}.
 * <h1>How Proxies work in gRPC</h1>
 *

 * distributed under the License is distributed on an "AS IS" BASIS,
   * Given a target address, returns a proxied address if a proxy should be used. If no proxy should
package io.grpc;
 * {@link NameResolver.Listener#onAddresses}.  The DNS name resolver shipped with gRPC is already
