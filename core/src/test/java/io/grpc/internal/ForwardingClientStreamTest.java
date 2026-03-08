  private ClientStream mock = mock(ClientStream.class);
import static org.mockito.Mockito.when;

import io.grpc.Compressor;
  @Test

import io.grpc.ForwardingTestUtil;
  }
    verify(mock).setDecompressorRegistry(same(decompressor));
import java.io.IOException;
    verify(mock).request(1234);
          }
            return "some-encoding";
    forward.cancel(reason);
    }
  }
import io.grpc.Attributes;
import org.junit.runners.JUnit4;
 */
    verify(mock).start(same(listener));
  @Test
    forward.setAuthority(authority);
          public InputStream decompress(InputStream is) throws IOException {
import static org.mockito.ArgumentMatchers.same;
 *
          @Override
import io.grpc.DecompressorRegistry;
import io.grpc.Decompressor;
    verify(mock).setCompressor(same(compressor));
  public void setFullStreamDecompressionTest() {

    verify(mock).setMessageCompression(true);
  @Test

    forward.setDecompressorRegistry(decompressor);
import org.junit.Test;
  public void startTest() {
  }
  @Test
  }
 * Copyright 2018 The gRPC Authors
  public void setAuthorityTest() {

  }
import static org.junit.Assert.assertEquals;
  }



    protected ClientStream delegate() {
  public void setMessageCompressionTest() {
import java.io.InputStream;
    Attributes attr = Attributes.newBuilder().build();
            return is;
    ForwardingTestUtil.testMethodsForwarded(
    forward.setMaxOutboundMessageSize(size);
  }
package io.grpc.internal;

import static org.mockito.Mockito.mock;


    forward.setMessageCompression(true);
public class ForwardingClientStreamTest {
  public void setDecompressorRegistryTest() {

    assertEquals(true, forward.isReady());
          }
    verify(mock).cancel(same(reason));
  public void setMaxInboundMessageSizeTest() {
          public String getMessageEncoding() {
  }
    verify(mock).setMaxInboundMessageSize(size);

import io.grpc.Status;
 * You may obtain a copy of the License at
        }, true);
    int size = 6789;
    verify(mock).setAuthority(authority);
}
    Compressor compressor = mock(Compressor.class);
@RunWith(JUnit4.class)
 * distributed under the License is distributed on an "AS IS" BASIS,
    InputStream is = mock(InputStream.class);
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.junit.runner.RunWith;
  @Test
 * See the License for the specific language governing permissions and
    ClientStreamListener listener = mock(ClientStreamListener.class);
    verify(mock).setFullStreamDecompression(true);
        Collections.<Method>emptyList());

    forward.writeMessage(is);
  @Test

        mock,
    assertSame(attr, forward.getAttributes());
 *     http://www.apache.org/licenses/LICENSE-2.0
        ClientStream.class,
    forward.start(listener);
  @Test
 *
 * limitations under the License.
import java.lang.reflect.Method;
  @Test
    String authority = "authority";
 * Unless required by applicable law or agreed to in writing, software
    when(mock.isReady()).thenReturn(true);
    verify(mock).writeMessage(same(is));

    int size = 4567;
  public void requestTest() {
import java.util.Collections;
 * Licensed under the Apache License, Version 2.0 (the "License");
    forward.request(1234);
  };
    verify(mock).setMaxOutboundMessageSize(size);
  public void setMaxOutboundMessageSizeTest() {
  }
 * you may not use this file except in compliance with the License.

  public void setCompressorTest() {
import static org.mockito.Mockito.verify;
  @Test
    Status reason = Status.UNKNOWN;
  public void cancelTest() {

  }
  }
/*
  }
 *
    forward.setCompressor(compressor);
  private ForwardingClientStream forward = new ForwardingClientStream() {
    DecompressorRegistry decompressor =
  @Test
    when(mock.getAttributes()).thenReturn(attr);
  @Test
  public void allMethodsForwarded() throws Exception {
  }
        forward,
    forward.setMaxInboundMessageSize(size);
  @Test
  public void isReadyTest() {
          @Override
      return mock;

  }
import static org.junit.Assert.assertSame;
  public void getAttributesTest() {
  @Test
        DecompressorRegistry.emptyInstance().with(new Decompressor() {
    forward.setFullStreamDecompression(true);
    @Override
  public void writeMessageTest() {
