   * @param namespace the type of the namespace that the path belongs to.
public final class UdsChannelBuilder {
  private UdsChannelBuilder() {}
      // work even if IPv4 is unavailable, as the DNS resolver doesn't need working IPv4 to parse an
@ExperimentalApi("A stopgap. Not intended to be stabilized")
 * Copyright 2021 The gRPC Authors

 * See the License for the specific language governing permissions and
import io.grpc.ChannelCredentials;
    } catch (NoSuchMethodException e) {
      // Target 'dns:///127.0.0.1' is unused, but necessary as an argument for OkHttpChannelBuilder.
 *
    try {
  @SuppressWarnings("rawtypes")
      // TLS is unsupported because Conscrypt assumes the platform Socket implementation to improve
   * Returns a channel to the UDS endpoint specified by the file-path.
          .invoke(null, "dns:///127.0.0.1", InsecureChannelCredentials.create());

package io.grpc.android;
    } catch (ClassNotFoundException e) {
    }
      OKHTTP_CHANNEL_BUILDER_CLASS
          .asSubclass(ManagedChannelBuilder.class);
   */
          .invoke(builder, new UdsSocketFactory(path, namespace));
      throw new UnsupportedOperationException("OkHttpChannelBuilder not found on the classpath");
    if (OKHTTP_CHANNEL_BUILDER_CLASS == null) {
import android.net.LocalSocketAddress.Namespace;
 * Creates a UDS channel by passing in a specialized SocketFactory into an OkHttpChannelBuilder. The
/**

          .getMethod("socketFactory", SocketFactory.class)
 * Unless required by applicable law or agreed to in writing, software
import io.grpc.internal.GrpcUtil;
 */
 * UdsSockets produced by this factory communicate over Android's LocalSockets.
}

import javax.net.SocketFactory;
import java.lang.reflect.InvocationTargetException;
import io.grpc.InsecureChannelCredentials;
      return builder.proxyDetector(GrpcUtil.NOOP_PROXY_DETECTOR);
      return Class.forName("io.grpc.okhttp.OkHttpChannelBuilder")
 * <p>Example Usage <code>
   *
 *
  }
    }
    }
 * limitations under the License.
      throw new RuntimeException("Failed to create OkHttpChannelBuilder", e);
    try {
 *
 * return non-IP SocketAddress types. The hack simply ignores the name resolver results and connects
 *
 * You may obtain a copy of the License at
 *   stub = MyService.newStub(channel);
    } catch (IllegalAccessException e) {
 *
 * </code>
      throw new RuntimeException("Failed to create OkHttpChannelBuilder", e);
 *     Namespace.FILESYSTEM).build();
  @Nullable
 * a `unix:` name resolver when possible.
 * distributed under the License is distributed on an "AS IS" BASIS,
 */
import io.grpc.ExperimentalApi;
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
 * <p>This class uses a safe-for-production hack to workaround NameResolver's inability to safely
      throw new RuntimeException("Failed to create OkHttpChannelBuilder", e);

      // IPv4 address. Unavailable IPv4 fails when we connect(), not at resolution time.
import io.grpc.ManagedChannelBuilder;
  /**
 *     http://www.apache.org/licenses/LICENSE-2.0
    } catch (InvocationTargetException e) {
          .getMethod("forTarget", String.class, ChannelCredentials.class)
 * to the UDS name provided during construction instead. This class is expected to be replaced with
import javax.annotation.Nullable;
  @SuppressWarnings("rawtypes")
  private static Class<? extends ManagedChannelBuilder> findOkHttp() {

      findOkHttp();
   * @param path unix file system path to use for Unix Domain Socket.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *   Channel channel = UdsChannelBuilder.forPath("/data/data/my.app/app.socket",
      ManagedChannelBuilder<?> builder = OKHTTP_CHANNEL_BUILDER_CLASS.cast(o);
  public static ManagedChannelBuilder<?> forPath(String path, Namespace namespace) {
      // An IP address is used instead of localhost to avoid a DNS lookup (see #11442). This should
      return null;
  private static final Class<? extends ManagedChannelBuilder> OKHTTP_CHANNEL_BUILDER_CLASS =
/*
 * you may not use this file except in compliance with the License.
      // performance by using the file descriptor directly.
      Object o = OKHTTP_CHANNEL_BUILDER_CLASS
