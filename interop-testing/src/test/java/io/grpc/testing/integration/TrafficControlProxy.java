    byte[] message;
    queueLength = (int) Math.max(bandwidth * latency / TimeUnit.SECONDS.toNanos(1), 1);
    @Override
   * Returns a new TrafficControlProxy with default bandwidth and latency.


      this.messageLength = messageLength;
    }
        }
    public void run() {
    Reader(MessageQueue queue) {
    /**
   * targetLatency in latencyUnits.
      @Override
    /**
    @Override
      queue.put(new Message(sendTime, request, readableBytes));
import java.util.concurrent.DelayQueue;
     */

        } catch (IOException e) {
    shutDown = true;
      Message next = queue.take();
  }

     * full.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    DataInputStream inStream;

      inStream = inputStream;
    synchronized int getNextChunk() throws InterruptedException {
  private class MessageQueue {
      return Math.max(0, Math.min(chunkSize, queueLength - bytesQueued));
  private final class Reader implements Runnable {
      byte[] request = new byte[getNextChunk()];
      this.message = message;
    DataInputStream clientIn = new DataInputStream(clientSock.getInputStream());
        try {
  // TODO: make host and ports arguments
      incrementBytes(readableBytes);

    int messageLength;
     * Block until space on the queue becomes available. Returns how many bytes can be read on to
  private final int serverPort;
      }
        } catch (InterruptedException e) {
          startWorkers();
      this.sendTime = sendTime;
  private final int queueLength;
    }
    }
    // ClientAcceptor uses a ServerSocket server so that the client can connect to the proxy as it
    executor.execute(new Runnable() {
          queue.readIn();
 * Unless required by applicable law or agreed to in writing, software
  private final int chunkSize;
  }

      long sendTime = System.nanoTime() + latency;
    logger.info("Shutdown Complete");
    logger.info("Proxy shutting down... ");
    public void run() {
      bytesQueued += delta;
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
          serverSock.connect(new InetSocketAddress(localhost, serverPort));

    void readIn() throws InterruptedException, IOException {
    serverSock.close();

          shutDown = true;
    DataOutputStream serverOut = new DataOutputStream(clientSock.getOutputStream());
    clientAcceptor.close();
    // client normally would.
public final class TrafficControlProxy {
import io.netty.util.concurrent.DefaultThreadFactory;
    private final MessageQueue queue;

    }
  private static final int DEFAULT_DELAY_NANOS = 200 * 1000 * 1000;

        }
    }
 */

   * Starts a new thread that waits for client and server and start reader/writer threads.
    public int compareTo(Delayed o) {
  /**
      }
    synchronized void incrementBytes(int delta) {
    }
  private static final int DEFAULT_BAND_BPS = 1024 * 1024;
  private void startWorkers() throws IOException {
   */
    }
 * See the License for the specific language governing permissions and
 * Copyright 2016 The gRPC Authors
    private final MessageQueue queue;
    checkArgument(targetBps > 0);
  /**
import java.util.concurrent.BlockingQueue;
  /**

          clientSock = clientAcceptor.accept();
  private ServerSocket clientAcceptor;
      outStream.write(next.message, 0, next.messageLength);
 * Licensed under the Apache License, Version 2.0 (the "License");
import java.util.concurrent.Delayed;
import java.net.Socket;
  public int getPort() {
import static com.google.common.base.Preconditions.checkArgument;
          shutDown = true;
    executor.execute(new Reader(clientPipe));

 *
     * available.
  }

    DataOutputStream clientOut = new DataOutputStream(serverSock.getOutputStream());
  /**
        wait();

  private Socket clientSock;
      new ThreadPoolExecutor(5, 5, 1, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>(),
    /**
    public long getDelay(TimeUnit unit) {
    void writeOut() throws InterruptedException, IOException {
    logger.info("Started new proxy on port " + clientAcceptor.getLocalPort()
    chunkSize = Math.max(1, queueLength);
 *
     * Take a message off the queue and write it to an endpoint. Blocks until a message becomes
 *     http://www.apache.org/licenses/LICENSE-2.0
      this.queue = queue;
     */
  private final ThreadPoolExecutor executor =
    int bytesQueued;
      while (!shutDown) {
  private volatile boolean shutDown;
        + " with Queue Length " + queueLength);
  public void start() throws IOException {
      TimeUnit latencyUnits) {

        } catch (InterruptedException e) {
      return unit.convert(sendTime - System.nanoTime(), TimeUnit.NANOSECONDS);
  private static final Logger logger = Logger.getLogger(TrafficControlProxy.class.getName());
    clientAcceptor = new ServerSocket();
    long sendTime;
  public TrafficControlProxy(int serverPort) {
import java.util.concurrent.ThreadPoolExecutor;

    }
    bandwidth = targetBps;
      }
import java.io.IOException;
   */
  private final long latency;
    executor.execute(new Writer(clientPipe));
  private final class Writer implements Runnable {
 * you may not use this file except in compliance with the License.
          shutDown = true;
package io.grpc.testing.integration;
    MessageQueue(DataInputStream inputStream, DataOutputStream outputStream) {
      if (bytesQueued < queueLength) {
      incrementBytes(-next.messageLength);
      public void run() {
/*
  private Socket serverSock;
        } catch (IOException e) {
    MessageQueue clientPipe = new MessageQueue(clientIn, clientOut);
  /** Interrupt all workers and close sockets. */
        try {
import java.io.DataInputStream;
import java.util.concurrent.LinkedBlockingQueue;
  private final int bandwidth;
    return clientAcceptor.getLocalPort();

        notifyAll();

    @Override
      while (!shutDown) {
 * You may obtain a copy of the License at

  }
  private static class Message implements Delayed {

        } catch (IOException e) {


          throw new RuntimeException(e);
     */
  public void shutDown() throws IOException {
      int readableBytes = inStream.read(request);
    }
import java.net.ServerSocket;

  }
      while (bytesQueued == queueLength) {

      this.queue = queue;
import java.io.DataOutputStream;
          queue.writeOut();

          new DefaultThreadFactory("proxy-pool", true));
    });
   * A Delay Queue that counts by number of bytes instead of the number of elements.

  }
    executor.execute(new Writer(serverPipe));
    this(serverPort, DEFAULT_BAND_BPS, DEFAULT_DELAY_NANOS, TimeUnit.NANOSECONDS);
      }
    this.serverPort = serverPort;
    // normally would a server. serverSock then connects the server using a regular Socket as a
    Message(long sendTime, byte[] message, int messageLength) {
    MessageQueue serverPipe = new MessageQueue(serverIn, serverOut);
     * Read bytes from an endpoint and add them as a message to the queue. Blocks if the queue is
  public TrafficControlProxy(int serverPort, int targetBps, int targetLatency,
  }
        }
  private final String localhost = "localhost";
    latency = latencyUnits.toNanos(targetLatency) / 2;
    executor.shutdown();
    }
          serverSock = new Socket();
    BlockingQueue<Message> queue = new DelayQueue<>();
      return ((Long) sendTime).compareTo(((Message) o).sendTime);

    Writer(MessageQueue queue) {


 *
import java.net.InetSocketAddress;
    // divide by 2 because latency is applied in both directions
     * the queue
import java.util.concurrent.TimeUnit;
      outStream = outputStream;
    DataOutputStream outStream;
    @Override
 * limitations under the License.
        try {
    clientAcceptor.bind(new InetSocketAddress(localhost, 0));
   * Returns a new TrafficControlProxy with bandwidth set to targetBPS, and latency set to
    // TODO: Handle case where a socket fails to close, therefore blocking the others from closing
import java.util.logging.Logger;
}

    DataInputStream serverIn = new DataInputStream(serverSock.getInputStream());

      }
  }
    checkArgument(targetLatency > 0);
    }
    clientSock.close();
   */
   */
    executor.execute(new Reader(serverPipe));
          shutDown = true;
  }
    }
