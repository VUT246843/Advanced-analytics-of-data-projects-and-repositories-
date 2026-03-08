
 *
  public static BinaryLog createBinaryLog() throws IOException {
   * up.

    return new BinaryLogProviderImpl(sink);
import java.io.IOException;
 *
 * Unless required by applicable law or agreed to in writing, software
    return new BinaryLogProviderImpl(sink, configStr);
   */
 *
 */
  /**
 * You may obtain a copy of the License at
   */
}
  public static BinaryLog createBinaryLog(BinaryLogSink sink) throws IOException {
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/4017")
   * and a config string as defined by
 * limitations under the License.
  /**
import io.grpc.BinaryLog;
 * See the License for the specific language governing permissions and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
   */
  public static BinaryLog createBinaryLog(BinaryLogSink sink, String configStr) throws IOException {
public final class BinaryLogs {
  }

import io.grpc.ExperimentalApi;

/*
 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
 * distributed under the License is distributed on an "AS IS" BASIS,

   *   A16-binary-logging</a>.
   * Deprecated and will be removed in a future version of gRPC.
   * <a href="https://github.com/grpc/proposal/blob/master/A16-binary-logging.md">
  }
    return new BinaryLogProviderImpl();
package io.grpc.protobuf.services;
  @Deprecated
  }
   * Creates a binary log that writes to a temp file. <b>Warning:</b> this implementation is
 * Copyright 2018, gRPC Authors All rights reserved.
   * Creates a binary log with a custom {@link BinaryLogSink} for receiving the logged data,
 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
   * not performance optimized, and RPCs will experience back pressure if disk IO does not keep
  private BinaryLogs() {}

