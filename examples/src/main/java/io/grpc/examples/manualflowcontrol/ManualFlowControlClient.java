        "Adeline",
  private static List<String> names() {
        "Addison",
        "Sophia",
            //
import java.util.concurrent.TimeUnit;
/*
        "Daniel",

        "Evelyn",
        "Cameron",
          @Override
        "Brayden",
        "Elena",
            t.printStackTrace();
                      // Send more messages if there are more messages to send.
        "Nicholas",
        "Noah",
            requestStream.disableAutoRequestWithInitial(1);
                  }
        "Charlotte",
          public void onNext(HelloReply value) {
        "James",
        "Scarlett",
 */
 *

            // Note: the onReadyHandler's invocation is serialized on the same thread pool as the incoming
    ManagedChannel channel = ManagedChannelBuilder
        "Brooklyn",
        "Nora",
        "Hailey",
            // Messages are serialized into a transport-specific transmit buffer. Depending on the size of this buffer,
        "Lily",
                while (requestStream.isReady()) {
        "Jack",
        "Arianna",
            // additional messages from being processed by the incoming StreamObserver. The onReadyHandler must return
  public static void main(String[] args) throws InterruptedException {
          public void beforeStart(final ClientCallStreamObserver<HelloRequest> requestStream) {
        "John",
        "Chloe",
          public void onCompleted() {
 * See the License for the specific language governing permissions and
        "Ryan",
            // stream's flow control using the request stream's observer, but this is the way it is.

  }
            // when the consuming side has enough buffer space to receive more messages.
            this.requestStream = requestStream;
        "Liam",
        "Mia",
package io.grpc.examples.manualflowcontrol;
            // Set up manual flow control for the response stream. It feels backwards to configure the response
          public void onError(Throwable t) {
        "Oliver",
        "Mackenzie",
    stub.sayHelloStreaming(clientResponseObserver);

        "Aubrey",
        "Dylan",
        "David",
        "Aiden",
            done.countDown();

    );
        "Alexander",
    StreamingGreeterGrpc.StreamingGreeterStub stub = StreamingGreeterGrpc.newStub(channel);
          ClientCallStreamObserver<HelloRequest> requestStream;
        "William",
 * Unless required by applicable law or agreed to in writing, software
        "Michael",
        "Hannah",
        "Gabriel",
        "Eli",

                      // Signal completion if there is nothing left to send.
        "Nathan",
 *
          @Override
    // request and response streams.
        "Layla",
          @Override
        "Madelyn",
 * limitations under the License.
        };
 *
        "Isaac",
        "Aria",
        "Sebastian",
        "Logan",
        "Christian",

            requestStream.request(1);
    final CountDownLatch done = new CountDownLatch(1);
                      logger.info("--> " + name);

        "Andrew",
            // request() to pull a buffered message from the client.
        "Ella",
                      requestStream.onCompleted();
        "Camilla",
import java.util.logging.Logger;
        "Peyton",
        "Connor",
        "Madison",
        "Ethan",
        .build();
          @Override
    channel.awaitTermination(1, TimeUnit.SECONDS);
        "Sarah",
import io.grpc.stub.ClientCallStreamObserver;
        "Abigail",
        "Zoe",
    return Arrays.asList(

        "Jackson",
          }
        "Adalyn",
 * Licensed under the Apache License, Version 2.0 (the "License");
        "Harper",
import java.util.Arrays;
        "Maria",
 *     http://www.apache.org/licenses/LICENSE-2.0
        "Eliana",

    done.await();
    private static final Logger logger =
                  if (iterator.hasNext()) {
  }
    // Create a channel and a stub
        "Landon",

        "Emily",
 * distributed under the License is distributed on an "AS IS" BASIS,
        "Jacob",
    channel.shutdown();
public class ManualFlowControlClient {
        "Victoria",
    ClientResponseObserver<HelloRequest, HelloReply> clientResponseObserver =
                  } else {
              Iterator<String> iterator = names().iterator();
        .forAddress("localhost", 50051)
        "Caleb",
        "Ellie",
        "Isaiah",
        "Muhammad",
    // Note: clientResponseObserver is handling both request and response stream processing.
                // Start generating values from where we left off on a non-gRPC thread.
            // MANY messages may be buffered, however, they haven't yet been sent to the server. The server must call
        new ClientResponseObserver<HelloRequest, HelloReply>() {
        "Olivia",
        "Mila",

            done.countDown();
                }
            // StreamObserver's onNext(), onError(), and onComplete() handlers. Blocking the onReadyHandler will prevent
          }
          }

import java.util.concurrent.CountDownLatch;
              public void run() {
        "Lincoln"
          }
import io.grpc.stub.ClientResponseObserver;
            // in a timely manner or else message processing throughput will suffer.
        "Mason",
        "Caden",
        "Aaliyah",
import java.util.Iterator;

        "Benjamin",
import java.util.List;
            //
        "Kaylee",
        "Grayson",
 * Copyright 2017 The gRPC Authors

        "Owen",
              // An iterator is used so we can pause and resume iteration of the request data.
            });
 * You may obtain a copy of the License at
        "Jayce",
        "Carter",
                      HelloRequest request = HelloRequest.newBuilder().setName(name).build();
        "Riley",
        "Luke",
}
        .usePlaintext()
            logger.info("All Done");
        "Isabella",
            // Signal the sender to send one message.
                      requestStream.onNext(request);
        "Lillian",

        "Grace",
        "Lucas",
        "Levi",
              @Override
import io.grpc.ManagedChannel;
        "Amelia",
        "Ava",
import io.grpc.ManagedChannelBuilder;
        "Matthew",
        "Leah",
            requestStream.setOnReadyHandler(new Runnable() {
        "Avery",
        "Anna",
        "Natalie",
        "Elijah",
        Logger.getLogger(ManualFlowControlClient.class.getName());
        "Emma",
        "Henry",

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
              }
 * you may not use this file except in compliance with the License.
                      String name = iterator.next();

            // Set up a back-pressure-aware producer for the request stream. The onReadyHandler will be invoked
        "Jayden",
        "Elizabeth",
        "Julian",
            logger.info("<-- " + value.getMessage());
        "Wyatt",
    // When using manual flow-control and back-pressure on the client, the ClientResponseObserver handles both
