 *

 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
 *
   *
package io.grpc.internal;
 * you may not use this file except in compliance with the License.
   * Returns an executor for scheduling provided by the transport. The service should be configured
  /**
   * be processed on a separate thread. May only be called once.
import io.grpc.InternalChannelz.SocketStats;
 * You may obtain a copy of the License at
  void shutdownNow(Status reason);
public interface ServerTransport extends InternalInstrumented<SocketStats> {
   */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *
import io.grpc.Status;
import io.grpc.InternalInstrumented;
}
import java.util.concurrent.ScheduledExecutorService;


   * eventually begin failing. New streams "eventually" begin failing because shutdown may need to
 * limitations under the License.
   * <p>The executor may not be used after the transport terminates. The caller should ensure any
 * See the License for the specific language governing permissions and
   */
   * should be closed with the provided {@code reason}.
   * to allow cancelled scheduled runnables to be GCed.
  /**
 */
/*
   * outstanding tasks are cancelled when the transport terminates.
 * Copyright 2015 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");

/** An inbound connection. */
  void shutdown();
  /**
   */
  ScheduledExecutorService getScheduledExecutorService();
 * distributed under the License is distributed on an "AS IS" BASIS,
   * Initiates an orderly shutdown of the transport. Existing streams continue, but new streams will
   * Initiates a forceful shutdown in which preexisting and new calls are closed. Existing calls

