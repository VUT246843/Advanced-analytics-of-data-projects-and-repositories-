public final class InternalCronetCallOptions {
   */
 * usage internal to the gRPC team. If you *really* think you need to use this, contact the gRPC
/*
      annotations = Collections.emptyList();
 * Internal accessor class for call options using with the Cronet transport. This is intended for
  // Prevent instantiation
   * buffer can be customized via {@link #withReadBufferSize(CallOptions, int)}.
import io.grpc.Internal;
        callOptions.getOption(CronetClientStream.CRONET_ANNOTATIONS_KEY);
   */
    return callOptions.withOption(CronetClientStream.CRONET_READ_BUFFER_SIZE_KEY, size);
    return callOptions.getOption(CronetClientStream.CRONET_READ_BUFFER_SIZE_KEY);
@Internal
 *     http://www.apache.org/licenses/LICENSE-2.0
 */
   * are attached via {@link #withAnnotation(CallOptions, Object)}.
   * Returns Cronet read buffer size for gRPC included in the given {@code callOptions}. Read
    if (annotations == null) {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    }
  }
package io.grpc.cronet;

import java.util.Collection;
import io.grpc.CallOptions;

 *
  /**

 *
 *
 * you may not use this file except in compliance with the License.
   * Returns Cronet annotations for gRPC included in the given {@code callOptions}. Annotations


 * You may obtain a copy of the License at
  }
 * limitations under the License.
 * Copyright 2019 The gRPC Authors
 */
  private InternalCronetCallOptions() {}
}
 * team first.
  /**


  public static int getReadBufferSize(CallOptions callOptions) {
  public static CallOptions withAnnotation(CallOptions callOptions, Object annotation) {
 * See the License for the specific language governing permissions and
 * Licensed under the Apache License, Version 2.0 (the "License");
/**

  public static Collection<Object> getAnnotations(CallOptions callOptions) {
    return CronetClientStream.withAnnotation(callOptions, annotation);
  public static CallOptions withReadBufferSize(CallOptions callOptions, int size) {
    return annotations;
import java.util.Collections;
    Collection<Object> annotations =
  }
  }
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
