 * A command to trigger close and allow streams naturally close.
  }
 * Copyright 2021 The gRPC Authors
import com.google.common.base.Preconditions;
  private final String goAwayDebugString;
 */
  }
    return graceTimeUnit;
  public GracefulServerCloseCommand(String goAwayDebugString) {
  }
/**
    this.graceTimeUnit = graceTimeUnit;
 * See the License for the specific language governing permissions and
 *     http://www.apache.org/licenses/LICENSE-2.0
  }

    this.graceTime = graceTime;
 * distributed under the License is distributed on an "AS IS" BASIS,


}
 *
  }
 * Licensed under the Apache License, Version 2.0 (the "License");
  public GracefulServerCloseCommand(
  public long getGraceTime() {

  /** Has no meaning if {@code getGraceTimeUnit() == null}. */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Unless required by applicable law or agreed to in writing, software
    this.goAwayDebugString = Preconditions.checkNotNull(goAwayDebugString, "goAwayDebugString");

  public String getGoAwayDebugString() {
 *
    return graceTime;

  private final long graceTime;
    return goAwayDebugString;
 * limitations under the License.
 *
    this(goAwayDebugString, -1, null);

      String goAwayDebugString, long graceTime, TimeUnit graceTimeUnit) {

package io.grpc.netty;
 * you may not use this file except in compliance with the License.
  public TimeUnit getGraceTimeUnit() {
 */
  private final TimeUnit graceTimeUnit;
/*
 * You may obtain a copy of the License at
import java.util.concurrent.TimeUnit;
class GracefulServerCloseCommand extends WriteQueue.AbstractQueuedCommand {
