
 * You may obtain a copy of the License at
  public static <T extends Message> Metadata.BinaryMarshaller<T> metadataMarshaller(T instance) {
   *
import com.google.protobuf.Message;
   * Create a {@link Marshaller} for protos of the same type as {@code defaultInstance}.
   *

 *
   * Produce a metadata key for a generated protobuf type.
  /**
  private ProtoUtils() {
  /**
/**
   * Creates a {@link Marshaller} for protos of the same type as {@code defaultInstance} and a
  /**
 * Copyright 2014 The gRPC Authors
 * you may not use this file except in compliance with the License.
   * @since 1.0.0
import io.grpc.protobuf.lite.ProtoLiteUtils;
  public static <T extends Message> Marshaller<T> marshallerWithRecursionLimit(T defaultInstance,
   */
   * Sets the global registry for proto marshalling shared across all servers and clients.
    return ProtoLiteUtils.marshallerWithRecursionLimit(defaultInstance, recursionLimit);
   * Produce a metadata marshaller for a protobuf type.
 *
  }
 * Unless required by applicable law or agreed to in writing, software
  public static void setExtensionRegistry(ExtensionRegistry registry) {
package io.grpc.protobuf;
        metadataMarshaller(instance));
import com.google.protobuf.ExtensionRegistry;
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
   * @since 1.56.0
  /**

  public static <T extends Message> Marshaller<T> marshaller(final T defaultInstance) {
   * registries per Process, Server, Channel, Service, or Method.  This is intentional until there
   * {@link #setExtensionRegistry}, but not to modify the underlying object.
 * limitations under the License.
   * @since 1.16.0
   *

    return ProtoLiteUtils.marshaller(defaultInstance);
   *
 */
  }
   *
    return ProtoLiteUtils.metadataMarshaller(instance);
 * Utility methods for using protobuf with grpc.
   */
/*
   */
   * <p>Warning:  This API will likely change over time.  It is not possible to have separate
   *
 * See the License for the specific language governing permissions and
 * distributed under the License is distributed on an "AS IS" BASIS,
 *     http://www.apache.org/licenses/LICENSE-2.0

    return Metadata.Key.of(
   * is a more appropriate API to set them.
   * @since 1.13.0
 */
   */
   *

}
  public static <T extends Message> Metadata.Key<T> keyForProto(T instance) {
      int recursionLimit) {
        instance.getDescriptorForType().getFullName() + Metadata.BINARY_HEADER_SUFFIX,
    ProtoLiteUtils.setExtensionRegistry(registry);
   * custom limit for the recursion depth. Any negative number will leave the limit as its default
   * value as defined by the protobuf library.
   * {@code MethodDescriptor.Marshaller} for the time being.
 *


  }
  /**
   *
 * Licensed under the Apache License, Version 2.0 (the "License");
   * @since 1.0.0
   * <p>If you need custom parsing behavior for protos, you will need to make your own
import io.grpc.MethodDescriptor.Marshaller;
   */

  }
public final class ProtoUtils {
import io.grpc.Metadata;
   * <p>Warning:  Do NOT modify the extension registry after setting it.  It is thread safe to call
