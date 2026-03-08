      LocalSocket localSocket = new LocalSocket();
  /** Start listening and accept connections. */
  /**
 * You may obtain a copy of the License at
            socketAddress = new InetSocketAddress(host, port);
   * DataInputStream is closed. (detected by IOException).
            while (!shutDownRequested) {
    } catch (IOException e) {
    DataOutputStream clientOut = new DataOutputStream(serverSocket.getOutputStream());
          SECONDS,
    }
              try {
  public UdsTcpEndpointConnector(String udsPath, String host, int port) {
import java.util.Collection;
              }
          5,
  private static final String LOG_TAG = "EndpointConnector";
        new Runnable() {
  // Discard-policy, to allow dropping tasks that were received immediately after shutDown()
 * See the License for the specific language governing permissions and
import android.net.LocalServerSocket;
 * you may not use this file except in compliance with the License.
                if (shutDownRequested) {

  private void startWorkers(LocalSocket clientSocket, Socket serverSocket) throws IOException {
      }
      Log.w(LOG_TAG, "Failed to close LocalServerSocket", e);
    AtomicInteger completionCount = new AtomicInteger(0);
  public void start() throws IOException {
import java.io.IOException;

          new ThreadPoolExecutor.DiscardOldestPolicy());
  /** Stop listening and release resources. */

    public void run() {
                serverSocket.close();
              } catch (IOException e) {
 *
  private final ThreadPoolExecutor executor =
        try {
import java.net.InetSocketAddress;
  }
                serverSocket.connect(socketAddress);
 * Unless required by applicable law or agreed to in writing, software
    executor.shutdownNow();
                  // Check if shut down during blocking accept().
          if (bytesRead == -1) {

    executor.execute(new StreamConnector(serverIn, serverOut).addListener(cleanupListener));
    interface Listener {
import java.util.concurrent.LinkedBlockingQueue;
    }
 * distributed under the License is distributed on an "AS IS" BASIS,
              }
  private volatile boolean shutDownRequested = false;
          }
    executor.execute(new StreamConnector(clientIn, clientOut).addListener(cleanupListener));
    shutDownRequested = true;
          @Override
import java.util.ArrayList;
  private final String host;
  }
                }
 *

 * Funnels traffic between a given UDS endpoint and a local TCP endpoint. A client binds to the UDS
 */
    this.host = host;
                startWorkers(clientSocket, serverSocket);
          }
 */
        } catch (IOException e) {
    return shutDownComplete && executor.isShutdown();
    DataInputStream clientIn = new DataInputStream(clientSocket.getInputStream());
 *
  private InetSocketAddress socketAddress;
        };

              try {
   * Funnels everything that comes in to a DataInputStream into an DataOutputStream, until the
      while (!finished) {
 *     http://www.apache.org/licenses/LICENSE-2.0
    StreamConnector.Listener cleanupListener =
            continue;


import android.net.LocalSocket;
 * endpoint, but effectively communicates with the TCP endpoint.
      this.out = out;
      // Thus, once shutDownRequested=true, must send a connection request to unblock accept().
          bytesRead = in.read(buffer);
    clientAcceptor = new LocalServerSocket(udsPath);
    }
    DataInputStream serverIn = new DataInputStream(serverSocket.getInputStream());
          @Override
import java.io.DataOutputStream;
    private boolean finished = false;
        int bytesRead;
      return this;

    private final Collection<Listener> listeners = new ArrayList<>();

      }
      clientAcceptor.close();
      new ThreadPoolExecutor(
    this.udsPath = udsPath;
                LocalSocket clientSocket = clientAcceptor.accept();

import java.util.concurrent.atomic.AtomicInteger;
  }

    private final DataInputStream in;
          new LinkedBlockingQueue<>(),
                  break;
      localSocket.close();

public class UdsTcpEndpointConnector {
    try {
/**
import java.util.concurrent.ThreadPoolExecutor;
          finished = true;
/*
import java.io.DataInputStream;
    Log.i(LOG_TAG, "Shutting down connection from " + udsPath + " to " + socketAddress);


        listener.onFinished();
    }
    }
      listeners.add(listener);
              } catch (IOException e) {
    this.port = port;
          10,

  private final int port;
      // Upon clientAcceptor.close(), clientAcceptor.accept() continues to block.
 * limitations under the License.
            out.close();
                Socket serverSocket = new Socket();
          1,
  private static final class StreamConnector implements Runnable {
      void onFinished();

            Log.i(LOG_TAG, "Starting connection from " + udsPath + " to " + socketAddress);
          out.write(buffer, 0, bytesRead);
  }
  private volatile boolean shutDownComplete = false;
          public void onFinished() {
    @Override
  }
import static java.util.concurrent.TimeUnit.SECONDS;
  public boolean isShutdown() {
      this.in = in;



    private final byte[] buffer = new byte[BUFFER_SIZE];
        new StreamConnector.Listener() {
  }
            }
 * Licensed under the Apache License, Version 2.0 (the "License");
package io.grpc.android.integrationtest;
    executor.execute(
  private final String udsPath;
      for (StreamConnector.Listener listener : listeners) {
    StreamConnector addListener(Listener listener) {
      localSocket.connect(clientAcceptor.getLocalSocketAddress());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import java.net.Socket;
 * Copyright 2021 The gRPC Authors

                clientSocket.close();
          public void run() {
    StreamConnector(DataInputStream in, DataOutputStream out) {
    DataOutputStream serverOut = new DataOutputStream(clientSocket.getOutputStream());
   */
            finished = true;
  private LocalServerSocket clientAcceptor;

    private static final int BUFFER_SIZE = 1000;
          }

            if (completionCount.incrementAndGet() == 2) {
        });
            }
        }
                Log.e(LOG_TAG, "Failed to clean up connected sockets.", e);

}

  /** Listen on udsPath and forward connections to host:port. */
                throw new RuntimeException(e);
                  shutDownComplete = true;
    private final DataOutputStream out;
                  clientSocket.close();
  public void shutDown() {
import android.util.Log;

