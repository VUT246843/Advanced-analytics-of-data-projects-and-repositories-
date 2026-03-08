

  }

    // 2 active transports, notification scheduled
    tracker.serverShutdown();
import org.junit.runner.RunWith;
  @Mock ServerTransportListener mockServerTransportListener;
    wrapperListener.transportTerminated();
  public void testServerShutdown_onlyNotifiesAfterAllTransportAreTerminated() {
import static org.mockito.Mockito.when;
    ServerTransportListener wrapperListener = registerNewTransport();
  private ServerTransportListener registerNewTransport() {
 * Unless required by applicable law or agreed to in writing, software
    verifyNoInteractions(mockShutdownListener);
import org.junit.Before;
    ServerTransportListener wrapperListener2 = registerNewTransport();

  @Test
  }

import org.robolectric.RobolectricTestRunner;
  }

  @Test
 *     http://www.apache.org/licenses/LICENSE-2.0
    verify(mockServerTransportListener).transportTerminated();
    assertThrows(IllegalStateException.class, this::registerNewTransport);
    tracker.serverShutdown();
    wrapperListener2.transportTerminated();
  @Mock ServerTransport mockServerTransport;
  public void testServerShutdown_noActiveTransport_notifiesTerminationImmediately() {
    verify(mockServerListener).transportCreated(mockServerTransport);
import org.mockito.junit.MockitoRule;
    verifyNoInteractions(mockShutdownListener);
 * Licensed under the Apache License, Version 2.0 (the "License");
public final class ActiveTransportTrackerTest {
    // 1 active transport remaining, notification still pending
  @Test

    verifyNoInteractions(mockShutdownListener);
import static org.mockito.Mockito.verifyNoInteractions;




    tracker = new ActiveTransportTracker(mockServerListener, mockShutdownListener);
  public void setUp() {
    tracker.serverShutdown();
  @Mock Runnable mockShutdownListener;
    when(mockServerListener.transportCreated(any())).thenReturn(mockServerTransportListener);
  private ActiveTransportTracker tracker;
  }
    verifyNoInteractions(mockShutdownListener);
import org.junit.Test;
  }

 */
    wrapperListener1.transportTerminated();
  @Test

  @Test
    verify(mockShutdownListener).run();
import org.junit.Rule;

  public void testLastTransportTerminated_serverNotShutdownYet_doesNotNotify() {
import io.grpc.internal.ServerListener;
import org.mockito.Mock;
 * Copyright 2024 The gRPC Authors
 * See the License for the specific language governing permissions and
 *
import io.grpc.internal.ServerTransportListener;
    ServerTransportListener listener = tracker.transportCreated(mockServerTransport);
 *
    ServerTransportListener wrapperListener1 = registerNewTransport();
 * you may not use this file except in compliance with the License.
/*
  @Before
    // No more active transports, shutdown notified
@RunWith(RobolectricTestRunner.class)
    verifyNoInteractions(mockShutdownListener);

import org.mockito.junit.MockitoJUnit;
import io.grpc.internal.ServerTransport;
 *

}
 * You may obtain a copy of the License at

  public void testTransportCreation_afterServerShutdown_throws() {
  @Mock ServerListener mockServerListener;

import static org.junit.Assert.assertThrows;
  }
    verify(mockShutdownListener).run();
package io.grpc.binder.internal;
    verify(mockServerListener).serverShutdown();

    listener.transportTerminated();
 * distributed under the License is distributed on an "AS IS" BASIS,
    return tracker.transportCreated(mockServerTransport);

  @Rule public final MockitoRule mocks = MockitoJUnit.rule();


    tracker.serverShutdown();
import static org.mockito.ArgumentMatchers.any;

  public void testServerListenerCallbacks_invokesDelegates() {
  }
 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import static org.mockito.Mockito.verify;
