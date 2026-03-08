 * See the License for the specific language governing permissions and
    SocketAddress unusedAddress = new InetSocketAddress(0);
import java.net.InetSocketAddress;
 * Copyright 2021 The gRPC Authors
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      throws IOException {
  public Socket createSocket() throws IOException {
 *
  private final LocalSocketAddress localSocketAddress;
  @Override
  public Socket createSocket(String host, int port) throws IOException {
import java.net.InetAddress;
import java.net.Socket;
class UdsSocketFactory extends SocketFactory {
 *
/**
  @Override
  @Override
    localSocketAddress = new LocalSocketAddress(path, namespace);

  @Override
  }
 *     http://www.apache.org/licenses/LICENSE-2.0
    return createAndConnect();
      throws IOException {

  public Socket createSocket(InetAddress host, int port) throws IOException {
  public Socket createSocket(InetAddress address, int port, InetAddress localAddress, int localPort)

 */
 * gRPC channels with an underlying Unix Domain Socket transport.
 * limitations under the License.
  }
import android.net.LocalSocketAddress;
    return createAndConnect();
import java.net.SocketAddress;
/*

  @Override
 * Unless required by applicable law or agreed to in writing, software
  }


    return socket;
  private Socket createAndConnect() throws IOException {
 * you may not use this file except in compliance with the License.
    return new UdsSocket(localSocketAddress);

  }
    Socket socket = create();
    socket.connect(unusedAddress);
  public Socket createSocket(String host, int port, InetAddress localHost, int localPort)
  }
  }

 * A SocketFactory that produces {@link UdsSocket} instances. This is used to provide support for
    return create();
  public UdsSocketFactory(String path, Namespace namespace) {


    return createAndConnect();
 * Licensed under the Apache License, Version 2.0 (the "License");
 * distributed under the License is distributed on an "AS IS" BASIS,

    return createAndConnect();
import java.io.IOException;
import javax.net.SocketFactory;
  }
package io.grpc.android;
 */
}
  private Socket create() {
  }
import android.net.LocalSocketAddress.Namespace;

 *
