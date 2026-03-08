    MessageProducer producer = mock(MessageProducer.class);
/*
import java.util.Collections;
package io.grpc.internal;

    forward.closed(status, RpcProgress.PROCESSED, trailers);
import java.lang.reflect.Method;

  @Test
import io.grpc.internal.ClientStreamListener.RpcProgress;
  }
  }
  @Test
import io.grpc.Status;
    protected ClientStreamListener delegate() {
public class ForwardingClientStreamListenerTest {
 * Copyright 2018 The gRPC Authors
        Collections.<Method>emptyList());
  public void messagesAvailableTest() {
}
  private ClientStreamListener mock = mock(ClientStreamListener.class);
  }

    @Override
import static org.mockito.Mockito.mock;
 *
 * Unless required by applicable law or agreed to in writing, software
 * limitations under the License.
import io.grpc.Metadata;
  public void allMethodsForwarded() throws Exception {
  private ForwardingClientStreamListener forward = new ForwardingClientStreamListener() {
      return mock;
    forward.headersRead(headers);
  @Test
        mock,
    ForwardingTestUtil.testMethodsForwarded(

    forward.messagesAvailable(producer);
 *
import io.grpc.internal.StreamListener.MessageProducer;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
        ClientStreamListener.class,
    }
    Status status = Status.UNKNOWN;
        forward,


 * You may obtain a copy of the License at
  };
import static org.mockito.Mockito.verify;

 */
  @Test
 * you may not use this file except in compliance with the License.
    verify(mock).closed(same(status), same(RpcProgress.PROCESSED), same(trailers));
import org.junit.runner.RunWith;
import org.junit.Test;

 *     http://www.apache.org/licenses/LICENSE-2.0
import static org.mockito.ArgumentMatchers.same;
@RunWith(JUnit4.class)
 *
    verify(mock).headersRead(same(headers));
    Metadata headers = new Metadata();
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Licensed under the Apache License, Version 2.0 (the "License");
import org.junit.runners.JUnit4;

 * See the License for the specific language governing permissions and
    Metadata trailers = new Metadata();
import io.grpc.ForwardingTestUtil;
  }
  public void headersReadTest() {
  public void closedTest() {
    verify(mock).messagesAvailable(same(producer));
