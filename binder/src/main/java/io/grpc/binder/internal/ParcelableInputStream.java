    P value = (P) parcel.readParcelable(classLoader);
   *

    return result;
 *   <li>To wrap a Parcelable instance we plan to send.
  @Override

      return 0;
  public String toString() {
    } else {
 *
  @Override
   * Write the {@link Parcelable} this stream wraps to the given {@link Parcel}.

    return "ParcelableInputStream[V: " + value + "]";
    // readParcelable(Classloader, Class<P>) requires SDK 33 and this class isn't typesafe anyway.
   * object, allowing the Parcel to be recycled after calling this method.
    return delegateStream;

   * @return The number of bytes written to the parcel.
  @Override
      return sharableValue;
import android.os.Parcelable;
    return new ParcelableInputStream<>(creator, value, false);
    @SuppressWarnings("deprecation")
  ParcelableInputStream(
 * An inputstream to serialize a single Android Parcelable object for gRPC calls, with support for
    return true;
    }
    return getDelegateStream().read();
  static <P extends Parcelable> ParcelableInputStream<P> forImmutableInstance(
  private InputStream getDelegateStream() {
   * Get the parcelable as if it had been serialized/de-serialized.
 * serializing to a native Android Parcel, and for when a Parcelable is sent in-process.
      byte[] res = parcel.marshall();
 */
  public void close() throws IOException {

  @SuppressWarnings("unchecked")
 * <p>For in-process gRPC calls, the same InputStream used to send the Parcelable (the first case),
  @Nullable InputStream delegateStream;
 * Copyright 2020 The gRPC Authors
  }
    if (delegateStream != null) {
    checkArgument(creator != null || safeToReturnValue);
    if (n <= 0) {

  @Nullable P sharableValue;
   *
 * #writeToParcel}.
    }
 *
   * instance was created with #readFromParcel), the value will be returned directly.
    Parcel parcel = Parcel.obtain();

  static <P extends Parcelable> ParcelableInputStream<P> forInstance(
 * See the License for the specific language governing permissions and

    }
 *
   * <p>This will retain any android-specific data (e.g. file descriptors) which can't simply be
  /**
  }
   */
    if (delegateStream == null) {
 * losing data, since a parcelable may contain file descriptors. While this class <i>does</i>
 * <ul>
    parcel.setDataPosition(0);
final class ParcelableInputStream<P extends Parcelable> extends InputStream {
  public long skip(long n) throws IOException {
/*
  }
package io.grpc.binder.internal;
        sharableValue = marshallUnmarshall(value, checkNotNull(creator));
      // We can just return the value directly.
    }

  /**
  }
  public void reset() throws IOException {
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Override
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
  public boolean markSupported() {
    this.safeToReturnValue = safeToReturnValue;
  }
    value.writeToParcel(parcel, 0);
    parcel.writeParcelable(value, value.describeContents());
 * <p>In the second case, we only expect the Parcelable to be fetched (and not re-serialized).
    return getDelegateStream().read(b, off, len);
    if (delegateStream != null) {
      P value, Parcelable.Creator<P> creator) {
/**
 *   <li>To wrap a Parcelable instance we've just received (and read from a Parcel).
}
 * limitations under the License.
import java.io.ByteArrayInputStream;
 *

  }
import javax.annotation.Nullable;
import android.os.Parcel;
      P value, Parcelable.Creator<P> creator) {
 * <p>In the first case, we expect to serialize to a {@link Parcel}, with a call to {@link
 * distributed under the License is distributed on an "AS IS" BASIS,
 * we intentionally don't support unmarshalling back to a parcelable.
  }
  int writeToParcel(Parcel parcel) {
      delegateStream.mark(readLimit);
      return value;
    this.value = value;
 * will also be used to parse the parcelable from the stream, in which case we shortcut serializing
      parcel.recycle();
  }
  }

  @Override
  }
   * <p>If the parcelable is immutable, or it was already de-serialized from a Parcel (I.e. this
  private static <P extends Parcelable> P marshallUnmarshall(

  @Override
      Parcel parcel = Parcel.obtain();

 * <p>This class really just wraps a Parcelable instance and masquerardes as an inputstream. See
    P result = creator.createFromParcel(parcel);
      delegateStream = new ByteArrayInputStream(res);
 * <p><b>Important:</b> It's not actually possible to marshall a parcelable to raw bytes without
      delegateStream.close();
 *
    return getDelegateStream().skip(n);
 *


  /** Create a stream for a Parcelable object, treating the object as immutable. */
    return new ParcelableInputStream<>(creator, value, true);
    // Serialize/de-serialize the object directly instead of using Parcel.writeParcelable,
    }
  @Override
   * Create a stream from a {@link Parcel} object. Note that this immediately reads the Parcelable
  }
    return parcel.dataPosition() - startPos;
   *
import static com.google.common.base.Preconditions.checkArgument;
 * <p>An instance of this class maybe be created from two sources.
   * serialized to bytes.
      }
 * </ul>
 * {@code ProtoLiteUtils} for a similar example of this pattern.
import static com.google.common.base.Preconditions.checkNotNull;
import java.io.IOException;

  static <P extends Parcelable> ParcelableInputStream<P> readFromParcel(
    // If there's no delegate stream yet, the current position is 0. That's the same
  public int read(byte[] b, int off, int len) throws IOException {
      if (sharableValue == null) {
import java.io.InputStream;

 * You may obtain a copy of the License at
    parcel.recycle();
  /** Create a stream for a Parcelable object. */
  private final boolean safeToReturnValue;
  public void mark(int readLimit) {
  /**
    // We know our delegate (ByteArrayInputStream) supports mark/reset.
      // We need to serialize/de-serialize to a parcel internally.
    // as the default mark position, so there's nothing to do.
    }
  P getParcelable() {
   */
  }
    if (safeToReturnValue) {
 * Unless required by applicable law or agreed to in writing, software
    if (delegateStream != null) {
 *
 */
 * internally (possibly skipping it entirely if the instance is immutable).
      delegateStream.reset();
 *     http://www.apache.org/licenses/LICENSE-2.0

    // If we're not given a creator, the value must be safe to return unchanged.
  private final P value;
    return getDelegateStream().available();
      parcel.writeParcelable(value, 0);
    // since there's no need to write out the class name.
  public int available() throws IOException {
    this.creator = creator;



 * support marshalling into bytes, this is only supported for the purposes of debugging/logging, and
  }
 *
 *
    int startPos = parcel.dataPosition();
  }
  }
  @Nullable private final Parcelable.Creator<P> creator;
  public int read() throws IOException {
 *
   */

  }
    return new ParcelableInputStream<>(null, value, true);

  @Override
      @Nullable Parcelable.Creator<P> creator, P value, boolean safeToReturnValue) {
      Parcel parcel, ClassLoader classLoader) {
 * you may not use this file except in compliance with the License.
      P value, Parcelable.Creator<P> creator) {
