    if (nextAuthRequest == null) {
    /** Provides this SecurityPolicy's response to this authorization request. */
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

      throw new TimeoutException();

import com.google.common.util.concurrent.SettableFuture;
import static com.google.common.base.Preconditions.checkState;
      this.uid = uid;
    }
import com.google.common.util.concurrent.ListenableFuture;
    pendingRequests.add(request);

    /** The argument passed to {@link AsyncSecurityPolicy#checkAuthorizationAsync(int)}. */
  public ListenableFuture<Status> checkAuthorizationAsync(int uid) {
import java.util.concurrent.LinkedBlockingDeque;
    AuthRequest nextAuthRequest = pendingRequests.poll(timeout, unit);
    private final SettableFuture<Status> resultFuture = SettableFuture.create();
import io.grpc.binder.AsyncSecurityPolicy;
 * An {@link AsyncSecurityPolicy} that lets unit tests verify the exact order of authorization
   * request arrives in time.
/**
      return resultFuture.isCancelled();
    public void setResult(Throwable t) {

    }
 * See the License for the specific language governing permissions and
      checkState(resultFuture.set(result));
    }

  /** Represents a single call to {@link AsyncSecurityPolicy#checkAuthorizationAsync(int)}. */
    return nextAuthRequest;
   */
package io.grpc.binder.internal;
/*
    public boolean isCancelled() {

import java.util.concurrent.TimeUnit;
 * Unless required by applicable law or agreed to in writing, software
public class SettableAsyncSecurityPolicy extends AsyncSecurityPolicy {
   * Waits for the next "check authorization" request to be made and returns it, throwing in case no
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
 */
 * you may not use this file except in compliance with the License.
      throws InterruptedException, TimeoutException {




 */
  }
 * Licensed under the Apache License, Version 2.0 (the "License");

 * requests and respond to them one at a time.
 * distributed under the License is distributed on an "AS IS" BASIS,
    /** Tests if the future returned for this authorization request was cancelled by the caller. */
    public void setResult(Status result) {
import java.util.concurrent.TimeoutException;
} * You may obtain a copy of the License at
      checkState(resultFuture.setException(t));
    /** Simulates an exceptional response to this authorization request. */
    }
 *
    }
 * limitations under the License.
  public static class AuthRequest {


 * Copyright 2025 The gRPC Authors
 *
  /**
    AuthRequest request = new AuthRequest(uid);
  }
  private final LinkedBlockingDeque<AuthRequest> pendingRequests = new LinkedBlockingDeque<>();
  }
    private AuthRequest(int uid) {
    public final int uid;
    return request.resultFuture;
 *
import io.grpc.Status;
  public AuthRequest takeNextAuthRequest(long timeout, TimeUnit unit)
