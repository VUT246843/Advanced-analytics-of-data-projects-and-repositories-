package io.grpc;
    storage.detach(Context.ROOT, contextBeforeTest);
  public void detach_threadLocalClearedOnRoot() {
public final class ThreadLocalContextStorageTest {
import java.util.logging.Handler;
    Context innerContext = Context.ROOT.withValue(KEY, new Object());
import static com.google.common.truth.Truth.assertThat;
import java.util.List;
    assertThat(storage.current()).isSameInstanceAs(context);
    }
    Handler handler = new Handler() {
@RunWith(JUnit4.class)

 *

    Context context = Context.ROOT;
  @Test
  }
import org.junit.After;
      // Make sure detaching ROOT doesn't log a warning
 * You may obtain a copy of the License at
    } finally {
    storage.detach(innerContext, storage.doAttach(innerContext));



    Logger logger = Logger.getLogger(ThreadLocalContextStorage.class.getName());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * distributed under the License is distributed on an "AS IS" BASIS,
    };
 * limitations under the License.
  private Context contextBeforeTest;

import org.junit.Test;

 * you may not use this file except in compliance with the License.
      @Override public void publish(LogRecord record) {
      storage.detach(context, old);

        logs.add(record);

 *     http://www.apache.org/licenses/LICENSE-2.0
 */
/*
  @Test
    // Attach and detach a random context
    // Explicitly choose ROOT as the current context
import org.junit.Before;

 *
    assertThat(logs).isEmpty();
    contextBeforeTest = storage.doAttach(Context.ROOT);
import java.util.logging.LogRecord;
 *
 * Unless required by applicable law or agreed to in writing, software
    Context old = storage.doAttach(context);
  private static final ThreadLocalContextStorage storage = new ThreadLocalContextStorage();
}
  }
  @After public void restoreContext() {
  private static final Context.Key<Object> KEY = Context.key("test-key");
    Context context = Context.ROOT.withValue(KEY, new Object());
import java.util.logging.Logger;
    storage.detach(context, old);
      }
    try {
    logger.addHandler(handler);
    Context old = storage.doAttach(context);
import org.junit.runner.RunWith;
  }
    final List<LogRecord> logs = new ArrayList<>();
      @Override public void close() {}


      logger.removeHandler(handler);

import java.util.ArrayList;
      @Override public void flush() {}
    assertThat(ThreadLocalContextStorage.localContext.get()).isSameInstanceAs(context);
  }
    assertThat(ThreadLocalContextStorage.localContext.get()).isNull();

 * Copyright 2019 The gRPC Authors
    // thread local must contain null to avoid leaking our ClassLoader via ROOT
import org.junit.runners.JUnit4;
  @Before public void saveContext() {
 * Licensed under the Apache License, Version 2.0 (the "License");
  public void detach_detachRoot() {
