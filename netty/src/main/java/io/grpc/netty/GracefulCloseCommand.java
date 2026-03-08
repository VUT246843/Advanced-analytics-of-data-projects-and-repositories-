/**
}
class GracefulCloseCommand extends WriteQueue.AbstractQueuedCommand {
package io.grpc.netty;
  public GracefulCloseCommand(Status status) {
  }
 */
 * Copyright 2016 The gRPC Authors
  }

 *
  private final Status status;
 *
 * See the License for the specific language governing permissions and
 * A command to trigger close. It is buffered differently than normal close and also includes
    return status;
 * reason for closure.
 * Licensed under the Apache License, Version 2.0 (the "License");
    this.status = status;
import io.grpc.Status;
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * You may obtain a copy of the License at
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.


 * limitations under the License.
 */

/*
 * you may not use this file except in compliance with the License.

  public Status getStatus() {
