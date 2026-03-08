    }
 * Unless required by applicable law or agreed to in writing, software
   * location of the JSON file for the service account you created in the GCP console.
 * @see <a href="../../../../../../README.md">Google Auth Example README</a>
            .build();
 *
   * @param channel    channel that has been built already
 *
 *
   * @see <a href="../../../../../../README.md">Google Auth Example README</a>
   */
    channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);
    GoogleAuthClient client =
  private final PublisherGrpc.PublisherBlockingStub blockingStub;
import java.util.logging.Logger;
    credentials = credentials.createScoped(Arrays.asList("https://www.googleapis.com/auth/cloud-platform"));
    } catch (StatusRuntimeException e) {
      response = blockingStub.listTopics(request);
  /**
    this.channel = channel;
    logger.log(Level.INFO, "Topics list:\n {0}", response.getTopicsList());
import com.google.pubsub.v1.PublisherGrpc;
  /**
  public GoogleAuthClient(String host, int port, CallCredentials callCredentials) {
import io.grpc.StatusRuntimeException;
                    "arg0 = project name in the form \"projects/xyz\" where \"xyz\" is the project ID of the project you created.\n");
import java.util.Arrays;
 * Also @see <a href="https://cloud.google.com/pubsub/docs/reference/rpc/">Google Cloud Pubsub via gRPC</a>

  GoogleAuthClient(ManagedChannel channel, CallCredentials callCredentials) {
  }
      logger.log(Level.WARNING, "RPC failed: {0}", e.getStatus());

package io.grpc.examples.googleAuth;
   * @param projectID  the GCP project ID to get the pubsub topics for. This is a string like
    try {

  /**
    try {
      logger.severe("Usage: please pass 1 argument:\n" +
 * You may obtain a copy of the License at

  /**
   *
 * distributed under the License is distributed on an "AS IS" BASIS,
 * you may not use this file except in compliance with the License.
      client.getTopics(args[0]);
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
   */
import java.util.concurrent.TimeUnit;
   * Construct our gRPC client that connects to the pubsub server using an existing channel.
    this(ManagedChannelBuilder.forAddress(host, port).build(), callCredentials);
    // We need to create appropriate scope as per https://cloud.google.com/storage/docs/authentication#oauth-scopes

   * arg0 = project name in the form "projects/balmy-cirrus-225307" where "balmy-cirrus-225307" is
    ListTopicsResponse response;
/*
  private final ManagedChannel channel;
  public void getTopics(String projectID) {
   *                   the project ID for the project you created.
  }
    // Google API invocation requires a secure channel. Channels are secure by default (SSL/TLS)
  private static final Logger logger = Logger.getLogger(GoogleAuthClient.class.getName());
   * The app requires 2 arguments as described in
   * stub generated from the proto file.
 * Copyright 2018 The gRPC Authors
   *
    if (args.length < 1) {
   * @param callCredentials  the Google call credentials
/**

    }
    ListTopicsRequest request = ListTopicsRequest.newBuilder()
   */


 *     http://www.apache.org/licenses/LICENSE-2.0
import io.grpc.ManagedChannelBuilder;

 * See the License for the specific language governing permissions and
   *                   "projects/balmy-cirrus-225307" where "balmy-cirrus-225307" is
    }
   * On non-Google platforms, the GOOGLE_APPLICATION_CREDENTIALS env variable should be set to the
import java.util.logging.Level;
   */
  }
            .setProject(projectID)  // for our projectID
      client.shutdown();

      return;
import com.google.auth.oauth2.GoogleCredentials;

  public static void main(String[] args) throws Exception {
    blockingStub = PublisherGrpc.newBlockingStub(channel).withCallCredentials(callCredentials);
      System.exit(1);

   *
   * Construct our gRPC client that connects to the pubsub server at {@code host:port}.
   * @param callCredentials  the Google call credentials
 *
  }
    GoogleCredentials credentials = GoogleCredentials.getApplicationDefault();
import com.google.pubsub.v1.ListTopicsResponse;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   * @param host  host to connect to - typically "pubsub.googleapis.com"
 */
            .setPageSize(10)        // get max 10 topics

 * Example to illustrate use of Google credentials as described in
   *

    } finally {
 */
   *
   * @param port  port to connect to - typically 443 - the TLS port
 * limitations under the License.
}
import java.io.FileInputStream;

import io.grpc.ManagedChannel;
public class GoogleAuthClient {
   * Get topics (max 10) for our project ID: the topic list is logged to the logger.
  /**
    logger.log(Level.INFO, "Will try to get topics for project {0} ...", projectID);
import com.google.pubsub.v1.ListTopicsRequest;
   *        the project ID for the project you created.
  public void shutdown() throws InterruptedException {
            new GoogleAuthClient("pubsub.googleapis.com", 443, MoreCallCredentials.from(credentials));
import io.grpc.auth.MoreCallCredentials;
   */
import io.grpc.CallCredentials;
