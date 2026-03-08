 * limitations under the License.
   * Detaches the underlying data source from this instance and transfers to an {@link
 * ownership of the underlying data source. That's said, the detached InputStream is responsible
/**

 *     http://www.apache.org/licenses/LICENSE-2.0
package io.grpc;
 * Unless required by applicable law or agreed to in writing, software
}
 * for releasing its resources after use. The detached InputStream preserves internal states of
 * states of detached data source and is no longer consumable as if the data source is exhausted.
  InputStream detach();
   * zero bytes of data.
 * the underlying data source. Data can be consumed through the detached InputStream as if being
 */

 * Copyright 2021 The gRPC Authors
   * InputStream}. Detaching data from an already-detached instance gives an InputStream with

 * continually consumed through the original instance. The original instance discards internal

public interface Detachable {
 */
 * with {@link HasByteBuffer}, a custom {@link io.grpc.MethodDescriptor.Marshaller} can take
 * over the ownership of buffers containing inbound data and perform delayed deserialization.
 *
 * <p>A normal usage of this API is to extend the lifetime of the data source owned by the
 * You may obtain a copy of the License at
 *
  /**
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * transferred to a new instance of the same kind. The detached InputStream takes over the
 * Licensed under the Apache License, Version 2.0 (the "License");
/*
 *
import java.io.InputStream;
   *
   */
 * See the License for the specific language governing permissions and
 *
 * An extension of {@link InputStream} that allows the underlying data source to be detached and
 * you may not use this file except in compliance with the License.
 * original instance for doing extra processing before releasing it. For example, when combined
