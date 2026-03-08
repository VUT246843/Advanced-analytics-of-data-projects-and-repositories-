 * Adapter from Android's LocalSocket to Socket. This class is only needed by grpc-okhttp, so the
  }

  public int getTrafficClass() {
import java.nio.channels.SocketChannel;
  }
    SocketException se = new SocketException();
  }
  @Override
      throw toSocketException(e);
 * Licensed under the Apache License, Version 2.0 (the "License");
  }


 * distributed under the License is distributed on an "AS IS" BASIS,

    try {
 * unnecessary delays.
  @GuardedBy("this")
    try {
    throw new UnsupportedOperationException("Unsupported operation setReuseAddress()");

package io.grpc.android;
      localSocket.setSendBufferSize(size);
  }
import java.io.InputStream;

  @Override
  }
    } catch (IOException e) {
    if (!inputShutdown) {

  @Override
    return se;
  }
  public synchronized void shutdownInput() throws IOException {
  public void setSoTimeout(int timeout) throws SocketException {
import android.net.LocalSocket;
  @Override
  public void bind(SocketAddress bindpoint) {
    return closed;
 * things unused by the transport, to be less likely to break as the transport usage changes, but it

    localSocket = new LocalSocket();
  @Override
  private final LocalSocketAddress localSocketAddress;
      @Override
    };
  @Override
  }
    localSocket.connect(localSocketAddress);
    return outputShutdown;
  }
import java.net.SocketAddress;
    localSocket.shutdownOutput();
  @Override
    }
      throw toSocketException(e);
    if (!outputShutdown) {
    return localSocket.isConnected();
  @GuardedBy("this")
    throw new UnsupportedOperationException("Unsupported operation setPerformancePreferences()");
  @Override
      throw toSocketException(e);
      return localSocket.getSendBufferSize();
 * Copyright 2021 The gRPC Authors

      @Override
  @Override
  public boolean getTcpNoDelay() {
      localSocket.setSoTimeout(timeout);
  @Override
    throw new UnsupportedOperationException("Unsupported operation getLocalAddress()");
    return -1; // unsupported

  }
  public OutputStream getOutputStream() throws IOException {
      return localSocket.getReceiveBufferSize();
    }
  }
      shutdownOutput();

  }
  @Override

  }
  public void connect(SocketAddress endpoint, int timeout) throws IOException {

  }
 */
 */

    outputShutdown = true;
 * hurts with {@link #setTcpNoDelay(boolean)} being a noop since unix domain sockets don't have such

  @Override
  public synchronized boolean isInputShutdown() {

    try {
  public void sendUrgentData(int data) {
  public synchronized void close() throws IOException {
  }
    }
  }
      public void close() throws IOException {
  }
  @Override
  @Override
  @Override
    throw new UnsupportedOperationException("Unsupported operation getTrafficClass()");
  public int getLocalPort() {
  public void setSoLinger(boolean on, int linger) {
  public void setKeepAlive(boolean on) {

    } catch (IOException e) {
  @Override
  public boolean isConnected() {
  public void setReceiveBufferSize(int size) throws SocketException {
  @Override
  }
    throw new UnsupportedOperationException("Unsupported operation getReuseAddress()");
  private boolean inputShutdown = false;
  }

    localSocket.connect(localSocketAddress, timeout);
    }
import java.io.FilterOutputStream;
  }
  public InetAddress getLocalAddress() {
  @Override

    } catch (IOException e) {
    }
  }
    // no-op




  @Override
  public void connect(SocketAddress endpoint) throws IOException {
    inputShutdown = true;
 *
 * is also unnecessary. It's okay to stretch the truth or lie when necessary. For example, little
  public void setTrafficClass(int tc) {
  @Override
  @Override
        UdsSocket.this.close();
  }
/**
  public SocketAddress getLocalSocketAddress() {

    localSocket.close();

  public int getSoLinger() {
 * See the License for the specific language governing permissions and
  }
  @Override
    throw new UnsupportedOperationException("Unsupported operation getPort()");
  public void setReuseAddress(boolean on) {

 *     http://www.apache.org/licenses/LICENSE-2.0
    if (closed) {
    localSocket.shutdownInput();
import java.io.OutputStream;
 * adapter only has to support the things that grcp-okhttp uses. It is fine to support trivial
  private boolean outputShutdown = false;
      return localSocket.getSoTimeout();
    throw new UnsupportedOperationException("Unsupported operation setSoLinger()");
  }
  }
  public int getPort() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
      shutdownInput();
  @Override
    return new SocketAddress() {};
  public boolean getReuseAddress() {
import java.net.Socket;
  @Override
  }
  public int getReceiveBufferSize() throws SocketException {
  @Override
    }
      throw toSocketException(e);
    };
  @Override

  public boolean isBound() {
  }

  @Override
  public SocketChannel getChannel() {
    } catch (IOException e) {
    throw new UnsupportedOperationException("getInetAddress() not supported");
      throw toSocketException(e);
      }

  }
import android.net.LocalSocketAddress;
 * you may not use this file except in compliance with the License.
  @Override
  @Override
  @Override
      throw toSocketException(e);
    try {
  public void setOOBInline(boolean on) {
  public int getSoTimeout() throws SocketException {
 * You may obtain a copy of the License at
import java.net.SocketException;
  @Override
  @Override
    }


    throw new UnsupportedOperationException("Unsupported operation setKeepAlive()");
  }
      public void close() throws IOException {
  @Override
  }


    throw new UnsupportedOperationException("Unsupported operation getOOBInline()");
  public synchronized boolean isOutputShutdown() {

  public InetAddress getInetAddress() {
import java.io.IOException;
  private boolean closed = false;
    return new FilterOutputStream(localSocket.getOutputStream()) {
    try {
  }

    try {

/*
  public boolean getOOBInline() {
class UdsSocket extends Socket {
  @Override
  }
  @GuardedBy("this")
  private final LocalSocket localSocket;
 *
  }
        UdsSocket.this.close();
    return true;
  @Override


    }
  public void setSendBufferSize(int size) throws SocketException {
  public synchronized void shutdownOutput() throws IOException {
@SuppressWarnings("UnsynchronizedOverridesSynchronized") // Rely on LocalSocket's synchronization
    // no-op
    throw new UnsupportedOperationException("Unsupported operation setTrafficClass()");
  }
    } catch (IOException e) {

    return localSocket.isBound();
 * limitations under the License.
 *
    return new SocketAddress() {};
    throw new UnsupportedOperationException("Unsupported operation setOOBInline()");
      localSocket.setReceiveBufferSize(size);
  @Override
  }

  }
    }
    return inputShutdown;
  public boolean getKeepAlive() {
  private static SocketException toSocketException(Throwable e) {
  public UdsSocket(LocalSocketAddress localSocketAddress) {
  }
    throw new UnsupportedOperationException("Unsupported operation getKeepAlive()");
  @Override
    throw new UnsupportedOperationException("Unsupported operation sendUrgentData()");
    throw new UnsupportedOperationException("Unsupported operation getLocalPort()");
import java.io.FilterInputStream;
import com.google.errorprone.annotations.concurrent.GuardedBy;


    throw new UnsupportedOperationException("getChannel() not supported");
  @Override
  @Override
  public SocketAddress getRemoteSocketAddress() {
    se.initCause(e);

    } catch (IOException e) {


    this.localSocketAddress = localSocketAddress;
  }
  public int getSendBufferSize() throws SocketException {

  public InputStream getInputStream() throws IOException {
    closed = true;
  }

  }
      }
  @Override

  }
}
import java.net.InetAddress;
    return new FilterInputStream(localSocket.getInputStream()) {
      return;
  public void setTcpNoDelay(boolean on) {
  public synchronized boolean isClosed() {
  public void setPerformancePreferences(int connectionTime, int latency, int bandwidth) {
 * Unless required by applicable law or agreed to in writing, software

