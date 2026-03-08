  InternalLogId getLogId();
   */
 */
   *
 * Copyright 2017 The gRPC Authors
 *
 * distributed under the License is distributed on an "AS IS" BASIS,
@Internal
 */
 * An internal class. Do not use.
   * Returns an ID that is primarily used in debug logs. It usually contains the class name and a
package io.grpc;

 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Unless required by applicable law or agreed to in writing, software
/*
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.

}
 * You may obtain a copy of the License at
 * <p>A loggable ID, unique for the duration of the program.
 * limitations under the License.
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
  /**
public interface InternalWithLogId {
 * See the License for the specific language governing permissions and
   * Object#toString} results.
/**
   * <p>The subclasses of this interface usually want to include the log ID in their {@link
   * numeric ID that is unique among the instances.
