 *
    flowController.notifyBytesSent(49);
    flowController.handleAcknowledgedBytes(49);
    assertThat(transition).isTrue();

/*
    assertThat(flowController.isTransmitWindowFull()).isFalse();
    assertThat(transition).isTrue();
import org.junit.runner.RunWith;

    assertThat(flowController.isTransmitWindowFull()).isTrue();

    boolean transition = flowController.notifyBytesSent(99);
 *     http://www.apache.org/licenses/LICENSE-2.0
    transition = flowController.notifyBytesSent(1);
 * you may not use this file except in compliance with the License.
}
    FlowController flowController = new FlowController(2);
  public void shouldHandleAckOverflow() {
    boolean transition = flowController.handleAcknowledgedBytes(100);
  @Test
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test
    assertThat(flowController.isTransmitWindowFull()).isTrue();
    assertThat(flowController.isTransmitWindowFull()).isFalse();
 * You may obtain a copy of the License at
    assertThat(flowController.isTransmitWindowFull()).isTrue();
    FlowController flowController = new FlowController(100);
    assertThat(transition).isFalse();
 * distributed under the License is distributed on an "AS IS" BASIS,
  public void shouldHandleAcksOutOfOrder() {
    flowController.notifyBytesSent(51);
 *
  @Test
 * Unless required by applicable law or agreed to in writing, software
 * Copyright 2021 The gRPC Authors
import org.junit.runners.JUnit4;
    flowController.handleAcknowledgedBytes(100);
import static com.google.common.truth.Truth.assertThat;
    flowController.notifyBytesSent(1); // totalBytesSent = 0b100..00

    assertThat(flowController.isTransmitWindowFull()).isTrue();
  }

    assertThat(flowController.isTransmitWindowFull()).isFalse();
    flowController.notifyBytesSent(100);

  public void shouldReportTransmitWindowInitiallyNonFull() {
    flowController.notifyBytesSent(Long.MAX_VALUE); // totalBytesSent = 0b011..1
  }
    // Signed long overflow

    assertThat(flowController.isTransmitWindowFull()).isFalse();
    assertThat(flowController.isTransmitWindowFull()).isFalse();

  }
    flowController.handleAcknowledgedBytes(-1); // totalBytesAckedByPeer = 0b111..1
package io.grpc.binder.internal;
    transition = flowController.handleAcknowledgedBytes(1);
import org.junit.Test;
 * Licensed under the Apache License, Version 2.0 (the "License");
 * limitations under the License.
    assertThat(transition).isFalse();

    assertThat(flowController.isTransmitWindowFull()).isFalse();
 * See the License for the specific language governing permissions and
  @Test
  public void shouldReportTransmitWindowFull() {
    assertThat(flowController.isTransmitWindowFull()).isFalse();
    assertThat(flowController.isTransmitWindowFull()).isFalse();
    assertThat(flowController.isTransmitWindowFull()).isTrue();
  }
 */

    FlowController flowController = new FlowController(100);
    flowController.handleAcknowledgedBytes(Long.MAX_VALUE); // totalBytesAckedByPeer = 0b011..1
    flowController.notifyBytesSent(1); // totalBytesSent = 1
    FlowController flowController = new FlowController(100);
    flowController.notifyBytesSent(1); // totalBytesSent = 0b100..01
public final class FlowControllerTest {
    flowController.notifyBytesSent(Long.MAX_VALUE - 1); // totalBytesSent = 0b111..11
    flowController.notifyBytesSent(1);
  public void shouldHandleAck() {
 *

  }
    assertThat(flowController.isTransmitWindowFull()).isFalse();
    flowController.notifyBytesSent(1); // totalBytesSent = 0
@RunWith(JUnit4.class)
  @Test
    // Unsigned long overflow.
    assertThat(flowController.isTransmitWindowFull()).isFalse();
    FlowController flowController = new FlowController(100);
