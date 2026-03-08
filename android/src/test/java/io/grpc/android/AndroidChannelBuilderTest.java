    shadowOf(connectivityManager).setActiveNetworkInfo(WIFI_CONNECTED);
          defaultNetworkCallbacks.remove(networkCallback);
    shadowOf(connectivityManager).setActiveNetworkInfo(null);
    ApplicationProvider
    }
    assertThat(androidBuilder.delegate()).isSameInstanceAs(wrappedBuilder);

 */
            delegateChannel, ApplicationProvider.getApplicationContext());
    @Override
    }
import org.junit.runner.RunWith;

    androidChannel.shutdown();
    protected void registerDefaultNetworkCallback(
          true,
        android.net.NetworkInfo previousNetworkInfo = getActiveNetworkInfo();
    int enterIdleCount;
    // Notify that a new but not connected network is available
  private final android.net.NetworkInfo WIFI_CONNECTED =
    OkHttpChannelBuilder wrappedBuilder = OkHttpChannelBuilder.forTarget("target");
    shadowOf(connectivityManager).setActiveNetworkInfo(WIFI_CONNECTED);

    shadowOf(connectivityManager).setActiveNetworkInfo(WIFI_CONNECTED);



 * limitations under the License.

    AndroidChannelBuilder.forTarget("target");
    }
    // Establish a connection
import static android.os.Build.VERSION_CODES.LOLLIPOP;
    androidChannel.shutdown();
    connectivityManager =
        networkCallback.onAvailable(network);
      if (getApiLevel() >= N) {
    // On API levels < 24, the broadcast receiver will invoke enterIdle() on the first
  @Config(sdk = 23)
    assertThat(delegateChannel.enterIdleCount).isEqualTo(1);
    shadowOf(connectivityManager).setActiveNetworkInfo(WIFI_CONNECTED);
    TestChannel delegateChannel = new TestChannel();
                  previousNetworkInfo.getType() /* use type as network ID */));

          android.net.NetworkInfo.State.CONNECTED);
    }
  @Test
      return null;
          android.net.NetworkInfo.State.CONNECTED);
  }
        .getApplicationContext()
    }
import static com.google.common.truth.Truth.assertThat;
      ShadowNetworkInfo.newInstance(
  }

  }

  }
  public void setUp() {
      }
    }
          ConnectivityManager.TYPE_WIFI,

    @Override
        } else if (previousNetworkInfo != null) {
    assertThat(delegateChannel.enterIdleCount).isEqualTo(2);
    ApplicationProvider
  @Config(sdk = 24)
    assertThat(delegateChannel.enterIdleCount).isEqualTo(2);
    @Override
          android.net.NetworkInfo.State.DISCONNECTED);
    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
    androidChannel.shutdownNow();
    TestChannel delegateChannel = new TestChannel();
                .getSystemService(Context.CONNECTIVITY_SERVICE);
  private final android.net.NetworkInfo MOBILE_CONNECTED =

    @Override
    TestChannel delegateChannel = new TestChannel();
    assertThat(delegateChannel.enterIdleCount).isEqualTo(0);
    shadowOf(connectivityManager).setActiveNetworkInfo(null);

        }
@Config(shadows = {AndroidChannelBuilderTest.ShadowDefaultNetworkListenerConnectivityManager.class})


              ShadowNetwork.newInstance(activeNetworkInfo.getType() /* use type as network ID */));
      super.unregisterNetworkCallback(networkCallback);
import org.robolectric.annotation.LooperMode;
    public void enterIdle() {
  public void networkChanges_api23() {
          ConnectivityManager.TYPE_MOBILE,
    public ManagedChannel shutdownNow() {
    assertThat(delegateChannel.enterIdleCount).isEqualTo(0);
  public static class ShadowDefaultNetworkListenerConnectivityManager
        (ConnectivityManager)
package io.grpc.android;
          notifyDefaultNetworkCallbacksOnLost(
    AndroidChannelBuilder androidBuilder = AndroidChannelBuilder.usingBuilder(wrappedBuilder);
import io.grpc.CallOptions;
  @Config(sdk = 23)
        if (networkCallback != null || defaultNetworkCallbacks.contains(networkCallback)) {
        new AndroidChannelBuilder.AndroidChannel(
      if (getApiLevel() >= N) {
    public String authority() {
    // unregistered
        new AndroidChannelBuilder.AndroidChannel(
  private ConnectivityManager connectivityManager;

import androidx.test.core.app.ApplicationProvider;
    // Establish an initial network connection
 * you may not use this file except in compliance with the License.
  public void channelBuilderClassFoundReflectively() {
  public void usingBuilderConstructor() {
      defaultNetworkCallbacks.add(networkCallback);

    shadowOf(connectivityManager).setActiveNetworkInfo(MOBILE_CONNECTED);
 * Unless required by applicable law or agreed to in writing, software
      for (ConnectivityManager.NetworkCallback networkCallback : defaultNetworkCallbacks) {
      return null;
 *


        .sendBroadcast(new Intent(ConnectivityManager.CONNECTIVITY_ACTION));
        .getApplicationContext()
    ManagedChannel androidChannel =
  public void shutdownNowUnregistersBroadcastReceiver_api23() {
    // Disconnect, then shutdown the channel and verify that the callback has been unregistered
    @Override
    assertThat(delegateChannel.enterIdleCount).isEqualTo(0);
            ApplicationProvider
    assertThat(delegateChannel.enterIdleCount).isEqualTo(0);


    // Network change and shutdown should be no-op for the channel without an Android Context
  public void nullContextDoesNotThrow_api24() {
    }
        .getApplicationContext()
  @Test

        .sendBroadcast(new Intent(ConnectivityManager.CONNECTIVITY_ACTION));
        new AndroidChannelBuilder.AndroidChannel(
  @Test
    public ShadowDefaultNetworkListenerConnectivityManager() {
 * Copyright 2018 The gRPC Authors
    ManagedChannel androidChannel = new AndroidChannelBuilder.AndroidChannel(delegateChannel, null);
  @Config(sdk = 24)
        .getApplicationContext()
    shadowOf(connectivityManager).setActiveNetworkInfo(MOBILE_DISCONNECTED);

          true,


    shadowOf(connectivityManager).setActiveNetworkInfo(WIFI_DISCONNECTED);
    ApplicationProvider
import org.robolectric.shadows.ShadowConnectivityManager;
    ApplicationProvider
        .sendBroadcast(new Intent(ConnectivityManager.CONNECTIVITY_ACTION));
      return false;
    TestChannel delegateChannel = new TestChannel();
    @Override
    // Drop the connection
      return false;

    ManagedChannel androidChannel = new AndroidChannelBuilder.AndroidChannel(delegateChannel, null);
 * You may obtain a copy of the License at
    assertThat(delegateChannel.enterIdleCount).isEqualTo(2);
      return null;
 *
    // Network change and shutdown should be no-op for the channel without an Android Context
              ShadowNetwork.newInstance(
    assertThat(delegateChannel.enterIdleCount).isEqualTo(3);
    androidChannel.shutdownNow();
          0,
  @Implements(value = ConnectivityManager.class)
import io.grpc.okhttp.OkHttpChannelBuilder;
   * Extends Robolectric ShadowConnectivityManager to handle Android N's

        networkCallback.onLost(network);
    // Switch to an offline network and then to null
        .sendBroadcast(new Intent(ConnectivityManager.CONNECTIVITY_ACTION));
import org.robolectric.RobolectricTestRunner;
import static org.robolectric.RuntimeEnvironment.getApiLevel;
  public void shutdownNowUnregistersNetworkCallback_api24() {
    public void unregisterNetworkCallback(ConnectivityManager.NetworkCallback networkCallback) {

      ShadowNetworkInfo.newInstance(
  @Test
        .getApplicationContext()
    shadowOf(connectivityManager).setActiveNetworkInfo(null);

          android.net.NetworkInfo.State.DISCONNECTED);
    shadowOf(connectivityManager).setActiveNetworkInfo(null);
    // Establish a connection

import org.junit.Before;

    assertThat(delegateChannel.enterIdleCount).isEqualTo(3);
    androidChannel.shutdown();
      ShadowNetworkInfo.newInstance(
        new AndroidChannelBuilder.AndroidChannel(
        .getApplicationContext()
    shadowOf(connectivityManager).setActiveNetworkInfo(MOBILE_CONNECTED);
    ManagedChannel androidChannel =
        .sendBroadcast(new Intent(ConnectivityManager.CONNECTIVITY_ACTION));
import java.util.HashSet;
    shadowOf(connectivityManager).setActiveNetworkInfo(WIFI_CONNECTED);

import org.junit.Test;
          true,
    ApplicationProvider
    private HashSet<ConnectivityManager.NetworkCallback> defaultNetworkCallbacks = new HashSet<>();
    @Override
public final class AndroidChannelBuilderTest {
import org.robolectric.annotation.Implements;
    TestChannel delegateChannel = new TestChannel();
 * See the License for the specific language governing permissions and
    ManagedChannel androidChannel =
  @Config(sdk = 24)
        ConnectivityManager.NetworkCallback networkCallback) {
  @Test

import io.grpc.ManagedChannel;
import org.robolectric.shadows.ShadowNetwork;
    @Override
  @Test
   */
import android.net.Network;
@SuppressWarnings("deprecation")

      for (ConnectivityManager.NetworkCallback networkCallback : defaultNetworkCallbacks) {
    shadowOf(connectivityManager).setActiveNetworkInfo(null);
  public void nullContextDoesNotThrow_api23() {
            delegateChannel, ApplicationProvider.getApplicationContext());

import org.robolectric.annotation.Implementation;
    assertThat(delegateChannel.enterIdleCount).isEqualTo(0);
    // This should not throw with OkHttpChannelBuilder on the classpath
  public void networkChanges_api24() {
      super.setActiveNetworkInfo(activeNetworkInfo);
    public boolean isTerminated() {
    }
    // connectivity action broadcast regardless of previous connection status
    assertThat(delegateChannel.enterIdleCount).isEqualTo(1);
    }
  /**

      extends ShadowConnectivityManager {
          true,
  }
    shadowOf(connectivityManager).setActiveNetworkInfo(MOBILE_DISCONNECTED);
    assertThat(delegateChannel.enterIdleCount).isEqualTo(0);
    assertThat(delegateChannel.enterIdleCount).isEqualTo(1);
  private final android.net.NetworkInfo MOBILE_DISCONNECTED =
    shadowOf(connectivityManager).setActiveNetworkInfo(MOBILE_CONNECTED);
      }
      return false;
      return null;
    @Override
      }
          ConnectivityManager.TYPE_WIFI,
  }
    }
import static android.os.Build.VERSION_CODES.N;
    ApplicationProvider
          ConnectivityManager.TYPE_MOBILE_MMS,
    @Implementation(minSdk = LOLLIPOP)
import io.grpc.ClientCall;
    }
            delegateChannel, ApplicationProvider.getApplicationContext());
import android.net.ConnectivityManager;
        .sendBroadcast(new Intent(ConnectivityManager.CONNECTIVITY_ACTION));

        MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
import static org.robolectric.Shadows.shadowOf;
    @Override
          0,
    public ManagedChannel shutdown() {

 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    ApplicationProvider
          notifyDefaultNetworkCallbacksOnAvailable(
   * registerDefaultNetworkCallback API.

    // Disconnect, then shutdown the channel and verify that the broadcast receiver has been
    public void setActiveNetworkInfo(android.net.NetworkInfo activeNetworkInfo) {

    shadowOf(connectivityManager).setActiveNetworkInfo(MOBILE_CONNECTED);
        .getApplicationContext()
    androidChannel.shutdown();
  }
        }
          android.net.NetworkInfo.DetailedState.CONNECTED,
        .getApplicationContext()
    shadowOf(connectivityManager).setActiveNetworkInfo(null);

import static org.robolectric.annotation.LooperMode.Mode.LEGACY;
      ShadowNetworkInfo.newInstance(
import java.util.concurrent.TimeUnit;
    }
          android.net.NetworkInfo.DetailedState.CONNECTED,
  @Before
  @Test

        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
    private void notifyDefaultNetworkCallbacksOnLost(Network network) {
    public boolean isShutdown() {
          android.net.NetworkInfo.DetailedState.DISCONNECTED,
  private static class TestChannel extends ManagedChannel {
        .sendBroadcast(new Intent(ConnectivityManager.CONNECTIVITY_ACTION));

 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(delegateChannel.enterIdleCount).isEqualTo(1);
      enterIdleCount++;

    TestChannel delegateChannel = new TestChannel();
  @Config(sdk = 23)
  }
import org.robolectric.annotation.Config;
        .getApplicationContext()
    @Override
  }
          ConnectivityManager.TYPE_MOBILE,
  }
    public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
          android.net.NetworkInfo.DetailedState.DISCONNECTED,
  }
    @Implementation(minSdk = N)
@RunWith(RobolectricTestRunner.class)
    ApplicationProvider
    }
    shadowOf(connectivityManager).setActiveNetworkInfo(MOBILE_DISCONNECTED);
import android.content.Context;
  private final android.net.NetworkInfo WIFI_DISCONNECTED =
import android.content.Intent;
    shadowOf(connectivityManager).setActiveNetworkInfo(MOBILE_CONNECTED);
    ApplicationProvider

    }


          ConnectivityManager.TYPE_MOBILE_MMS,
    assertThat(delegateChannel.enterIdleCount).isEqualTo(2);
    shadowOf(connectivityManager).setActiveNetworkInfo(MOBILE_CONNECTED);
        .sendBroadcast(new Intent(ConnectivityManager.CONNECTIVITY_ACTION));
 *     http://www.apache.org/licenses/LICENSE-2.0
 * distributed under the License is distributed on an "AS IS" BASIS,
    private void notifyDefaultNetworkCallbacksOnAvailable(Network network) {
      super();
        .sendBroadcast(new Intent(ConnectivityManager.CONNECTIVITY_ACTION));
                .getApplicationContext()
    // Switch to another network to trigger enterIdle()
}
 *

@LooperMode(LEGACY)

/*
import org.robolectric.shadows.ShadowNetworkInfo;
import io.grpc.MethodDescriptor;
            delegateChannel, ApplicationProvider.getApplicationContext());
    ManagedChannel androidChannel =
      }
  @Test

