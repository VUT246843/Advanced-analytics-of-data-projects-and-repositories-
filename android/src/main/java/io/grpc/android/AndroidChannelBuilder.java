   * Wraps an OkHttp channel and handles invoking the appropriate methods (e.g., {@link
   */
      public void onReceive(Context context, Intent intent) {
  }
  public static AndroidChannelBuilder forTarget(String target) {
        MethodDescriptor<RequestT, ResponseT> methodDescriptor, CallOptions callOptions) {
   * Builds a channel with current configurations.
    }
    public ManagedChannel shutdown() {

        }
      Log.w(LOG_TAG, "Couldn't cast OkHttpChannelProvider to ManagedChannelProvider", e);
    }
      provider = klass.getConstructor().newInstance();
      this.delegate = delegate;
        delegate.enterIdle();
  }
    return new AndroidChannel(delegateBuilder.build(), context);
 *
import io.grpc.ClientCall;
      return delegate.isTerminated();
  /**
    }
    @Override
  @Nullable private Context context;
      klassRaw = Class.forName("io.grpc.okhttp.OkHttpChannelProvider");
    @Override

 * limitations under the License.
  }
    this.delegateBuilder = Preconditions.checkNotNull(delegateBuilder, "delegateBuilder");

  /**
      imports = "io.grpc.android.AndroidChannelBuilder")
    }
    }

import android.annotation.TargetApi;
    if (OKHTTP_CHANNEL_PROVIDER == null) {
            new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
      }
    @Override
        @SuppressWarnings("deprecation")
    @Nullable private final Context context;
 *     http://www.apache.org/licenses/LICENSE-2.0
   * Creates a new builder with the given target string that will be resolved by
    }

import io.grpc.ManagedChannelProvider;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
      public void onBlockedStatusChanged(Network network, boolean blocked) {
 * you may not use this file except in compliance with the License.
                connectivityManager.unregisterNetworkCallback(defaultNetworkCallback);
package io.grpc.android;
    return this;
import io.grpc.ConnectivityState;
    @VisibleForTesting
  /**
    @Override
   * not modify the provided builder and AndroidChannelBuilder may modify it. That implies reusing
   * Creates a new builder, which delegates to the given ManagedChannelBuilder.
  }
    public <RequestT, ResponseT> ClientCall<RequestT, ResponseT> newCall(
        ConnectivityManager conn =
      @SuppressWarnings("deprecation")
          unregisterRunnable = null;
        if (networkInfo != null && networkInfo.isConnected()) {

   * Creates a new builder with the given host and port.
  private static ManagedChannelProvider findOkHttp() {
    }

 *
  private final ManagedChannelBuilder<?> delegateBuilder;
  /**
   */
      return null;
    }
    return delegateBuilder;

      @Override


        }
      this.context = context;

      throw new UnsupportedOperationException("Unable to load OkHttpChannelProvider");

              @Override
    return new AndroidChannelBuilder(builder);
import com.google.errorprone.annotations.InlineMe;
 * monitor the Android device's network state to smoothly handle intermittent network failures.
import io.grpc.ExperimentalApi;
              public void run() {
import io.grpc.ForwardingChannelBuilder;
    @Override
        unregisterRunnable =
    } catch (Exception e) {
    public void enterIdle() {
   * ManagedChannel#enterIdle}) when the device network state changes.
import android.net.Network;
    Class<? extends ManagedChannelProvider> klass;
   *
   */
import android.content.Intent;
    }
import android.os.Build;
        }
      return delegate.authority();

            new Runnable() {
              "Failed to configure network monitoring. Does app have ACCESS_NETWORK_STATE"
   *
        connectivityManager =

    }
  }
   * Enables automatic monitoring of the device's network state.
import io.grpc.InternalManagedChannelProvider;
import io.grpc.ManagedChannel;
 * @since 1.12.0
    public void notifyWhenStateChanged(ConnectivityState source, Runnable callback) {

  @Deprecated
public final class AndroidChannelBuilder extends ForwardingChannelBuilder<AndroidChannelBuilder> {
            };

    }

        if (!blocked) {

    @Nullable private final ConnectivityManager connectivityManager;

    }
    public ManagedChannel shutdownNow() {
    delegateBuilder =
   */
    private class DefaultNetworkCallback extends ConnectivityManager.NetworkCallback {
    }
    private final Object lock = new Object();
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Builds a {@link ManagedChannel} that, when provided with a {@link Context}, will automatically
          unregisterRunnable.run();
/*
    return new AndroidChannelBuilder(target);
    @Override
    } catch (ClassCastException e) {

            (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
   */

  public static AndroidChannelBuilder fromBuilder(ManagedChannelBuilder<?> builder) {
      }
    @Override
      return null;
  }
      } else {
  }
 */
   * @deprecated Use {@link #usingBuilder(ManagedChannelBuilder)} instead.
    return usingBuilder(builder);
 *
  }
        connectivityManager.registerDefaultNetworkCallback(defaultNetworkCallback);
 * <p>Currently only compatible with gRPC's OkHttp transport, which must be available at runtime.
              e);

                context.unregisterReceiver(networkReceiver);
   */
        context.registerReceiver(networkReceiver, networkIntentFilter);
 * <p>Requires the Android ACCESS_NETWORK_STATE permission.
 *
    try {
            (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        final NetworkReceiver networkReceiver = new NetworkReceiver();
    public void resetConnectBackoff() {
  @Nullable private static final ManagedChannelProvider OKHTTP_CHANNEL_PROVIDER = findOkHttp();
    public String authority() {
      }

    /** Respond to network changes. Only used on API levels < 24. */
      delegate.resetConnectBackoff();

      delegate.enterIdle();
import javax.annotation.Nullable;
  /**
import java.util.concurrent.TimeUnit;
            new Runnable() {
              public void run() {
  @Override
  protected ManagedChannelBuilder<?> delegate() {
          delegate.enterIdle();
import android.content.BroadcastReceiver;
      unregisterNetworkListener();
      public void onAvailable(Network network) {

      Log.w(LOG_TAG, "Failed to construct OkHttpChannelProvider", e);
        } catch (SecurityException e) {
    private void configureNetworkMonitoring() {
    this.context = context;
import io.grpc.MethodDescriptor;
  public ManagedChannel build() {
 * See the License for the specific language governing permissions and
  static final class AndroidChannel extends ManagedChannel {
 * Unless required by applicable law or agreed to in writing, software
  }
      @Override
      }

              @Override
import android.net.ConnectivityManager;
import com.google.errorprone.annotations.concurrent.GuardedBy;
        }
    }
      return delegate.isShutdown();
    }

    @GuardedBy("lock")

import android.content.IntentFilter;
    @Override
      } else {
 */
 *
      Log.w(LOG_TAG, "OkHttpChannelProvider.isAvailable() returned false");
      replacement = "AndroidChannelBuilder.usingBuilder(builder)",
    }
        connectivityManager = null;
   * usage should be discouraged.
              LOG_TAG,
   * <p>The provided {@code builder} becomes "owned" by AndroidChannelBuilder. The caller should
      return delegate.shutdown();
    return forTarget(GrpcUtil.authorityFromHostAndPort(name, port));
    private class NetworkReceiver extends BroadcastReceiver {
      return null;
    private void unregisterNetworkListener() {

        try {
  @ExperimentalApi("https://github.com/grpc/grpc-java/issues/6043")
  public static AndroidChannelBuilder usingBuilder(ManagedChannelBuilder<?> builder) {
      @Override
        final DefaultNetworkCallback defaultNetworkCallback = new DefaultNetworkCallback();
   * Creates a new builder, which delegates to the given ManagedChannelBuilder.
  /**

              }
      return delegate.newCall(methodDescriptor, callOptions);


  public static AndroidChannelBuilder forAddress(String name, int port) {
import com.google.common.base.Preconditions;

    try {
    }

      // Android N added the registerDefaultNetworkCallback API to listen to changes in the device's
import io.grpc.internal.GrpcUtil;

 * Licensed under the Apache License, Version 2.0 (the "License");
  /**
  @Override
    public boolean isTerminated() {
    }

    }
      // default network. For earlier Android API levels, use the BroadcastReceiver API.
      }
    try {
   *


  private static final String LOG_TAG = "AndroidChannelBuilder";
    @GuardedBy("lock")
            };
        InternalManagedChannelProvider.builderForTarget(OKHTTP_CHANNEL_PROVIDER, target);
   * {@link io.grpc.NameResolver}.
    Class<?> klassRaw;
                  + " permission?",
      delegate.notifyWhenStateChanged(source, callback);
    if (!InternalManagedChannelProvider.isAvailable(provider)) {
   * @since 1.24.0

      return delegate.shutdownNow();
    public boolean isShutdown() {
}
  }
    /** Respond to changes in the default network. Only used on API levels 24+. */
        IntentFilter networkIntentFilter =
    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
 * You may obtain a copy of the License at
    }
      }
    @TargetApi(Build.VERSION_CODES.N)
/**
      return null;
    } catch (ClassNotFoundException e) {
      if (context != null) {
    ManagedChannelProvider provider;
          delegate.enterIdle();
    public ConnectivityState getState(boolean requestConnection) {
  @InlineMe(
        unregisterRunnable =
 * Copyright 2018 The gRPC Authors
    AndroidChannel(final ManagedChannel delegate, @Nullable Context context) {
  @VisibleForTesting
      return delegate.getState(requestConnection);
      synchronized (lock) {
    return provider;
  }
  private AndroidChannelBuilder(String target) {
    @Override
    @Override
 *
          configureNetworkMonitoring();

      return delegate.awaitTermination(timeout, unit);
import com.google.common.annotations.VisibleForTesting;
  public AndroidChannelBuilder context(Context context) {
      klass = klassRaw.asSubclass(ManagedChannelProvider.class);
    private Runnable unregisterRunnable;

        if (unregisterRunnable != null) {
import io.grpc.CallOptions;
    }
      unregisterNetworkListener();
  private AndroidChannelBuilder(ManagedChannelBuilder<?> delegateBuilder) {
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N && connectivityManager != null) {
        android.net.NetworkInfo networkInfo = conn.getActiveNetworkInfo();
  @SuppressWarnings("deprecation") // Not extending ForwardingChannelBuilder2 to preserve ABI.
          Log.w(
   */
    private final ManagedChannel delegate;
   * the provided builder to build another channel may result with unexpected configurations. That
import android.content.Context;
      Log.w(LOG_TAG, "Failed to find OkHttpChannelProvider", e);

              }
import android.util.Log;
import io.grpc.ManagedChannelBuilder;
    @Override
