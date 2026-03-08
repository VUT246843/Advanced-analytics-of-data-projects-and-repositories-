 * You may obtain a copy of the License at
    return status;
 * A command to trigger close and close all streams. It is buffered differently than normal close
}
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
 */
 *     http://www.apache.org/licenses/LICENSE-2.0
/**
 * Copyright 2016 The gRPC Authors

  public Status getStatus() {
 *
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Unless required by applicable law or agreed to in writing, software
/*
  private final Status status;
import io.grpc.Status;
    this.status = status;
  }


  }
 */
 *
  public ForcefulCloseCommand(Status status) {
 * you may not use this file except in compliance with the License.
 * and also includes reason for closure.
package io.grpc.netty;
class ForcefulCloseCommand extends WriteQueue.AbstractQueuedCommand {

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

