 * Licensed under the Apache License, Version 2.0 (the "License");
/*
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
      // Expected.
 * limitations under the License.
    try {
@RunWith(RobolectricTestRunner.class)
  public void strictLifecycleManagementForbidsIdleTimers() {
import org.junit.Test;
  }

}
import static org.junit.Assert.fail;
import java.util.concurrent.TimeUnit;
 * Copyright 2020 The gRPC Authors
import android.content.Context;
 * Unless required by applicable law or agreed to in writing, software
    }
 * you may not use this file except in compliance with the License.

  @Test
    BinderChannelBuilder builder = BinderChannelBuilder.forAddress(addr, appContext);
 * See the License for the specific language governing permissions and
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import org.junit.runner.RunWith;
  private final AndroidComponentAddress addr = AndroidComponentAddress.forContext(appContext);
 *
import androidx.test.core.app.ApplicationProvider;
  private final Context appContext = ApplicationProvider.getApplicationContext();
 * distributed under the License is distributed on an "AS IS" BASIS,
      builder.idleTimeout(10, TimeUnit.SECONDS);
      fail();
import org.robolectric.RobolectricTestRunner;

package io.grpc.binder;

    } catch (IllegalStateException ise) {
 */
 * You may obtain a copy of the License at
public final class BinderChannelBuilderTest {
 *
    builder.strictLifecycleManagement();

