    } finally {
 * {@link Context#wrap(Runnable)} without requiring the construction of an additional object.
  }
 */
  @Override
 * distributed under the License is distributed on an "AS IS" BASIS,
 * Utility base implementation of {@link Runnable} that performs the same function as
 * limitations under the License.
 * Copyright 2015 The gRPC Authors


/*

 * You may obtain a copy of the License at
      context.detach(previous);
/**
 * Unless required by applicable law or agreed to in writing, software
 *

 *     http://www.apache.org/licenses/LICENSE-2.0
    this.context = context;
 */
    Context previous = context.attach();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    try {
 * you may not use this file except in compliance with the License.
package io.grpc.internal;
  }

 *
 * Licensed under the Apache License, Version 2.0 (the "License");
  private final Context context;
    }
  protected ContextRunnable(Context context) {
  public abstract void runInContext();

}
 * See the License for the specific language governing permissions and
  public final void run() {
abstract class ContextRunnable implements Runnable {
 *

      runInContext();
import io.grpc.Context;
