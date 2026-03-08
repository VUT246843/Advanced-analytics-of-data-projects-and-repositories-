 *
    return callback;
 *
import java.util.concurrent.Executor;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

 *
/*
    return executor;
 *     http://www.apache.org/licenses/LICENSE-2.0
}
import io.grpc.internal.ClientTransport.PingCallback;
  Executor executor() {
    this.callback = callback;

  private final PingCallback callback;

 */
package io.grpc.netty;
/**
 * you may not use this file except in compliance with the License.

 * Copyright 2015 The gRPC Authors
  }
  SendPingCommand(PingCallback callback, Executor executor) {
    this.executor = executor;
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Command sent from the transport to the Netty channel to send a PING frame.
  }

  PingCallback callback() {

class SendPingCommand extends WriteQueue.AbstractQueuedCommand {
 */
  private final Executor executor;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * See the License for the specific language governing permissions and
 * You may obtain a copy of the License at
 * limitations under the License.
 * Unless required by applicable law or agreed to in writing, software
