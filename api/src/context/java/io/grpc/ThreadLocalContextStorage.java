package io.grpc;
    } else {
}
  }


      // Use set(null) instead of remove() since remove() deletes the entry which is then re-created
 * distributed under the License is distributed on an "AS IS" BASIS,
 *
 * you may not use this file except in compliance with the License.
  private static final Logger log = Logger.getLogger(ThreadLocalContextStorage.class.getName());

    }
    if (toRestore != Context.ROOT) {
  // VisibleForTesting
    }
    }
      log.log(Level.SEVERE, "Context was not attached when detaching",
 *
      // layer in the stack that cannot be recovered from here.
  public Context current() {
 *

    if (current() != toDetach) {
import java.util.logging.Logger;
    Context current = current();
  public Context doAttach(Context toAttach) {
   */
      return Context.ROOT;
    if (current == null) {
 * You may obtain a copy of the License at
 * Copyright 2016 The gRPC Authors
 * Licensed under the Apache License, Version 2.0 (the "License");
      // ClassLoaders, as is common for Servlet Containers. The ThreadLocal is weakly referenced by
      localContext.set(null);
      // to be the correct one and the unbalanced state represents a coding mistake in a lower
 * See the License for the specific language governing permissions and
 * A {@link ThreadLocal}-based context storage implementation.  Used by default.
  @Override
/*
  }
  static final ThreadLocal<Context> localContext = new ThreadLocal<>();
import java.util.logging.Level;
/**
 */
    Context current = localContext.get();
      // Log a severe message instead of throwing an exception as the context to attach is assumed
      // on the next get() (because of initialValue() handling). set(null) has same performance as
   * Currently bound context.
      // the Thread, but its current value is strongly referenced and only lazily collected as new
  @Override
  }
      //
    return current;
  /**
final class ThreadLocalContextStorage extends Context.Storage {
    return current;
 * limitations under the License.
 * Unless required by applicable law or agreed to in writing, software

      // ThreadLocals are created.
          new Throwable().fillInStackTrace());
 */
    localContext.set(toAttach);
  @Override
  public void detach(Context toDetach, Context toRestore) {
      // set(toRestore).

      // Avoid leaking our ClassLoader via ROOT if this Thread is reused across multiple
      localContext.set(toRestore);

 *     http://www.apache.org/licenses/LICENSE-2.0
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
