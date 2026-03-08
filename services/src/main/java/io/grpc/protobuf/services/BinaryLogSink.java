 * See the License for the specific language governing permissions and
package io.grpc.protobuf.services;
 *
 */
  void write(MessageLite message);
 * You may obtain a copy of the License at
 *     http://www.apache.org/licenses/LICENSE-2.0
   */


import io.grpc.ExperimentalApi;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 */
  /**
 *
 *
 * Copyright 2018 The gRPC Authors
 * Unless required by applicable law or agreed to in writing, software
}
 * Licensed under the Apache License, Version 2.0 (the "License");

public interface BinaryLogSink extends Closeable {
 * distributed under the License is distributed on an "AS IS" BASIS,
 * A class that accepts binary log messages.
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/4017")
 * limitations under the License.
   * Writes the {@code message} to the destination.
/*
 * you may not use this file except in compliance with the License.
import java.io.Closeable;
import com.google.protobuf.MessageLite;
/**
