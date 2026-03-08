    /**

  }
 * Unless required by applicable law or agreed to in writing, software
 *
 * See the License for the specific language governing permissions and
     * builder.
 *
}
    T build(String[] args);
   * Builder for the {@link Configuration}.
 * distributed under the License is distributed on an "AS IS" BASIS,
 * limitations under the License.
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * you may not use this file except in compliance with the License.
     */
 * You may obtain a copy of the License at
 * Configuration for a benchmark application.
   * @param <T> The type of {@link Configuration} that this builder creates.
     */
/*
/**


public interface Configuration {
    /**
   */
     * Prints the command-line usage for the application based on the options supported by this
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  interface Builder<T extends Configuration> {
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
 */
 */
    void printUsage();
     * Builds the {@link Configuration} from the given command-line arguments.
     * @throws IllegalArgumentException if unable to build the configuration for any reason.
package io.grpc.benchmarks.qps;
 * Copyright 2015 The gRPC Authors
