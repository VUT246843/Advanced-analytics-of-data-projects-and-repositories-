
import java.io.InputStream;
  /**

}
   */
    return Metadata.Key.of(name, isPseudo, marshaller);
  }
  /**
    return md.serializePartial();
  }
   * Creates a new {@link Metadata} instance from serialized data,
  /**

   * <p>Names are byte arrays as described according to the {@link Metadata#serialize}
   * @param usedNames The number of names used.
  }

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    boolean isPseudo = name != null && !name.isEmpty() && name.charAt(0) == ':';
  @Internal

  public static <T> Metadata.Key<T> keyOf(String name, TrustedAsciiMarshaller<T> marshaller) {
  }
   * ASCII.
  @Internal
 *
 */
   * <p>Extended here to break the dependency.
  @Internal
  public static <T> Object parsedValue(BinaryStreamMarshaller<T> marshaller, T value) {
   * result[i*2+1] are values.
  }
   * Copy of StandardCharsets, which is only available on Java 1.7 and above.
    return new Metadata(usedNames, binaryValues);
  public static final BaseEncoding BASE64_ENCODING_OMIT_PADDING
  public static int headerCount(Metadata md) {
  public static Object[] serializePartial(Metadata md) {
  /**
   * @param marshaller The {@link Metadata.BinaryStreamMarshaller} associated with this value.
  @Internal
  @Internal
   * @param value The value to store.
   */
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Internal
   */
  @Internal
    return new Metadata.LazyValue<>(marshaller, value);
 * Licensed under the Apache License, Version 2.0 (the "License");
   * with some values pre-parsed. Metadata will mutate the passed in array.
    return md.headerCount();
  }
   */
   * Serializes all metadata entries, leaving some values as {@link InputStream}s.
import io.grpc.Metadata.AsciiMarshaller;
   * An instance of base64 encoder that omits padding.


   * @param namesAndValues An array of interleaved names and values,
 *
   *

    boolean isPseudo = name != null && !name.isEmpty() && name.charAt(0) == ':';

 * you may not use this file except in compliance with the License.
 * See the License for the specific language governing permissions and
    return md.serialize();
import io.grpc.Metadata.BinaryStreamMarshaller;


  }
   */
 * specifically supported transport packages. If you *really* think you need to use this, contact
  public static final Charset US_ASCII = Charset.forName("US-ASCII");
import com.google.common.io.BaseEncoding;
  @Internal
public final class InternalMetadata {
 *
 * Internal {@link Metadata} accessor. This is intended for use by io.grpc.internal, and the
  }
  public static Metadata newMetadata(byte[]... binaryValues) {
  public interface TrustedAsciiMarshaller<T> extends Metadata.TrustedAsciiMarshaller<T> {}
  public static Metadata newMetadataWithParsedValues(int usedNames, Object[] namesAndValues) {
   */
 * limitations under the License.
   *
  @Internal
  public static <T> Metadata.Key<T> keyOf(String name, AsciiMarshaller<T> marshaller) {
  }

   * A specialized plain ASCII marshaller. Both input and output are assumed to be valid header

  @Internal

  public static byte[][] serialize(Metadata md) {
 */
   *     method.
import java.nio.charset.Charset;
   *
    return Metadata.Key.of(name, isPseudo, marshaller);
      = Metadata.BASE64_ENCODING_OMIT_PADDING;
   *     and each value (at odd indices) represented as either a byte
  /**
   *
 * the gRPC team first.
   * <p>Produces serialized names and values interleaved. result[i*2] are names, while
    return new Metadata(usedNames, namesAndValues);
   *
   * Creates a holder for a pre-parsed value read by the transport.
   *     array or an object returned by the {@link #parsedValue}
  /**
  @Internal
    return new Metadata(binaryValues);
/**
package io.grpc;
/*
  @Internal
 * Unless required by applicable law or agreed to in writing, software
   *     with each name (at even indices) represented as a byte array,
 * You may obtain a copy of the License at
@Internal
 *     http://www.apache.org/licenses/LICENSE-2.0
   * @return an object holding the pre-parsed value for this key.
   * method. Values are either byte arrays or {@link InputStream}s.
  public static Metadata newMetadata(int usedNames, byte[]... binaryValues) {
 * Copyright 2016 The gRPC Authors
