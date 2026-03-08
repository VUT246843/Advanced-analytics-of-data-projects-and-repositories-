public final class SslSocketFactoryChannelCredentials {

    private final SSLSocketFactory factory;

    public io.grpc.ChannelCredentials withoutBearerTokens() {
  private SslSocketFactoryChannelCredentials() {}

 * you may not use this file except in compliance with the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
    }
    }
 *     http://www.apache.org/licenses/LICENSE-2.0

      return factory;
import com.google.common.base.Preconditions;
  static final class ChannelCredentials extends io.grpc.ChannelCredentials {
/** A credential with full control over the SSLSocketFactory. */
}

 * distributed under the License is distributed on an "AS IS" BASIS,
  }
 * Copyright 2020 The gRPC Authors
      return this;
    }
    private ChannelCredentials(SSLSocketFactory factory) {
 * Unless required by applicable law or agreed to in writing, software
    public SSLSocketFactory getFactory() {
 * See the License for the specific language governing permissions and
  // Hide implementation detail of how these credentials operate

  }

 * Licensed under the Apache License, Version 2.0 (the "License");
 */
  public static io.grpc.ChannelCredentials create(SSLSocketFactory factory) {
 * limitations under the License.
 *
package io.grpc.okhttp;
      this.factory = Preconditions.checkNotNull(factory, "factory");

@ExperimentalApi("There is no plan to make this API stable, given transport API instability")
 * You may obtain a copy of the License at
    return new ChannelCredentials(factory);
/*
    @Override
 *
import javax.net.ssl.SSLSocketFactory;
import io.grpc.ExperimentalApi;
