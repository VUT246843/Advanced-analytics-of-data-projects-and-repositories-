      com.google.rpc.Status statusProto, Metadata metadata, Throwable cause) {
   * are set from the code and message in {@code statusProto}. {@code statusProto} will be
   * @since 1.3.0
    metadata.discardAll(STATUS_DETAILS_KEY);
        return fromStatusAndTrailers(e.getStatus(), e.getTrailers());

   * Convert a {@link com.google.rpc.Status} instance to a {@link StatusRuntimeException} with
   * the returned {@link StatusRuntimeException}.
   * @since 1.3.0
  }

      com.google.rpc.Status statusProto, Metadata metadata) {
   * returned {@link StatusException}.
/** Utility methods for working with {@link com.google.rpc.Status}. */
    Metadata metadata = new Metadata();
import io.grpc.Status;
   *
  /**
   *
   *
   * description are set from the code and message in {@code statusProto}. {@code statusProto} will

import io.grpc.Metadata;
 *
   * {@code status} param to generate a {@code google.rpc.Status}.
  /**
        checkArgument(
    checkArgument(status.getCode().value() == statusProto.getCode(), "invalid status code");
    return toStatus(statusProto).asException(toMetadata(statusProto));
  }
 * limitations under the License.
    return toStatus(statusProto).asRuntimeException(toMetadata(statusProto));
   */
   * @throws IllegalArgumentException if an embedded {@link com.google.rpc.Status} is found and its
   */
import javax.annotation.Nullable;
   * @throws IllegalArgumentException if the value of {@code statusProto.getCode()} is not a valid
   * <p>The returned {@link StatusException} will wrap a {@link Status} whose code and description
   * Extract a {@link com.google.rpc.Status} instance from the causal chain of a {@link Throwable}.
@ExperimentalApi("https://github.com/grpc/grpc-java/issues/4695")
  /**

   * metadata and the root exception thrown. The exception isn't propagated over the wire.
    return statusBuilder.build();
  /**

      Status status, @Nullable Metadata trailers) {
import static com.google.common.base.Preconditions.checkArgument;
    return metadata;
   * @throws IllegalArgumentException if the value of {@code statusProto.getCode()} is not a valid
   *     gRPC status code.
   * @throws IllegalArgumentException if the value of {@code statusProto.getCode()} is not a valid
   *     gRPC status code.
   * serialized and added to {@code metadata}. {@code metadata} will be set as the metadata of the
  }
 * See the License for the specific language governing permissions and
   * @throws IllegalArgumentException if the value of {@code statusProto.getCode()} is not a valid
        StatusRuntimeException e = (StatusRuntimeException) cause;
package io.grpc.protobuf;
   */
   * be serialized and added to {@code metadata}. {@code metadata} will be set as the metadata of
   *
   * @since 1.3.0
   *
    checkNotNull(status, "status");
      cause = cause.getCause();
        .setCode(status.getCode().value());

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
      } else if (cause instanceof StatusRuntimeException) {
  }
        return fromStatusAndTrailers(e.getStatus(), e.getTrailers());
      com.google.rpc.Status statusProto = trailers.get(STATUS_DETAILS_KEY);
  private static Status toStatus(com.google.rpc.Status statusProto) {
  public static StatusException toStatusException(com.google.rpc.Status statusProto) {
  }
            "com.google.rpc.Status code must match gRPC status code");
  }
    return toStatus(statusProto).asRuntimeException(toMetadata(statusProto, metadata));
    }
   * @since 1.3.0
    metadata.put(STATUS_DETAILS_KEY, statusProto);
   * @since 1.3.0
    if (status.getDescription() != null) {
      statusBuilder.setMessage(status.getDescription());
      if (statusProto != null) {
    // fall-back to status, this is useful if the error is local. e.g. Server is unavailable.

   *
  @Nullable
  public static StatusRuntimeException toStatusRuntimeException(
   * serialized and added to {@code metadata}. {@code metadata} will be set as the metadata of the
    }
 *     http://www.apache.org/licenses/LICENSE-2.0
      }
}
   * are set from the code and message in {@code statusProto}. {@code statusProto} will be
  }
   * {@code cause} of the returned {@link StatusException}.
public final class StatusProto {
  public static StatusException toStatusException(
   */
   */
        return statusProto;
          "grpc-status-details-bin",
   * Convert a {@link com.google.rpc.Status} instance to a {@link StatusException} with additional




   *
import io.grpc.StatusException;
      if (cause instanceof StatusException) {
 */
   * @since 1.11.0
   * additional metadata.
   * are set from the code and message in {@code statusProto}. {@code statusProto} will be
 * Unless required by applicable law or agreed to in writing, software
   * returned {@link StatusException}. The {@link Throwable} is the exception that is set as the
    metadata.put(STATUS_DETAILS_KEY, statusProto);
   *     code does not match the gRPC {@link Status} code.
   * Convert a {@link com.google.rpc.Status} instance to a {@link StatusRuntimeException}.
 * Copyright 2017 The gRPC Authors
   * @since 1.3.0
            status.getCode().value() == statusProto.getCode(),
  private StatusProto() {}
    com.google.rpc.Status.Builder statusBuilder = com.google.rpc.Status.newBuilder()
   * serialized and placed into the metadata of the returned {@link StatusException}.
   *     gRPC status code.
   *
   * @throws IllegalArgumentException if the value of {@code statusProto.getCode()} is not a valid
    while (cause != null) {
        StatusException e = (StatusException) cause;
  public static com.google.rpc.Status fromStatusAndTrailers(
/*
  private static Metadata toMetadata(com.google.rpc.Status statusProto, Metadata metadata) {
  public static com.google.rpc.Status fromThrowable(Throwable t) {
  private static Metadata toMetadata(com.google.rpc.Status statusProto) {
   *
  }
   *     gRPC status code.


    }
   * Extracts the {@code google.rpc.Status} from trailers, and makes sure they match the gRPC
    Status status = Status.fromCodeValue(statusProto.getCode());
    return null;
      Metadata.Key.of(
 * distributed under the License is distributed on an "AS IS" BASIS,

   * description are set from the code and message in {@code statusProto}. {@code statusProto} will
    return toStatus(statusProto).withCause(cause).asException(toMetadata(statusProto, metadata));
 * You may obtain a copy of the License at
   * be serialized and placed into the metadata of the returned {@link StatusRuntimeException}.
import io.grpc.ExperimentalApi;
  }
    Throwable cause = checkNotNull(t, "t");
 *

   */
  /**
   *
    return status.withDescription(statusProto.getMessage());
   * metadata.
  public static StatusRuntimeException toStatusRuntimeException(com.google.rpc.Status statusProto) {
   * @return the embedded google.rpc.Status
      com.google.rpc.Status statusProto, Metadata metadata) {
    if (trailers != null) {
   * {@code status}. If the trailers do not contain a {@code google.rpc.Status}, it uses
    return metadata;
   *
  private static final Metadata.Key<com.google.rpc.Status> STATUS_DETAILS_KEY =
 * you may not use this file except in compliance with the License.
   * @return the extracted {@link com.google.rpc.Status} instance, or {@code null} if none exists.
import static com.google.common.base.Preconditions.checkNotNull;
      }
  public static StatusException toStatusException(
   * <p>The returned {@link StatusException} will wrap a {@link Status} whose code and description
   *
    checkNotNull(metadata, "metadata must not be null");
 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
   * <p>The returned {@link StatusRuntimeException} will wrap a {@link Status} whose code and
   *     gRPC status code.
import io.grpc.StatusRuntimeException;
   * Convert a {@link com.google.rpc.Status} instance to a {@link StatusException}.
 *
  /**
   * <p>The returned {@link StatusException} will wrap a {@link Status} whose code and description
   * Convert a {@link com.google.rpc.Status} instance to a {@link StatusException} with additional
   */
import io.grpc.protobuf.lite.ProtoLiteUtils;
    return toStatus(statusProto).asException(toMetadata(statusProto, metadata));
   * <p>The returned {@link StatusRuntimeException} will wrap a {@link Status} whose code and
          ProtoLiteUtils.metadataMarshaller(com.google.rpc.Status.getDefaultInstance()));
