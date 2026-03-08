  }
      // (every millisecond counts in this path).
    synchronized (this) {
  // and even when it returns false. To avoid leaks, we *always* call unbindService() in case of
    if (resolveInfo == null) {
    BINDING,
      } else {
final class ServiceBinding implements Bindable, ServiceConnection {
}
  @MainThread
      logger.log(Level.FINE, "Could not clean up after bindService() failure.", e);
            "Remote Service returned null from onBind() for "

      // 'directBootAware'-ness. This flag explicitly tells resolveService() to act the same way.
          bindResult = context.bindService(bindIntent, conn, flags);

      @Nullable UserHandle targetUserHandle,
      reportedState = State.NOT_BINDING;
              (DevicePolicyManager) context.getSystemService(Context.DEVICE_POLICY_SERVICE);

        checkState(
  void unbindInternal(Status reason) {
import android.content.pm.ResolveInfo;
        state = State.UNBOUND;
    } catch (PackageManager.NameNotFoundException e) {
import android.content.Intent;
  @AnyThread
  @AnyThread
      Observer observer) {
                    flags,
 * You may obtain a copy of the License at
          break;
          .withCause(e)
  }

      logger.log(Level.FINEST, "notify bound - notifying");
          } else {
      this.methodName = methodName;
  public ServiceInfo getConnectedServiceInfo() throws StatusException {
  }
                + name.getClassName()
  private State state;
import static io.grpc.binder.internal.SystemApis.createContextAsUser;
import static com.google.common.base.Preconditions.checkState;
        case DEVICE_POLICY_BIND_SEVICE_ADMIN:
import io.grpc.Status;
  }
    int flags = 0;
 * Copyright 2020 The gRPC Authors
  public ServiceInfo resolve() throws StatusException {
            "Server process crashed, exited or was killed (onServiceDisconnected): " + name));
      int flags,
      context.unbindService(conn);
import android.content.Context;
    sourceContext = null;
    }
      if (!bindResult.isOk()) {
  // of error handling. But inspecting recent AOSP implementations shows that, internally,

  public synchronized void bind() {
import java.util.concurrent.Executor;

  @Override
import io.grpc.binder.BinderChannelCredentials;
    mainThreadExecutor.execute(() -> notifyUnbound(reason));
      return getContextForTargetUser("cross-user v2 handshake")
  private ComponentName connectedServiceName;
  }
    checkState(sourceContext != null, "Already unbound!");
import android.content.ServiceConnection;
    if (bound) {
  synchronized boolean isSourceContextCleared() {
import java.util.logging.Logger;
            bindMethodType.methodName() + "(" + bindIntent + ") returned false");
    unbindInternal(
    clearReferences();


      }
  @VisibleForTesting
    return resolveInfo.serviceInfo;
 *


  private void notifyUnbound(Status reason) {
  public void onServiceDisconnected(ComponentName name) {
          .withDescription("RuntimeException from " + bindMethodType.methodName());
      this.targetUserHandle = targetUserHandle;
          }
import com.google.common.annotations.VisibleForTesting;
      }
      throw Status.UNIMPLEMENTED
import android.app.admin.DevicePolicyManager;
      Intent bindIntent,

      if (!bindResult) {
      Intent bindIntent,

    synchronized (this) {
                + name.getPackageName()
          } else {

 * thread.
  private final Observer observer;
            return Status.INTERNAL.withDescription(
      reportedState = State.UNBOUND;
 */
      reportedState = State.BOUND;
                    bindIntent,
 * Unless required by applicable law or agreed to in writing, software
 *
  private void clearReferences() {
          .withDescription("resolveService(" + bindIntent + " / " + targetUserHandle + ") was null")
      // Callers want 'bindIntent' to #resolve() to the same thing a follow-up call to #bind() will.
 * <p>A note on synchronization & locking in this class. Clients of this class are likely to manage
          .asException();
  @GuardedBy("this")
          bindMethodType = BindMethodType.DEVICE_POLICY_BIND_SEVICE_ADMIN;
 *
                + " targetUserHandle is not set");
 * distributed under the License is distributed on an "AS IS" BASIS,
  private final int bindFlags;
                    conn,
      state = State.UNBOUND;
              sourceContext, bindIntent, this, bindFlags, channelCredentials, targetUserHandle);
    }
  @MainThread
  @MainThread
    }
    if (reportedState == State.NOT_BINDING) {
    unbindInternal(Status.CANCELLED);

 * their own internal state via synchronization. In order to avoid deadlocks, we must not hold any
    }
    } catch (SecurityException e) {
    }
  }

        unbindFrom = sourceContext;
        }

            .resolveService(bindIntent, flags);
      return Status.INTERNAL
    } catch (RuntimeException e) {
  // States can only ever transition in one direction.
  public void onNullBinding(ComponentName name) {
            .getPackageManager()
    public String methodName() {
      if (state == State.BINDING || state == State.BOUND) {
  // error and simply ignore any "Service not registered" IAE and other RuntimeExceptions.
          .getServiceInfo(getConnectedServiceName(), /* flags= */ 0);
  private static final Logger logger = Logger.getLogger(ServiceBinding.class.getName());
      notifyBound(binder);
  private enum State {
    private final String methodName;
  private static void handleBindServiceFailure(Context context, ServiceConnection conn) {
 */
    BOUND,
  // Over the years, the API contract for Context#bindService() has been inconsistent on the subject
            "Remote Service component "
          .withDescription("connected remote service was uninstalled/disabled during handshake")
            // We don't need SystemApis because bindServiceAsUser() is simply public in R+.
          DevicePolicyManager devicePolicyManager =
 * See the License for the specific language governing permissions and
      Status bindResult =
    Context unbindFrom = null;
  @AnyThread
        } else {
          .getPackageManager()
  @Nullable private Context sourceContext; // Only null in the unbound state.
    unbindInternal(
      // But bindService() *always* ignores services that can't presently be created for lack of
          .withCause(e)
    DEVICE_POLICY_BIND_SEVICE_ADMIN("DevicePolicyManager.bindDeviceAdminServiceAsUser");
  @MainThread
          .asException();
                + " was disabled, or its package "
 *
  @Override
        state = State.BOUND;

import androidx.annotation.MainThread;
      this.channelCredentials = channelCredentials;
      // We call notify directly because we know we're on the main thread already.
    ResolveInfo resolveInfo =
    } catch (ReflectiveOperationException e) {
  @GuardedBy("this")
          : createContextAsUser(sourceContext, targetUserHandle, /* flags= */ 0);
import android.os.UserHandle;
        mainThreadExecutor.execute(() -> notifyUnbound(bindResult));
    BindMethodType bindMethodType = BindMethodType.BIND_SERVICE;
  @MainThread
        case BIND_SERVICE:
          ? sourceContext
/**
  @MainThread
 *
        Status.UNAVAILABLE.withDescription(
import javax.annotation.Nullable;
 * <p>For this reason, while internal consistency is handled with synchronization (the state field),
    }
import android.content.pm.ServiceInfo;
            return Status.INTERNAL.withDescription("Cross user Channel requires Android R+");
            bindResult = context.bindServiceAsUser(bindIntent, conn, flags, targetUserHandle);
  }
      return Status.OK;
  public void unbind() {


    if (Build.VERSION.SDK_INT >= 29) {
  }
      throw Status.INTERNAL
      int bindFlags,
      this.sourceContext = sourceContext;
 * limitations under the License.
          .withDescription("SecurityException from " + bindMethodType.methodName());

  private final Intent bindIntent;
  }
    unbindInternal(
  }
  }
      flags |= PackageManager.MATCH_DIRECT_BOOT_AUTO;
import android.os.Build;
        Status.UNIMPLEMENTED.withDescription(


      }
      unbindFrom.unbindService(this);
    try {
      observer.onUnbound(reason);
  @Override
    boolean bound = false;
  @AnyThread
  }
      // Filter out non-'directBootAware' <service>s when 'targetUserHandle' is locked. Here's why:
      throw Status.UNIMPLEMENTED // Same status code as when bindService() returns false.
 *     http://www.apache.org/licenses/LICENSE-2.0

      observer.onBound(binder);
  }
    }

import javax.annotation.concurrent.ThreadSafe;

  @AnyThread
    try {
    BIND_SERVICE("bindService"),
          bindInternal(
  @MainThread

  // to ensure there's a write barrier when these fields are first written.
      state = State.NOT_BINDING;
          bindMethodType = BindMethodType.BIND_SERVICE_AS_USER;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
                devicePolicyManager.bindDeviceAdminServiceAsUser(

    }
 * consistency on our observer callbacks is ensured by doing everything on the application's main

    }
    if (state == State.NOT_BINDING) {
    if (reportedState != State.UNBOUND) {
          .withCause(e)
        bound = true;
      this.observer = observer;
    UNBOUND,
    BIND_SERVICE_AS_USER("bindServiceAsUser"),
      this.bindIntent = bindIntent;
  private void notifyBound(IBinder binder) {
                    channelCredentials.getDevicePolicyAdminComponentName(),
  }
        connectedServiceName = className;
package io.grpc.binder.internal;
      Context context,
  private final BinderChannelCredentials channelCredentials;
    }
  @Override
    // We need to synchronize here ensure other threads see all
            "BindingChannelCredentials is expected to have null devicePolicyAdmin when"
          .asException();
        handleBindServiceFailure(sourceContext, this);
                + bindIntent
        return Status.UNIMPLEMENTED.withDescription(
            channelCredentials.getDevicePolicyAdminComponentName() == null,

        getContextForTargetUser("Cross-user pre-auth")
      if (state == State.BINDING) {
  private final Executor mainThreadExecutor;
    BindMethodType(String methodName) {
      logger.log(Level.FINEST, "notify unbound - notifying");
    try {
    }
        if (channelCredentials.getDevicePolicyAdminComponentName() != null) {
  @Override

  private static Status bindInternal(
          break;
    logger.log(Level.FINEST, "notify unbound ", reason);
    checkState(connectedServiceName != null, "onBound() not yet called!");
      }
import android.content.pm.PackageManager;
      Executor mainThreadExecutor,
      return targetUserHandle == null
                    targetUserHandle);
      Context sourceContext,
          if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
  private Context getContextForTargetUser(String purpose) throws StatusException {
    // non-final fields initialized after the constructor.
    NOT_BINDING,
  // they're only modified in the main thread. The constructor contains a synchronized block
          break;
      boolean bindResult = false;
  }
  }
  // The following fields are intentionally not guarded, since (aside from the constructor),
  }
 * Manages an Android binding that's restricted to at most one connection to the remote Service.
            bindResult =
          }
    }
    synchronized (this) {
      return Status.PERMISSION_DENIED
    try {
import android.os.IBinder;
 * locks while calling observer callbacks.
  }
  ServiceBinding(
      @Nullable UserHandle targetUserHandle) {
  @Override
  // bindService() retains a reference to the ServiceConnection when it throws certain Exceptions
      return methodName;

 * you may not use this file except in compliance with the License.
import java.util.logging.Level;
      }
    } catch (RuntimeException e) {
                "Device policy admin binding requires Android R+");
    }
  // Type of the method used when binding the service.
        Status.UNAVAILABLE.withDescription(
  @Override
  private State reportedState; // Only used on the main thread.
                + name));
import com.google.errorprone.annotations.concurrent.GuardedBy;
  public void onBindingDied(ComponentName name) {

 * Licensed under the Apache License, Version 2.0 (the "License");
      this.bindFlags = bindFlags;
                + " (onNullBinding): "
      if (targetUserHandle == null) {
          if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
      BinderChannelCredentials channelCredentials,
      BinderChannelCredentials channelCredentials,
  public void onServiceConnected(ComponentName className, IBinder binder) {
    }
      state = State.BINDING;
@ThreadSafe
  }
  private synchronized ComponentName getConnectedServiceName() {

      }
    if (unbindFrom != null) {
      switch (bindMethodType) {
        case BIND_SERVICE_AS_USER:
    }
      ServiceConnection conn,
  @Nullable private final UserHandle targetUserHandle;
  }
      this.mainThreadExecutor = mainThreadExecutor;
import androidx.annotation.AnyThread;
/*
  @Override
                + " was disabled, force-stopped, replaced or uninstalled (onBindingDied)."));
          .withDescription(purpose + " requires SDK_INT >= R and @SystemApi visibility")
import android.content.ComponentName;
    return sourceContext == null;
import io.grpc.StatusException;
  @AnyThread

            // TODO(#12279): Use SystemApis to make this work pre-R.
    return connectedServiceName;
  private enum BindMethodType {
    }
