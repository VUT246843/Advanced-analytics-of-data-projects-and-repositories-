 * Licensed under the Apache License, Version 2.0 (the "License");
  private SslSocketFactoryServerCredentials() {}
    return new ServerCredentials(factory, Utils.convertSpec(connectionSpec));
/** A credential with full control over the SSLSocketFactory. */
  public static io.grpc.ServerCredentials create(
 *
    public SSLSocketFactory getFactory() {
    }
package io.grpc.okhttp;
 *
    ServerCredentials(SSLSocketFactory factory) {
  static final class ServerCredentials extends io.grpc.ServerCredentials {

import javax.net.ssl.SSLSocketFactory;
    }
    public ConnectionSpec getConnectionSpec() {
  }

    }
      return factory;

  // Hide implementation detail of how these credentials operate
 * Copyright 2022 The gRPC Authors

    }

      this(factory, OkHttpChannelBuilder.INTERNAL_DEFAULT_CONNECTION_SPEC);
      this.factory = Preconditions.checkNotNull(factory, "factory");
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *


 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.ExperimentalApi;
}
 * you may not use this file except in compliance with the License.
  }
    private final SSLSocketFactory factory;
    ServerCredentials(SSLSocketFactory factory, ConnectionSpec connectionSpec) {
  }

    return new ServerCredentials(factory);


 */
import io.grpc.okhttp.internal.ConnectionSpec;
      this.connectionSpec = Preconditions.checkNotNull(connectionSpec, "connectionSpec");
import com.google.common.base.Preconditions;
 * distributed under the License is distributed on an "AS IS" BASIS,
      SSLSocketFactory factory, com.squareup.okhttp.ConnectionSpec connectionSpec) {
      return connectionSpec;
  public static io.grpc.ServerCredentials create(SSLSocketFactory factory) {
/*
public final class SslSocketFactoryServerCredentials {
    private final ConnectionSpec connectionSpec;
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * Unless required by applicable law or agreed to in writing, software
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/1785")
