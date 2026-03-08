    return this;
 *
 * you may not use this file except in compliance with the License.
  public BinderClientTransportBuilder setOptions(ClientTransportOptions options) {

    this.serverAddress = checkNotNull(serverAddress);
 *
    this.channelLogger = checkNotNull(channelLogger);
 * See the License for the specific language governing permissions and
 */
import io.grpc.internal.ClientTransportFactory.ClientTransportOptions;
import static com.google.common.base.Preconditions.checkNotNull;
 * Licensed under the Apache License, Version 2.0 (the "License");
        checkNotNull(serverAddress), checkNotNull(options), checkNotNull(channelLogger));
  public BinderClientTransportBuilder setServerAddress(SocketAddress serverAddress) {
    return this;
  }
package io.grpc.binder.internal;
  public BinderClientTransportBuilder setFactory(BinderClientTransportFactory factory) {
import io.grpc.ChannelLogger;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    this.factory = checkNotNull(factory);
    this.options = checkNotNull(options);


  private io.grpc.internal.ClientTransportFactory.ClientTransportOptions options =
  }
/**
 * distributed under the License is distributed on an "AS IS" BASIS,
  public BinderClientTransportBuilder setChannelLogger(ChannelLogger channelLogger) {
 */

 *     http://www.apache.org/licenses/LICENSE-2.0
 * Helps unit tests create {@link BinderClientTransport} instances without having to mention

 * limitations under the License.
  private ChannelLogger channelLogger = new NoopChannelLogger();
  }
 * Unless required by applicable law or agreed to in writing, software
  public BinderClientTransport build() {
}
 * irrelevant details (go/tott/719).


  }
  private SocketAddress serverAddress;
 * Copyright 2025 The gRPC Authors
 *
      new ClientTransportOptions();
    return this;

public class BinderClientTransportBuilder {
    return factory.newClientTransport(
    return this;
  private BinderClientTransportFactory factory;
 * You may obtain a copy of the License at
import java.net.SocketAddress;
import io.grpc.internal.TestUtils.NoopChannelLogger;

/*
  }
