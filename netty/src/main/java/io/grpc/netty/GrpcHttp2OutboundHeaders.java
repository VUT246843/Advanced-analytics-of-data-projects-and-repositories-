  static GrpcHttp2OutboundHeaders serverResponseHeaders(byte[][] serializedMetadata) {
import java.util.Map;
      AsciiString authority, AsciiString path, AsciiString method, AsciiString scheme,


    };
  }
  @Override
    normalHeaders = new AsciiString[serializedMetadata.length];
      throw new UnsupportedOperationException();
      } else {
  private final AsciiString[] normalHeaders;
  public Iterator<Map.Entry<CharSequence, CharSequence>> iterator() {
    private AsciiString value;
          current = normalHeaders;
  }
        Http2Headers.PseudoHeaderName.SCHEME.value(), scheme,
    return new GrpcHttp2OutboundHeaders(preHeaders, serializedMetadata);

    }
    private AsciiString key;
        key = current[idx];
  private final AsciiString[] preHeaders;
    builder.append(']');
    if (preHeaders.length >= 2 && preHeaders[0] == Http2Headers.PseudoHeaderName.STATUS.value()) {
    public void remove() {
 * limitations under the License.
        return this;
        Utils.CONTENT_TYPE_HEADER, Utils.CONTENT_TYPE_GRPC,
 * See the License for the specific language governing permissions and
    public Map.Entry<CharSequence, CharSequence> next() {
      if (preHeaders[i * 2].equals(Http2Headers.PseudoHeaderName.AUTHORITY.value())) {
      return preHeaders[1];
 */
    return builder.toString();
import java.util.Iterator;
      return idx < current.length;
      CharSequence value = e.getValue();
    @Override
    }
        Http2Headers.PseudoHeaderName.STATUS.value(), Utils.STATUS_OK,
  public CharSequence status() {
 * You may obtain a copy of the License at
 *
    }
    public CharSequence getKey() {
    return new Itr();
  }
 * distributed under the License is distributed on an "AS IS" BASIS,
  }
    for (Map.Entry<CharSequence, CharSequence> e : this) {
  static GrpcHttp2OutboundHeaders clientRequestHeaders(byte[][] serializedMetadata,
        idx += 2;
    }
      builder.append(name).append(": ").append(value);
  }
import java.util.NoSuchElementException;
 * Licensed under the Apache License, Version 2.0 (the "License");
      Iterator<Map.Entry<CharSequence, CharSequence>> {
  public CharSequence authority() {
    return (normalHeaders.length + preHeaders.length) / 2;
        Http2Headers.PseudoHeaderName.PATH.value(), path,
 *
  }
        throw new NoSuchElementException();
import io.netty.util.AsciiString;
    };
    }
        Utils.USER_AGENT, userAgent,
    /**
    @Override

  private class Itr implements Map.Entry<CharSequence, CharSequence>,

        value = current[idx + 1];

      CharSequence name = e.getKey();
import io.netty.handler.codec.http2.Http2Headers;
  private static final AsciiString[] EMPTY = new AsciiString[]{};
  @Override
 * A custom implementation of Http2Headers that only includes methods used by gRPC.
 *     http://www.apache.org/licenses/LICENSE-2.0
    this.preHeaders = preHeaders;

    String separator = "";
final class GrpcHttp2OutboundHeaders extends AbstractHttp2Headers {
 * Copyright 2016 The gRPC Authors
        Http2Headers.PseudoHeaderName.AUTHORITY.value(), authority,

    StringBuilder builder = new StringBuilder(getClass().getSimpleName()).append('[');
  }
  private GrpcHttp2OutboundHeaders(AsciiString[] preHeaders, byte[][] serializedMetadata) {
      throw new UnsupportedOperationException();
    private AsciiString[] current = preHeaders.length != 0 ? preHeaders : normalHeaders;
        if (idx >= current.length && current == preHeaders) {

  public String toString() {
 * Unless required by applicable law or agreed to in writing, software
 */
  }
/**

    }
        }
  public int size() {
 *
    public CharSequence setValue(CharSequence value) {
    AsciiString[] preHeaders = new AsciiString[] {
      if (hasNext()) {
  static GrpcHttp2OutboundHeaders serverResponseTrailers(byte[][] serializedMetadata) {

        Utils.TE_HEADER, Utils.TE_TRAILERS,
     */
    for (int i = 0; i < preHeaders.length / 2; i++) {
    return new GrpcHttp2OutboundHeaders(EMPTY, serializedMetadata);
    return null;
    }
  @Override

    }

  }
      normalHeaders[i] = new AsciiString(serializedMetadata[i], false);
      AsciiString userAgent) {
      }
     * This function is ordered specifically to get ideal performance on OpenJDK.  If you decide to
    }
    public CharSequence getValue() {
  }
 * you may not use this file except in compliance with the License.

    public boolean hasNext() {


      builder.append(separator);
      separator = ", ";
     * speeds before and after.
/*
package io.grpc.netty;
    }
  @SuppressWarnings("ReferenceEquality") // STATUS.value() never changes.
    // preHeaders is never null.  It has status as the first element or not at all.
      return key;

    @Override
    return new GrpcHttp2OutboundHeaders(preHeaders, serializedMetadata);
    private int idx;
    AsciiString[] preHeaders = new AsciiString[] {
        return preHeaders[i * 2 + 1];
        Utils.CONTENT_TYPE_HEADER, Utils.CONTENT_TYPE_GRPC,
        Http2Headers.PseudoHeaderName.METHOD.value(), method,
  @Override
      }
    @Override


 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
     * change it, even in ways that don't seem possible to affect performance, please benchmark
          idx = 0;

    @Override
}
    for (int i = 0; i < normalHeaders.length; i++) {
      return value;
  @Override
    @Override
    return null;
