          } catch (IOException ignored) {
    }
    // warmup
@RunWith(JUnit4.class)
        throw new RuntimeException("Unknown mode: use 'echo' or 'stream'");
    public void setMode(String mode) {
    clientIn.readFully(new byte[100 * 1024]);
import java.net.Socket;
    proxy.start();

      double actualBandwidth = sample / (((double) duration) / TimeUnit.SECONDS.toNanos(1));
      rtts.add(System.nanoTime() - start);
        while (true) {
    private ServerSocket server;
/*
import static org.junit.Assert.assertEquals;
    // test
          }
    executor.execute(server);
    List<Long> rtts = new ArrayList<>();
    proxy.start();

    private void handleSocket(Socket rcv) throws IOException {
import org.junit.Test;
  public static void stopExecutor() {
    int latency = (int) TimeUnit.MILLISECONDS.toNanos(250);
      bandwidths.add(actualBandwidth);
        ByteStreams.copy(serverIn, serverOut);
  @Test
      long start = System.nanoTime();
      if (mode.equals("echo")) {
    assertEquals(latency, (double) rtt, .5 * latency);

    for (int i = 0; i < 5; i++) {
    assertEquals(bandwidth, bandUsed, .5 * bandwidth);
        try {
    }
          try {

    }

 * Licensed under the Apache License, Version 2.0 (the "License");
    Collections.sort(rtts);
      new ThreadPoolExecutor(8, 8, 1, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>(),
    int sample = bandwidth / 5;
    List<Long> rtts = new ArrayList<>();
      rtts.add(System.nanoTime() - start);

  private static class Server implements Runnable {
      } catch (IOException e) {
    DataInputStream clientIn = new DataInputStream(client.getInputStream());
 * See the License for the specific language governing permissions and
    executor.shutdown();
    // warmup
import java.util.concurrent.ThreadPoolExecutor;
          handleSocket(rcv);
      clientIn.readFully(new byte[sample]);
    // test
    for (int i = 0; i < 2; i++) {
        }
  public void smallBandwidth() throws Exception {
        } finally {
    clientIn.readFully(new byte[5]);
    Collections.sort(bandwidths);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      } else if (mode.equals("stream")) {
    proxy = new TrafficControlProxy(serverPort, 1024 * 1024, latency, TimeUnit.NANOSECONDS);
      } else {
    }
          rcv.close();
import java.net.ServerSocket;
    assertEquals(bandwidth, bandUsed, .5 * bandwidth);
  public void smallLatency() throws Exception {
  private Server server;

 * distributed under the License is distributed on an "AS IS" BASIS,
    executor.execute(server);
  }
    int bandwidth = 64 * 1024;
      long start = System.nanoTime();
    DataInputStream clientIn = new DataInputStream(client.getInputStream());
    server = new Server();
  }
      long start = System.nanoTime();
    int bandwidth = 10 * 1024 * 1024;
  }
    long rtt = rtts.get(0);
    client.setReuseAddress(true);
}
            serverOut.write(message);
    for (int i = 0; i < 5; i++) {
      clientOut.write(message, 0, 1);

    public int init() throws IOException {
    for (int i = 0; i < 3; i++) {
      server.close();
 *
     */
    List<Double> bandwidths = new ArrayList<>();
  }
    public void shutDown() throws IOException {

  @Test
    server = new Server();
    int sample = bandwidth / 5;
    proxy.start();

    server.setMode("stream");
import org.junit.AfterClass;
    DataInputStream clientIn = new DataInputStream(client.getInputStream());
    client = new Socket("localhost", proxy.getPort());
    executor.execute(server);
  public void shutdownTest() throws IOException {
      clientOut.write(message, 0, 1);
import java.util.concurrent.TimeUnit;
 *     http://www.apache.org/licenses/LICENSE-2.0
import java.io.InputStream;

    }
    }
    Collections.sort(bandwidths);
    client = new Socket("localhost", proxy.getPort());
  @Test
        }
    }
import java.io.IOException;
      try {

    public void run() {

      }
  // server with echo and streaming modes
    server.shutDown();
  @AfterClass
import java.io.DataInputStream;

    }
    clientIn.readFully(new byte[100 * 1024]);
      InputStream serverIn = rcv.getInputStream();
  public void largeBandwidth() throws Exception {
      clientOut.write(message, 0, 1);
import io.netty.util.concurrent.DefaultThreadFactory;
import java.util.List;

            break;
    byte[] message = new byte[1];

  }

    client = new Socket("localhost", proxy.getPort());
import com.google.common.io.ByteStreams;
      clientOut.write(message, 0, 1);
      long duration = System.nanoTime() - start;
import java.util.concurrent.LinkedBlockingQueue;
 * limitations under the License.

    proxy = new TrafficControlProxy(serverPort, bandwidth, 200, TimeUnit.MILLISECONDS);
 *
    }
  }
      bandwidths.add(actualBandwidth);
  public void bigLatency() throws Exception {
 * Copyright 2016 The gRPC Authors

    proxy.start();

    server.setMode("stream");
    assertEquals(latency, (double) rtt, .5 * latency);
    double bandUsed = bandwidths.get(bandwidths.size() - 1);
  private TrafficControlProxy proxy;
    int serverPort = server.init();
    client = new Socket("localhost", proxy.getPort());
    proxy = new TrafficControlProxy(serverPort, bandwidth, 200, TimeUnit.MILLISECONDS);
  private Socket client;
  private static ThreadPoolExecutor executor =
    /**
      clientIn.read(message);
        byte[] message = new byte[1024];
    long rtt = rtts.get(0);
    OutputStream clientOut = client.getOutputStream();
      }
 * you may not use this file except in compliance with the License.
    int serverPort = server.init();
    byte[] message = new byte[1];
      long duration = System.nanoTime() - start;
        throw new RuntimeException(e);
      double actualBandwidth = sample / (((double) duration) / TimeUnit.SECONDS.toNanos(1));
      server = new ServerSocket(0);
      this.mode = mode;
import org.junit.runner.RunWith;


      clientIn.read(message);
import org.junit.runners.JUnit4;
    DataInputStream clientIn = new DataInputStream(client.getInputStream());
  @After
        Socket rcv = server.accept();
  @Test

      long start = System.nanoTime();
    client.close();
    private String mode = "echo";
      clientIn.readFully(new byte[sample]);
 * You may obtain a copy of the License at
          new DefaultThreadFactory("proxy-test-pool", true));
    for (int i = 0; i < 5; i++) {
            // Client closed
    int latency = (int) TimeUnit.MILLISECONDS.toNanos(50);
    clientIn.readFully(new byte[5]);
    OutputStream clientOut = client.getOutputStream();
    for (int i = 0; i < 5; i++) {
package io.grpc.testing.integration;
import org.junit.After;
    }
  }


    Collections.sort(rtts);
    double bandUsed = bandwidths.get(bandwidths.size() - 1);
    server = new Server();
    }
    @Override
    proxy.shutDown();
import java.io.OutputStream;
 */
      OutputStream serverOut = rcv.getOutputStream();
    int serverPort = server.init();
import java.util.ArrayList;
    List<Double> bandwidths = new ArrayList<>();
    executor.execute(server);
      return server.getLocalPort();
 * Unless required by applicable law or agreed to in writing, software
    int serverPort = server.init();
 *
import java.util.Collections;

public class ProxyTest {
     * Initializes server and returns its listening port.

    server = new Server();
    proxy = new TrafficControlProxy(serverPort, 1024 * 1024, latency, TimeUnit.NANOSECONDS);
