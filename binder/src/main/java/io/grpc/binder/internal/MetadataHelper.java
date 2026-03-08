        bytesRead += numValueBytes;
        }
  /** The generic metadata marshaller we use for reading parcelables from the transport. */
    if (n == 0) {
      implements Metadata.BinaryStreamMarshaller<P> {
  /** A marshaller for passing parcelables in gRPC {@link Metadata} */
            throw Status.RESOURCE_EXHAUSTED
        // We know that BlockPool will give us a buffer at least as large as the max space for all
    @Nullable private final Parcelable.Creator<P> creator;
      parcel.writeByteArray(name);
  }
   */
 * <ol>
            total += read;

 * The sentinel int at the start of a value may indicate bad metadata. When this happens, no more
        try {
        int parcelableSize = parcel.dataPosition() - parcelableStartPos;
      if (numValueBytes == PARCELABLE_SENTINEL) {
   * @param metadata The {@link Metadata} to write.
    Object[] serialized = InternalMetadata.serializePartial(metadata);
      new ParcelableMetadataMarshaller<>(null, true);
      } else {
        throw Status.INTERNAL.withDescription("Unrecognized metadata sentinel").asException();
      parcel.writeInt(0);
      }

      this.creator = creator;
import android.os.Parcel;
          serialized[i * 2 + 1] = InternalMetadata.parsedValue(TRANSPORT_INBOUND_MARSHALLER, value);
        byte[] buffer = BlockPool.acquireBlock();
 * you may not use this file except in compliance with the License.
              .asException();
          throw Status.INTERNAL
   * @param parcel The {@link Parcel} to read from.
          // value's type anyway.
    public ParcelableMetadataMarshaller(
          BlockPool.releaseBlock(buffer);
  /** Indicates the following value is a parcelable. */
        try {
      Object value = serialized[i * 2 + 1];
      parcel.writeInt(name.length);
      return new ParcelableInputStream<>(creator, value, immutableType);
      } else {
    // For enforcing the maximum allowed parcelable data (see InboundParcelablePolicy).
      byte[] name = (byte[]) serialized[i * 2];
 *   <li>name (byte[])
        if (!policy.shouldAcceptParcelableMetadataValues()) {
 *
          throw Status.PERMISSION_DENIED

          // readParcelable(Classloader, Class<>) requires SDK 33 and at this layer we can't know
        return ((ParcelableInputStream<P>) stream).getParcelable();

            if (read == -1) {
    int parcelableBytesRead = 0;
 * <p>Metadata is written to a parcel as a single int for the number of name/value pairs, followed
import java.io.IOException;
   * Write a Metadata instance to a Parcel.
      return new Metadata();
   *
      if (stream instanceof ParcelableInputStream) {
        //
      }
      bytesRead += 4;
import android.util.AndroidRuntimeException;
    }
 */
    }
    // For enforcing the header-size limit. Doesn't include parcelable data.
 *     http://www.apache.org/licenses/LICENSE-2.0

  /**
        // An InputStream which wasn't created by ParcelableUtils, which means there's another use
            int read = stream.read(buffer, total, buffer.length - total);
    if (n == 0) {
            throw Status.INTERNAL.withDescription("Read null parcelable in metadata").asException();
        // names and values so it'll certainly be large enough (and the limit is only 8k so this
 *   <li>name length (int)
  private MetadataHelper() {}
          throw Status.RESOURCE_EXHAUSTED
 * You may obtain a copy of the License at


 * distributed under the License is distributed on an "AS IS" BASIS,

 * data follows the sentinel.
        int parcelableStartPos = parcel.dataPosition();
        parcel.writeByteArray(valueBytes);
        parcel.writeInt(valueBytes.length);
  }
 *
        if (parcelableBytesRead > policy.getMaxParcelableMetadataSize()) {
    if (numBytes > 0) {
    Object[] serialized = new Object[n * 2];
    }
 * Unless required by applicable law or agreed to in writing, software
    }
      throws StatusException, IOException {
 *
          @SuppressWarnings("deprecation")
package io.grpc.binder.internal;
        } finally {
 * Copyright 2020 The gRPC Authors
        InboundParcelablePolicy policy = attributes.get(BinderTransport.INBOUND_PARCELABLE_POLICY);
        // is fine).
          parcel.writeInt(total);
      } else {
              .withDescription("Failure reading parcelable in metadata")
 * Licensed under the Apache License, Version 2.0 (the "License");
    if (bytesRead + numBytes > GrpcUtil.DEFAULT_MAX_HEADER_LIST_SIZE) {
        }
        // of Metadata.BinaryStreamMarshaller. Just read the bytes.
          int total = 0;
        parcelableBytesRead += parcelableSize;
import android.os.Parcelable;
 */
  }
      throw Status.RESOURCE_EXHAUSTED.withDescription("Metadata too large").asException();

        }
  public static Metadata readMetadata(Parcel parcel, Attributes attributes) throws StatusException {
            "Can't unmarshall a parcelable from a regular byte stream");
        } catch (AndroidRuntimeException are) {
    public P parseStream(InputStream stream) {

   * Read a Metadata instance from a Parcel.
    int bytesRead = 0;
      }
  private static final int PARCELABLE_SENTINEL = -1;
import io.grpc.Attributes;
import io.grpc.binder.InboundParcelablePolicy;
import javax.annotation.Nullable;
            parcel.writeByteArray(buffer, 0, total);
 * limitations under the License.
 * </ol>

                  "Inbound Parcelables too large according to policy (see InboundParcelablePolicy)")
import java.io.InputStream;
import io.grpc.Status;
    @SuppressWarnings("unchecked")
  }
public final class MetadataHelper {
              .asException();
      parcel.readByteArray(res);
import io.grpc.StatusException;
      } else if (value instanceof ParcelableInputStream) {
import io.grpc.InternalMetadata;
    public InputStream toStream(P value) {
                .asException();
  /**
      int numValueBytes = parcel.readInt();
          if (total == buffer.length) {
          Parcelable value = parcel.readParcelable(MetadataHelper.class.getClassLoader());
      if (value instanceof byte[]) {
    @Override
          }
    for (int i = 0; i < n; i++) {
              .withCause(are)
      int numNameBytes = parcel.readInt();
 * Helper class for reading &amp; writing metadata to parcels.
        byte[] valueBytes = (byte[]) value;
   *
  public static final class ParcelableMetadataMarshaller<P extends Parcelable>
import io.grpc.internal.GrpcUtil;
      return;
    }
      this.immutableType = immutableType;
   */
              break;
  private static final Metadata.BinaryStreamMarshaller<Parcelable> TRANSPORT_INBOUND_MARSHALLER =
    }

    private final boolean immutableType;
        ((ParcelableInputStream) value).writeToParcel(parcel);
/**
      serialized[i * 2] = name;
              .withDescription("Parcelable metadata values not allowed")
      byte[] name = readBytesChecked(parcel, numNameBytes, bytesRead);
        serialized[i * 2 + 1] = value;
          }
}
 *   <li>value length OR sentinel (int)
            }
      } else if (numValueBytes < 0) {
          if (value == null) {
 * See the License for the specific language governing permissions and
                .withDescription("Metadata value too large")
          InputStream stream = (InputStream) value;
 *
  /** Read a byte array checking that we're not reading too much. */
    }
        parcel.writeInt(PARCELABLE_SENTINEL);
  public static void writeMetadata(Parcel parcel, @Nullable Metadata metadata)
 * by the following pattern for each pair.
    for (int i = 0; i < n; i++) {
/*
    byte[] res = new byte[numBytes];
 *   <li>value (byte[] OR Parcelable)
          while (total < buffer.length) {
          }
        }

              .withDescription(
 *
    }
    @Override
  private static byte[] readBytesChecked(Parcel parcel, int numBytes, int bytesRead)
        byte[] value = readBytesChecked(parcel, numValueBytes, bytesRead);
    return InternalMetadata.newMetadataWithParsedValues(n, serialized);
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      bytesRead += 4;
    parcel.writeInt(n);
        @Nullable Parcelable.Creator<P> creator, boolean immutableType) {

    return res;
          }
      bytesRead += numNameBytes;
      throws StatusException {
    }
    int n = metadata != null ? InternalMetadata.headerCount(metadata) : 0;
   * @param parcel The {@link Parcel} to write to.
        throw new UnsupportedOperationException(
          if (total > 0) {
import io.grpc.Metadata;
    int n = parcel.readInt();
              .asException();
 *
