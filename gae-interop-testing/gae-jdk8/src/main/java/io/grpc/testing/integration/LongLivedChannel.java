 * <a href="https://github.com/grpc/grpc/blob/master/doc/interop-test-descriptions.md">
    } catch (Exception e) {
 *
    int requestSize = 1234;

 * Unless required by applicable law or agreed to in writing, software
 * A test class that checks we can reuse a channel across requests.
        .setResponseSize(responseSize)
 * See the License for the specific language governing permissions and

      resp.getWriter().println("FAILED!");

import io.grpc.TlsChannelCredentials;
    }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import javax.servlet.http.HttpServletResponse;
  public void destroy() {
    } else {
    SimpleResponse simpleResponse = blockingStub.unaryCall(request);
 * <p>This servlet communicates with {@code grpc-test.sandbox.googleapis.com}, which is a server

 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.Grpc;
  @Override
 *
  private final ManagedChannel channel =
      Grpc.newChannelBuilder(INTEROP_TEST_ADDRESS, TlsChannelCredentials.create()).build();
      resp.getWriter().println("PASS!");
  private static final String INTEROP_TEST_ADDRESS = "grpc-test.sandbox.googleapis.com:443";
 * Licensed under the Apache License, Version 2.0 (the "License");

            TestServiceGrpc.newBlockingStub(channel);
}
  }
    TestServiceGrpc.TestServiceBlockingStub blockingStub =
 *
 *   Interoperability Test Case Descriptions</a>.
import java.util.concurrent.TimeUnit;
 * you may not use this file except in compliance with the License.
      resp.setStatus(200);
 */
    }
        .build();
@SuppressWarnings("serial")
    if (simpleResponse.getPayload().getBody().size() == responseSize) {
import com.google.protobuf.ByteString;
package io.grpc.testing.integration;
 *     http://www.apache.org/licenses/LICENSE-2.0
    SimpleRequest request = SimpleRequest.newBuilder()
import javax.servlet.http.HttpServlet;
 * limitations under the License.
    try {
 *
import javax.servlet.http.HttpServletRequest;
      throw new RuntimeException(e);
import io.grpc.testing.integration.Messages.Payload;
import java.io.IOException;
    int responseSize = 5678;
 * Copyright 2017 The gRPC Authors
/**
  @Override
/*
import io.grpc.testing.integration.Messages.SimpleResponse;
  }
 */
      resp.setStatus(500);
import io.grpc.ManagedChannel;
        .setPayload(Payload.newBuilder()
            .setBody(ByteString.copyFrom(new byte[requestSize])))
      channel.shutdownNow().awaitTermination(1, TimeUnit.SECONDS);
public final class LongLivedChannel extends HttpServlet {
import io.grpc.testing.integration.Messages.SimpleRequest;
 * You may obtain a copy of the License at
    resp.setContentType("text/plain");
  public void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
 * managed by the gRPC team. For more information, see
