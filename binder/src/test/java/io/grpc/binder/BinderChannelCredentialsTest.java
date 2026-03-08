    String deviceAdminClassName = "DevicePolicyAdmin";
  }
  public void defaultBinderChannelCredentials() {
    BinderChannelCredentials channelCredentials =
  }
import android.content.ComponentName;
  @Test
package io.grpc.binder;
import org.junit.Test;
import android.content.Context;
            new ComponentName(appContext, deviceAdminClassName));
import org.robolectric.RobolectricTestRunner;
    BinderChannelCredentials channelCredentials = BinderChannelCredentials.forDefault();
}

  private final Context appContext = ApplicationProvider.getApplicationContext();

  public void binderChannelCredentialsForDevicePolicyAdmin() {
    assertThat(channelCredentials.getDevicePolicyAdminComponentName()).isNotNull();
public class BinderChannelCredentialsTest {

import androidx.test.core.app.ApplicationProvider;

@RunWith(RobolectricTestRunner.class)
    assertThat(channelCredentials.getDevicePolicyAdminComponentName().getClassName())

        .isEqualTo(deviceAdminClassName);
        BinderChannelCredentials.forDevicePolicyAdmin(
  @Test
import org.junit.runner.RunWith;
import static com.google.common.truth.Truth.assertThat;
    assertThat(channelCredentials.getDevicePolicyAdminComponentName()).isNull();
