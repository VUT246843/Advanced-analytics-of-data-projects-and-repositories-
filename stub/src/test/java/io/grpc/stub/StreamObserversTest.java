    StreamObservers.nextAndComplete(observer, "TEST");
    inOrder.verifyNoMoreInteractions();

 * you may not use this file except in compliance with the License.
@RunWith(JUnit4.class)
 */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
public class StreamObserversTest {
}
 * Copyright 2025 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");
  }
import org.junit.runner.RunWith;
 * See the License for the specific language governing permissions and
 *
 *
 * Unless required by applicable law or agreed to in writing, software
 * You may obtain a copy of the License at
  public void nextAndComplete() {
    InOrder inOrder = Mockito.inOrder(observer);
    StreamObserver<String> observer = Mockito.mock(StreamObserver.class);
/*

    @SuppressWarnings("unchecked")
import org.mockito.Mockito;
import org.mockito.InOrder;
 *
    inOrder.verify(observer).onNext("TEST");
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.runners.JUnit4;
 * limitations under the License.
package io.grpc.stub;


    inOrder.verify(observer).onCompleted();
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
import org.junit.Test;
