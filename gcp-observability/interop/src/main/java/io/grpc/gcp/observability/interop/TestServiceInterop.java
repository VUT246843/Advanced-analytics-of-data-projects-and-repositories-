 * Copyright 2023 The gRPC Authors
    if (args.length < 1) {
    }
      client = false;
    System.exit(1);
    } else {

      client = true;
 *
    } else if ("client".equals(args[0])) {
}
  }
      usage();
  private static void usage() {
 * Unless required by applicable law or agreed to in writing, software
/*
      return;
      usage();
    if ("server".equals(args[0])) {
 * you may not use this file except in compliance with the License.
    }

 *     http://www.apache.org/licenses/LICENSE-2.0
    args = Arrays.asList(args).subList(1, args.length).toArray(new String[0]);
    }
package io.grpc.gcp.observability.interop;
 */
  public static void main(String[] args) throws Exception {
        TestServiceClient.main(args);
      } else {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
public final class TestServiceInterop {
      return;
import io.grpc.testing.integration.TestServiceClient;
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.gcp.observability.GcpObservability;
 * You may obtain a copy of the License at
    boolean client;
import io.grpc.testing.integration.TestServiceServer;
import java.util.Arrays;
 * Combined interop client and server for observability testing.

 */
 *
      }
  }

/**
        TestServiceServer.main(args);
    try (GcpObservability gcpObservability = GcpObservability.grpcInit()) {
      if (client) {
    System.out.println("Usage: client|server [ARGS...]");
 * limitations under the License.
