      implements Metadata.BinaryMarshaller<T> {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.




    }

        return message;
                break;
        if (protoStream.parser() == parser) {
 */
import com.google.protobuf.ExtensionRegistryLite;

            if ((ref = bufs.get()) == null || (buf = ref.get()) == null || buf.length < size) {
 *
 *

      T defaultInstance, int recursionLimit) {
        // are immutable.

 * Copyright 2014 The gRPC Authors
   * Produce a metadata marshaller for a protobuf type.
      return (Class<T>) defaultInstance.getClass();
import com.google.common.annotations.VisibleForTesting;
import io.grpc.MethodDescriptor.PrototypeMarshaller;
    private final T defaultInstance;
  public static <T extends MessageLite> Marshaller<T> marshallerWithRecursionLimit(
   * is a more appropriate API to set them.
      CodedInputStream cis = null;
import io.grpc.Metadata;
    @Override
    MessageMarshaller(T defaultInstance, int recursionLimit) {

import io.grpc.Status;
@ExperimentalApi("Will remain experimental as protobuf lite API is not stable")
            }
   * @since 1.56.0
import java.io.IOException;
   * @since 1.0.0
   *
          }
        throw new RuntimeException(e);
   */
        throw new IllegalArgumentException(ipbe);
            if (remaining != 0) {

   * {@code MethodDescriptor.Marshaller} for the time being.
import java.io.OutputStream;
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.ExperimentalApi;
    }
        }
 * Licensed under the Apache License, Version 2.0 (the "License");
      // when parsing.
    byte[] buf = new byte[BUF_SIZE];
          if (size > 0 && size <= DEFAULT_MAX_MESSAGE_SIZE) {
      try {
    @Override
              remaining -= count;
  /**
        throw Status.INTERNAL.withDescription("Invalid protobuf byte sequence")
   *

        return parseFrom(cis);
        // However, we can't assume the types match, so we have to verify the parser matches.
   * value as defined by the protobuf library.
        }
    }
 *
      cis.setSizeLimit(Integer.MAX_VALUE);
  }
   * Creates a {@link Marshaller} for protos of the same type as {@code defaultInstance}.
    long total = 0;
  private ProtoLiteUtils() {

   *
  /**
  // default visibility to avoid synthetic accessors
 * Utility methods for using protobuf with grpc.
      T message = parser.parseFrom(stream, globalRegistry);
 * API, which this class depends on, is not guaranteed to be stable. This is explained in protobuf
   * <p>If you need custom parsing behavior for protos, you will need to make your own

            T message = (T) ((ProtoInputStream) stream).message();
      this.parser = (Parser<T>) defaultInstance.getParserForType();
            }
      return new ProtoInputStream(value, parser);
  static volatile ExtensionRegistryLite globalRegistry =
      T defaultInstance) {
 *
      return defaultInstance;
          try {
   * @since 1.0.0

   *
  static final int DEFAULT_MAX_MESSAGE_SIZE = 4 * 1024 * 1024;
      ExtensionRegistryLite.getEmptyRegistry();
            byte[] buf;
   * Sets the global registry for proto marshalling shared across all servers and clients.
    }
  }
      }
  /**
    }
      this.defaultInstance = defaultInstance;
  public static <T extends MessageLite> Marshaller<T> marshaller(T defaultInstance) {
              int position = size - remaining;
import io.grpc.MethodDescriptor.Marshaller;
   * <p>Warning:  Do NOT modify the extension registry after setting it.  It is thread safe to call

    // TODO(ejona): consider changing return type to PrototypeMarshaller (assuming ABI safe)
    @Override
      } catch (InvalidProtocolBufferException ipbe) {
            return defaultInstance;
              buf = new byte[size];
        break;

      this.defaultInstance = checkNotNull(defaultInstance, "defaultInstance cannot be null");
              int position = size - remaining;
    @Override
    private final T defaultInstance;
  }
 * documentation at: https://github.com/protocolbuffers/protobuf/blob/main/java/lite.md

        cis = CodedInputStream.newInstance(stream);
import java.lang.ref.Reference;

      // Pre-create the CodedInputStream so that we can remove the size limit restriction
      implements PrototypeMarshaller<T> {
    checkNotNull(from, "inputStream cannot be null!");
 * See the License for the specific language governing permissions and
   */
          } catch (IllegalStateException ignored) {
    checkNotNull(to, "outputStream cannot be null!");
import java.io.InputStream;

        // if not, using the same MethodDescriptor would ensure the parser matches and permit us
    }
    @Override
            .withCause(ipbe).asRuntimeException();
      to.write(buf, 0, r);
    public byte[] toBytes(T value) {
      this.recursionLimit = recursionLimit;

  }
      }
            Reference<byte[]> ref;
   * {@link #setExtensionRegistry}, but not to modify the underlying object.
 * you may not use this file except in compliance with the License.
      try {
    globalRegistry = checkNotNull(newRegistry, "newRegistry");
      }
import java.lang.ref.WeakReference;
   *

      } catch (InvalidProtocolBufferException e) {
   * @since 1.0.0
 * <p>Note that this class will remain experimental for the foreseeable future as the proto lite
    private static final ThreadLocal<Reference<byte[]>> bufs = new ThreadLocal<>();
   * <p>Warning:  This API will likely change over time.  It is not possible to have separate
        stream.checkLastTagWas(0);

  }
            @SuppressWarnings("unchecked")
        // Today the parser is always the same for a given proto, but that isn't guaranteed. Even
 * You may obtain a copy of the License at
      }

      try {
              if (count == -1) {
      // Precisely T since protobuf doesn't let messages extend other messages.
  /**
import com.google.protobuf.MessageLite;
/**
    private final Parser<T> parser;
          } else if (size == 0) {
  @VisibleForTesting
  private static final class MetadataMarshaller<T extends MessageLite>
 * Unless required by applicable law or agreed to in writing, software
            }
import io.grpc.KnownLength;

    @SuppressWarnings("unchecked")
      } catch (IOException e) {
          int size = stream.available();
  private static final int BUF_SIZE = 8192;
 */
              throw new RuntimeException("size inaccurate: " + size + " != " + position);
    // Copied from guava com.google.common.io.ByteStreams because its API is unstable (beta)
            // even though it seems likely there's a bug.
  public static void setExtensionRegistry(ExtensionRegistryLite newRegistry) {
   * The same value as {@link io.grpc.internal.GrpcUtil#DEFAULT_MAX_MESSAGE_SIZE}.
    return total;
    while (true) {
    @SuppressWarnings("unchecked")
      return value.toByteArray();
public final class ProtoLiteUtils {
/*

 * limitations under the License.
        // to enable this optimization.
    }
   */
              }
            // Stream must have been read from, which is a strange state. Since the point of this
    public T getMessagePrototype() {
import static com.google.common.base.Preconditions.checkNotNull;
      }
  private static final class MessageMarshaller<T extends MessageLite>

            // optimization is to be transparent, instead of throwing an error we'll continue,
              int count = stream.read(buf, position, remaining);
      try {
    }
    MetadataMarshaller(T defaultInstance) {
      int r = from.read(buf);
    public T parseBytes(byte[] serialized) {
    @Override
  public static <T extends MessageLite> Metadata.BinaryMarshaller<T> metadataMarshaller(
        cis.setRecursionLimit(recursionLimit);
      if (r == -1) {
   * registries per Process, Server, Channel, Service, or Method.  This is intentional until there
   *
  /**
package io.grpc.protobuf.lite;
      total += r;
    }
            cis = CodedInputStream.newInstance(buf, 0, size);
    private final int recursionLimit;
   */
   */
        if (stream instanceof KnownLength) {
        //
}
 *     http://www.apache.org/licenses/LICENSE-2.0
   * custom limit for the recursion depth. Any negative number will leave the limit as its default
        ProtoInputStream protoStream = (ProtoInputStream) stream;
      if (recursionLimit >= 0) {
    private T parseFrom(CodedInputStream stream) throws InvalidProtocolBufferException {
            return message;

    return new MetadataMarshaller<>(defaultInstance);
import com.google.protobuf.CodedInputStream;
        throw e;
  }
import com.google.protobuf.InvalidProtocolBufferException;
    public Class<T> getMessageClass() {
import com.google.protobuf.Parser;
            int remaining = size;

   *
        e.setUnfinishedMessage(message);
            // buf should not be used after this method has returned.
        // Optimization for in-memory transport. Returning provided object is safe since protobufs
      }
    }
    public InputStream stream(T value) {
   * Creates a {@link Marshaller} for protos of the same type as {@code defaultInstance} and a

        return (T) defaultInstance.getParserForType().parseFrom(serialized, globalRegistry);
  }
      }
      if (stream instanceof ProtoInputStream) {
  static long copy(InputStream from, OutputStream to) throws IOException {
            while (remaining > 0) {
      if (cis == null) {
  /** Copies the data from input stream to output stream. */
  }
              bufs.set(new WeakReference<>(buf));

    @SuppressWarnings("unchecked")
    return new MessageMarshaller<>(defaultInstance, -1);

      }
          }
    return new MessageMarshaller<>(defaultInstance, recursionLimit);
      } catch (InvalidProtocolBufferException ipbe) {
    public T parse(InputStream stream) {
