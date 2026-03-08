      assertThat(binderReceiver.get()).isNotNull();
 *
 *
    } finally {

      server.shutdownNow();
import android.os.IBinder;
 */
    }

 * limitations under the License.
    SomeService service = controller.create().get();
        AndroidComponentAddress.forBindIntent(
      server.shutdownNow();
 *
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  public void shouldExposeListeningBinderUponBuild() {
import android.content.Intent;

      assertThat(server.getListenSockets()).containsExactly(listenAddress);
import org.robolectric.android.controller.ServiceController;
 * Licensed under the Apache License, Version 2.0 (the "License");
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
 * Copyright 2020 The gRPC Authors
  private final IBinderReceiver binderReceiver = new IBinderReceiver();
 * distributed under the License is distributed on an "AS IS" BASIS,
import org.junit.Test;
import org.robolectric.Robolectric;

                .setComponent(new ComponentName("com.foo", "com.foo.SomeService")));
    Server server = BinderServerBuilder.forAddress(listenAddress, binderReceiver).build();
 * See the License for the specific language governing permissions and
    AndroidComponentAddress listenAddress =
    ServiceController<SomeService> controller = Robolectric.buildService(SomeService.class);
}
public final class BinderServerBuilderTest {
    try {
    @Override
@RunWith(RobolectricTestRunner.class)
    } finally {
  }
 * You may obtain a copy of the License at
 * Unless required by applicable law or agreed to in writing, software
    }
    @Nullable
import android.app.Service;

import android.content.ComponentName;
    public IBinder onBind(Intent intent) {
import static com.google.common.truth.Truth.assertThat;
  }
    Server server = BinderServerBuilder.forAddress(listenAddress, binderReceiver).build().start();
package io.grpc.binder;
    AndroidComponentAddress listenAddress = AndroidComponentAddress.forContext(service);
import androidx.annotation.Nullable;
    try {

  public void shouldExposeSpecifiedListeningAddressUponBuild() throws IOException {
import org.robolectric.RobolectricTestRunner;
 * you may not use this file except in compliance with the License.
  private static class SomeService extends Service {


import io.grpc.Server;
  @Test
            new Intent()
/*
                .setAction("some-action")
  }
      return null;
    }
import org.junit.runner.RunWith;

import java.io.IOException;
