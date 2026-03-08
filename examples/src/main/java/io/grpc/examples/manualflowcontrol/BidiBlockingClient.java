          }
        System.err.println("Usage: [target]\n");
            stream.halfClose();
import java.util.ArrayList;
 *     http://www.apache.org/licenses/LICENSE-2.0
                readValues.add(stream.read().getMessage());
            if (!stream.write(HelloRequest.newBuilder().setName(iterator.next()).setPadding(padding)
        "Eli",
        "Riley",
        "Kaylee",
    }
        "Benjamin",
        "Alexander",
import java.util.Iterator;
import io.grpc.stub.BlockingClientCall;
    return ByteString.copyFrom(data);
    // Create a communication channel to the server, known as a Channel. Channels are thread-safe
        "Chloe",
    reader.join();
        "Nathan",
        System.err.println("  target  The server to connect to. Defaults to " + target);
            logger.info("Completed writes");
 * Licensed under the Apache License, Version 2.0 (the "License");
    // For the example we use plaintext insecure credentials to avoid needing TLS certificates. To
        "William",
                  logger.info("Finished " + count + " reads");
        "Caleb",
        } catch (InterruptedException e) {
        "Aiden",
              logger.info("Finished " + count + " writes");
/**
    // and reusable. It is common to create channels at the beginning of your application and reuse
    }, "writer");
 * limitations under the License.
   * logs.
  private static void logMethodStart(String method) {
 * See the License for the specific language governing permissions and
 */
  }
        "John",
        "Jacob",
        Iterator<String> iterator = valuesToWrite.iterator();
 *
 *
        "Jack",
            }
import io.grpc.InsecureChannelCredentials;
      System.out.println("The echo requests and results were:");
   * greeting. The second argument is the target server. You can see the multiplexing in the server
    writer.start();
        "Adalyn",
        "Ethan",
        "Matthew",
   */
import java.util.concurrent.TimeUnit;

        "Muhammad",
          }
        "Sebastian",
        "Jayce",
  }
    final BlockingClientCall<HelloRequest, HelloReply> stream = blockingStub.sayHelloStreaming();
        "Camilla",

 * Unless required by applicable law or agreed to in writing, software
 *
        "Hailey",
        "Ellie",
  /**
        "Evelyn",
        "Jayden",
        "Lily",
import io.grpc.StatusException;

  }
        }
    }
        "Christian",
        "Isabella",
        "Carter",
        "Noah",
        },"reader");
          }
        "Hannah",
 * communication with an echo server
            }
        .build();
        "Luke",
        "Brooklyn",
      public void run() {
    // use TLS, use TlsChannelCredentials instead.
    return Arrays.asList(
 */

import java.nio.ByteBuffer;
   *  Create 2 threads, one that writes all values, and one that reads until the stream closes.
      long start = System.currentTimeMillis();
    // Allow passing in the user and target strings as command line arguments
    String msg = String.format("%-32s: %2d, %.3f sec", type, result.size(), millis/1000.0);
        "Dylan",
      if ("--help".equals(args[0])) {
        "Addison",
  }
        "Anna",
            if (++count % 10 == 0) {
    writer.join();
    StreamingGreeterBlockingV2Stub blockingStub = StreamingGreeterGrpc.newBlockingV2Stub(channel);
      List<String> valuesToWrite) throws InterruptedException {
    List<String> readValues = new ArrayList<>();
        "Oliver",
        try {
        "Olivia",
        "Aria",

        ByteString padding = createPadding();
        "Madison",
    String target = "localhost:50051";
  private static final Logger logger = Logger.getLogger(BidiBlockingClient.class.getName());
  private static List<String> names() {

  /**
    logMethodStart("Two Threads");
    ByteBuffer data = ByteBuffer.allocate(1024 * multiple);
        "Mason",
            int count = 0;
              hadProblem = true;
        "Isaiah",
import io.grpc.ManagedChannel;
        int count = 0;
      // ManagedChannels use resources like threads and TCP connections. To prevent leaking these
    return readValues;
  private static List<String> useTwoThreads(StreamingGreeterBlockingV2Stub blockingStub,
      @Override
      }
              logger.warning("Encountered error while reading: " + e);

 * distributed under the License is distributed on an "AS IS" BASIS,
  }
        new Runnable() {
      printResultMessage("Input", echoInput, 0L);
    );
import io.grpc.Grpc;
    ManagedChannel channel = Grpc.newChannelBuilder(target, InsecureChannelCredentials.create())
    } finally {
        "Mackenzie",
    int multiple = 50;
            } catch (InterruptedException e) {
        "Nicholas",
        "Avery",
              while (stream.hasNext()) {
  }
/*
              logger.warning("Stream closed before writes completed");
    List<String> echoInput = names();
        "Caden",
                .build())) {
    reader.start();
    System.setProperty("java.util.logging.SimpleFormatter.format", "%1$tH:%1$tM:%1$tS %5$s%6$s%n");
        "Amelia",
 * Copyright 2023 The gRPC Authors
        "Scarlett",
        "Charlotte",
        "Eliana",
import com.google.protobuf.ByteString;
 * you may not use this file except in compliance with the License.
        "Mia",
      channel.shutdownNow().awaitTermination(5, TimeUnit.SECONDS);
    //
    if (args.length > 0) {
        "Grace",
    Thread reader = new Thread(null,
      printResultMessage("2 threads", twoThreadResult, finish - start);
public class BidiBlockingClient {
        "Wyatt",
            }
import java.util.Arrays;

          while (iterator.hasNext()) {
 * A class that tries multiple ways to do blocking bidi streaming
        "Jackson",
package io.grpc.examples.manualflowcontrol;
          @Override
          stream.cancel("Interrupted", e);
        "Henry",
        "Adeline",
        "Owen",
        "Emily",
        "Maria",

    Thread writer = new Thread(null,
 * You may obtain a copy of the License at
      // resources the channel should be shut down when it will no longer be used. If it may be used
   * Greet server. If provided, the first element of {@code args} is the name to use in the
        "Elizabeth",


        "David",
import java.util.List;
        "James",
import java.util.logging.Logger;

        } catch (StatusException e) {
      List<String> twoThreadResult = useTwoThreads(blockingStub, echoInput);
      data.putInt(4 * i, 1111);

    // them until the application shuts down.
        "Daniel",
        "Isaac",
        "Sophia",
        "Elena",
        "Aaliyah",
        "Elijah",
        "Abigail",
        "Logan",
        "Brayden",
        "Aubrey",
          if (!hadProblem) {
    // Access a service running on the local machine on port 50051
        "Mila",
        new Runnable() {
    try {
        "Connor",
        "Gabriel",
        "Madelyn",
        "Julian",
              Thread.currentThread().interrupt();
        "Victoria",
        "Zoe",
        "Arianna",
        "Layla",
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

        "Lincoln"
        "Natalie",
        "Ryan",
        "Lillian",
    }
        "Nora",
  private static void printResultMessage(String type, List<String> result, long millis) {
        "Cameron",
   */
        "Andrew",
        System.exit(1);
        "Levi",
          public void run() {
          logger.warning("Encountered error while writing: " + e);

  public static void main(String[] args) throws Exception {
  private static ByteString createPadding() {
        "Landon",

          Thread.currentThread().interrupt();
    logger.info(msg);
      }
        "Peyton",
                if (++count % 10 == 0) {

            } catch (StatusException e) {
        "Grayson",

              }
                }
        "Liam",
        boolean hadProblem = false;
              stream.cancel("Interrupted", e);
        "Michael",
              break;
}

import io.grpc.examples.manualflowcontrol.StreamingGreeterGrpc.StreamingGreeterBlockingV2Stub;
        "Leah",

            try {
        "Ava",
      long finish = System.currentTimeMillis();
        "Ella",

      // again leave it running.
      target = args[0];
        "Sarah",
        "Emma",

    for (int i = 0; i < multiple * 1024 / 4; i++) {
        "Lucas",
        "Harper",
    logger.info("--------------------- Starting to process using method:  " + method);
