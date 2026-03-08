import org.junit.Test;
 * Copyright 2021 The gRPC Authors
import org.mockito.Mock;
@RunWith(RobolectricTestRunner.class)
import org.junit.Rule;
    LifecycleOnDestroyHelper.shutdownUponDestruction(sourceService.getLifecycle(), mockServer);
 * Licensed under the Apache License, Version 2.0 (the "License");
  @Test

import io.grpc.Server;
  @Before
}
    verify(mockServer).shutdownNow();
import androidx.lifecycle.LifecycleService;

  @Test

 * distributed under the License is distributed on an "AS IS" BASIS,
import static org.robolectric.Shadows.shadowOf;
    LifecycleOnDestroyHelper.shutdownUponDestruction(sourceService.getLifecycle(), mockChannel);

    shadowOf(getMainLooper()).idle();
 * you may not use this file except in compliance with the License.

  public void shouldShutdownServerForInitiallyDestroyedSource() {
 * Unless required by applicable law or agreed to in writing, software
  private ServiceController<MyService> sourceController;
import org.junit.runner.RunWith;
    shadowOf(getMainLooper()).idle();


    sourceService = sourceController.create().get();
 * limitations under the License.

 *
  public void shouldShutdownServerUponServiceDestruction() {
  @Test
  }
  @Rule public final MockitoRule mocks = MockitoJUnit.rule();
    sourceController.destroy();
    sourceController = Robolectric.buildService(MyService.class);
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    shadowOf(getMainLooper()).idle();
  public void shouldShutdownChannelForInitiallyDestroyedSource() {
    sourceController.destroy();

    shadowOf(getMainLooper()).idle();
import io.grpc.ManagedChannel;
 * You may obtain a copy of the License at
    verify(mockServer).shutdownNow();
    verifyNoInteractions(mockChannel);
    shadowOf(getMainLooper()).idle();
    verify(mockChannel).shutdownNow();
import static android.os.Looper.getMainLooper;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
    sourceController.destroy();
import org.robolectric.Robolectric;
public final class LifecycleOnDestroyHelperTest {

package io.grpc.binder;
  }
    verify(mockChannel).shutdownNow();
    shadowOf(getMainLooper()).idle();
    LifecycleOnDestroyHelper.shutdownUponDestruction(sourceService.getLifecycle(), mockChannel);
  @Mock Server mockServer;


  }
    verifyNoInteractions(mockServer);
 *     http://www.apache.org/licenses/LICENSE-2.0
    sourceController.destroy();
import org.robolectric.RobolectricTestRunner;
/*
import org.mockito.junit.MockitoRule;
import org.robolectric.android.controller.ServiceController;
import org.junit.Before;

    LifecycleOnDestroyHelper.shutdownUponDestruction(sourceService.getLifecycle(), mockServer);
import org.mockito.junit.MockitoJUnit;
 */
  public void setup() {
 *
  private static class MyService extends LifecycleService {}
  @Test
  @Mock ManagedChannel mockChannel;
 * See the License for the specific language governing permissions and
  }

  public void shouldShutdownChannelUponSourceDestruction() {
  private MyService sourceService;


  }
