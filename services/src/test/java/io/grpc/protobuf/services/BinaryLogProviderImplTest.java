 *

    BinaryLogProviderImpl log = new BinaryLogProviderImpl(sink, "*");
    BinaryLogSink sink = mock(BinaryLogSink.class);
    assertNull(binlog.getServerInterceptor("package.service/method"));
import static org.mockito.Mockito.mock;
import org.junit.runners.JUnit4;
 * you may not use this file except in compliance with the License.
import static org.mockito.Mockito.verify;
import io.grpc.CallOptions;
/** Tests for {@link BinaryLogProviderImpl}. */
 * You may obtain a copy of the License at
  }

  @Test
    BinaryLogProviderImpl binlog = new BinaryLogProviderImpl(sink, "");
  }
  public void configStrEmptyTest() throws Exception {
    assertNull(binlog.getClientInterceptor("package.service/method", CallOptions.DEFAULT));
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
package io.grpc.protobuf.services;
    log.close();
 *

  }
import static org.junit.Assert.assertNull;
@RunWith(JUnit4.class)
  public void closeTest() throws Exception {
    verify(sink, never()).close();
  public void configStrNullTest() throws Exception {
    assertNull(binlog.getClientInterceptor("package.service/method", CallOptions.DEFAULT));
 * distributed under the License is distributed on an "AS IS" BASIS,
}
import org.junit.runner.RunWith;
import org.junit.Test;
  @Test
 * Licensed under the Apache License, Version 2.0 (the "License");
    BinaryLogSink sink = mock(BinaryLogSink.class);
 * Copyright 2018 The gRPC Authors
import static org.mockito.Mockito.never;
public class BinaryLogProviderImplTest {
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
    BinaryLogSink sink = mock(BinaryLogSink.class);
/*
 * See the License for the specific language governing permissions and

    assertNull(binlog.getServerInterceptor("package.service/method"));
 *
    BinaryLogProviderImpl binlog = new BinaryLogProviderImpl(sink, /*configStr=*/ null);
 * Unless required by applicable law or agreed to in writing, software
 */
 * limitations under the License.

    verify(sink).close();

