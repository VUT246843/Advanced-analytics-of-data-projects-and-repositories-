    IPV4,
import java.io.IOException;
   * Picks a port that is not used right at this moment.
import com.google.protobuf.MessageLite;
    IPV6,
  enum AddressType {
    List<SocketAddress> v6addresses = new ArrayList<>();
    if (expected == null || actual == null) {
   * creating new sockets without a specific port.
    }
        Assert.assertEquals(expected.toString(), actual.toString());
    } else {
        // This assertEquals should always complete.
      }
 */
        Assert.fail("Messages not equal, but assertEquals didn't throw");

  }
package io.grpc.testing.integration;
      ServerSocket serverSocket = new ServerSocket(0);
 * You may obtain a copy of the License at
      throw new RuntimeException(e);
      Assert.assertEquals(expected, actual);
      = Metadata.Key.of("x-grpc-test-echo-initial", Metadata.ASCII_STRING_MARSHALLER);
  /** Assert that two messages are equal, producing a useful message if not. */
import java.util.List;
    return v6addresses;
      int port = serverSocket.getLocalPort();
      Assert.assertEquals(expected, actual);
  }
    InetAddress[] addresses = InetAddress.getAllByName(InetAddress.getLocalHost().getHostName());
   */
      if (address.getAddress().length == 4) {

  public static void assertEquals(List<? extends MessageLite> expected,
import org.junit.Assert;
    InetAddress[] addresses = InetAddress.getAllByName(InetAddress.getLocalHost().getHostName());
  }
  @SuppressWarnings("LiteProtoToString")
      serverSocket.close();

  }
    if (expected == null || actual == null) {

    }
    } else if (expected.size() != actual.size()) {

 * you may not use this file except in compliance with the License.
        Assert.assertEquals(expected, actual);
/**
        v6addresses.add(new java.net.InetSocketAddress(address, port));

      Metadata.Key.of(
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    IPV4_IPV6
 * Utility methods to support integration testing.
  static List<SocketAddress> getV6Addresses(int port) throws UnknownHostException {

import java.net.SocketAddress;
  public static final Metadata.Key<byte[]> ECHO_TRAILING_METADATA_KEY
      List<? extends MessageLite> actual) {
      Assert.assertEquals(expected, actual);
          ProtoLiteUtils.metadataMarshaller(StringValue.getDefaultInstance()));
  public static final Metadata.Key<StringValue> METADATA_KEY =
}
    for (InetAddress address : addresses) {
  /**
import io.grpc.protobuf.lite.ProtoLiteUtils;
 *
  public static void assertEquals(MessageLite expected, MessageLite actual) {
import java.util.ArrayList;
        // But if it doesn't, then this should.
      if (!expected.equals(actual)) {

    return null; // means it is v6 only
 */
public class Util {
  static SocketAddress getV4Address(int port) throws UnknownHostException {
   * Warning: Not thread safe. May see "BindException: Address already in use: bind" if using the
        assertEquals(expected.get(i), actual.get(i));
import java.net.UnknownHostException;
import com.google.common.annotations.VisibleForTesting;
import java.net.ServerSocket;
import java.net.InetAddress;
  }
  }
      for (int i = 0; i < expected.size(); i++) {
import com.google.protobuf.StringValue;
      }
 * See the License for the specific language governing permissions and
          "google.protobuf.StringValue" + Metadata.BINARY_HEADER_SUFFIX,
  public static final Metadata.Key<String> ECHO_INITIAL_METADATA_KEY
 *
import io.grpc.Metadata;
 *     http://www.apache.org/licenses/LICENSE-2.0
    }
 * Copyright 2014 The gRPC Authors

  @VisibleForTesting
    } catch (IOException e) {
      }
 * limitations under the License.
    } else {
 * Licensed under the Apache License, Version 2.0 (the "License");

 *
  /** Assert that two lists of messages are equal, producing a useful message if not. */
      }
      return port;
  public static int pickUnusedPort() {
    }
      = Metadata.Key.of("x-grpc-test-echo-trailing-bin", Metadata.BINARY_BYTE_MARSHALLER);
/*
    for (InetAddress address : addresses) {
        return new java.net.InetSocketAddress(address, port);
      if (address.getAddress().length != 4) {
    }
    try {


 * Unless required by applicable law or agreed to in writing, software
   * returned port to create a new server socket when other threads/processes are concurrently
