/** A container for at most one instance of {@link IBinder}, useful as an "out parameter". */
 * You may obtain a copy of the License at
 *
 * Copyright 2020 The gRPC Authors
 *
}
  /** Constructs a new, initially empty, container. */
 * limitations under the License.
package io.grpc.binder;

  }
 * distributed under the License is distributed on an "AS IS" BASIS,
import javax.annotation.Nullable;
 *     http://www.apache.org/licenses/LICENSE-2.0
    return value;
  /** Returns the contents of this container or null if it is empty. */
  @Nullable private volatile IBinder value;
    this.value = value;

  public IBinderReceiver() {}
/*
  @Nullable
 *
  protected void set(IBinder value) {
public final class IBinderReceiver {

  public IBinder get() {
 * See the License for the specific language governing permissions and
  }

 * Unless required by applicable law or agreed to in writing, software

 */
import android.os.IBinder;

 * you may not use this file except in compliance with the License.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
