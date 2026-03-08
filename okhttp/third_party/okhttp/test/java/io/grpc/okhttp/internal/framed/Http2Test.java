    sink.write(new String(value).getBytes(StandardCharsets.UTF_8));
    sink.writeByte(TYPE_DATA);
  private Buffer createData(int flag, int length, int paddingLength) throws IOException {
 * you may not use this file except in compliance with the License.
 */


import java.io.IOException;
public class Http2Test {
  private void writeLength(BufferedSink sink, int length) throws IOException {
import org.junit.Rule;
    char[] value = new char[length];
    assertEquals(3239, bufferIn.size());
  private FrameReader http2FrameReader;
  private FrameReader.Handler mockHandler;
}
    http2FrameReader.nextFrame(mockHandler);
 * Copyright (C) 2023 Square, Inc.
    sink.writeByte(flag);
    verify(mockHandler).data(eq(false), eq(STREAM_ID), eq(bufferIn), eq(1875), eq(1876));
      sink.writeByte((short)paddingLength);
    Buffer bufferIn = createData(FLAG_PADDED, 1876, 0);
    if ((flag & FLAG_PADDED) != 0) {
    assertEquals(1876, bufferIn.size());
  }
import org.mockito.Mock;
    http2FrameReader = new Http2.Reader(bufferIn, 100, true);
    Buffer bufferIn = createData(FLAG_PADDED, 2037, 125);
  }
  @Mock
 * limitations under the License.
    http2FrameReader = new Http2.Reader(bufferIn, 100, true);
import okio.Buffer;
  public void dataFramePadding() throws IOException {
import static io.grpc.okhttp.internal.framed.Http2.FLAG_PADDED;
import org.junit.runner.RunWith;
  @Test
import static io.grpc.okhttp.internal.framed.Http2.TYPE_DATA;
 *

 * Licensed under the Apache License, Version 2.0 (the "License");
    assertEquals(2037 - 125, bufferIn.size());
 * distributed under the License is distributed on an "AS IS" BASIS,
    Arrays.fill(value, '!');
import org.mockito.junit.MockitoRule;
  public final MockitoRule mocks = MockitoJUnit.rule();
  private final int STREAM_ID = 6;
    Buffer sink = new Buffer();
 * See the License for the specific language governing permissions and
  @Rule
package io.grpc.okhttp.internal.framed;
  public void dataFrameOneLengthPadding() throws IOException {
import static org.junit.Assert.assertEquals;

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import okio.BufferedSink;
    Buffer bufferIn = createData(FLAG_NONE, 3239, 0 );

    http2FrameReader = new Http2.Reader(bufferIn, 100, true);
 *      http://www.apache.org/licenses/LICENSE-2.0
    sink.writeByte(length & 0xff);
    sink.writeInt(STREAM_ID);
    return sink;
  }

  public void dataFrameNoPadding() throws IOException {
/*
 * Unless required by applicable law or agreed to in writing, software
    }
import static org.mockito.ArgumentMatchers.eq;
    verify(mockHandler).data(eq(false), eq(STREAM_ID), eq(bufferIn), eq(3239), eq(3239));

  @Test
@RunWith(JUnit4.class)
import static org.mockito.Mockito.verify;
    sink.writeByte((length >>> 8 ) & 0xff);
import org.junit.Test;
 *
import java.nio.charset.StandardCharsets;

    verify(mockHandler).data(eq(false), eq(STREAM_ID), eq(bufferIn), eq(2037 - 126), eq(2037));


  }
import java.util.Arrays;
 *
    http2FrameReader.nextFrame(mockHandler);

import static io.grpc.okhttp.internal.framed.Http2.FLAG_NONE;
import org.mockito.junit.MockitoJUnit;
  }

  @Test
 * You may obtain a copy of the License at
    sink.writeByte((length >>> 16 ) & 0xff);
    writeLength(sink, length);
    http2FrameReader.nextFrame(mockHandler);
import org.junit.runners.JUnit4;
