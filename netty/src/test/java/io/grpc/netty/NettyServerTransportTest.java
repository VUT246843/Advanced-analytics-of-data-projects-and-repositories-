  public void unknownException() {
 * Unless required by applicable law or agreed to in writing, software
import org.junit.runner.RunWith;
    assertThat(getLogLevel(e)).isEqualTo(Level.INFO);
  @Test
  @Test


package io.grpc.netty;
  public void ioException_nullMessage() {
        "An existing connection was forcibly closed by the remote host")));
import static org.junit.Assert.assertNull;
    NativeIoException fakeNativeIoException = new NativeIoException();
  }
    class ExtendedIoException extends IOException {}
    IOException e = new IOException();
    assertEquals(Level.FINE, getLogLevel(new IOException(
    class NativeIoException extends IOException {}
import static org.junit.Assert.assertEquals;
    assertNull(e.getMessage());
 * Licensed under the Apache License, Version 2.0 (the "License");

/*
    assertThat(e.getMessage()).isNull();
 * limitations under the License.

}
    assertThat(getLogLevel(fakeNativeIoException)).isEqualTo(Level.FINE);
    assertEquals(Level.FINE, getLogLevel(e));
@RunWith(JUnit4.class)


  @Test

import java.io.IOException;

import java.util.logging.Level;
  public void fakeNettyNativeIoException() {
  public void ioException() {
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * You may obtain a copy of the License at
  }
  }
    ExtendedIoException e = new ExtendedIoException();
 *
 */
import static io.grpc.netty.NettyServerTransport.getLogLevel;
public class NettyServerTransportTest {
 *     http://www.apache.org/licenses/LICENSE-2.0
import org.junit.Test;
 * you may not use this file except in compliance with the License.
  }
import static com.google.common.truth.Truth.assertThat;

 *


import org.junit.runners.JUnit4;
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Test
    assertEquals(Level.FINE, getLogLevel(new SocketException("Connection reset")));
  public void socketException() {
    assertEquals(Level.FINE, getLogLevel(new IOException("Connection reset by peer")));
    assertEquals(Level.INFO, getLogLevel(new Exception()));
  }
 * Copyright 2017 The gRPC Authors

import java.net.SocketException;
  public void extendedIoException() {
 * See the License for the specific language governing permissions and
  @Test
 *
