 *
import java.util.concurrent.TimeUnit;
/**

 */
    implements ScheduledExecutorService {
import java.util.concurrent.ScheduledExecutorService;

  }
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Copyright 2019 The gRPC Authors
abstract class ForwardingScheduledExecutorService extends ForwardingExecutorService
 * distributed under the License is distributed on an "AS IS" BASIS,
/*
  @Override
    return delegate().schedule(command, delay, unit);
 *
}
 *
    return delegate().schedule(callable, delay, unit);
 * Forwards all methods to delegate.
  protected abstract ScheduledExecutorService delegate();
      Runnable command, long initialDelay, long period, TimeUnit unit) {

  public ScheduledFuture<?> scheduleWithFixedDelay(
  }
  @Override
 * See the License for the specific language governing permissions and
 * you may not use this file except in compliance with the License.

  }
 * You may obtain a copy of the License at
  public <V> ScheduledFuture<V> schedule(Callable<V> callable, long delay, TimeUnit unit) {
  }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Unless required by applicable law or agreed to in writing, software
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Override
  @Override
package io.grpc;
    return delegate().scheduleWithFixedDelay(command, initialDelay, delay, unit);
 * limitations under the License.
import java.util.concurrent.Callable;
 */
import com.google.common.util.concurrent.ForwardingExecutorService;
  public ScheduledFuture<?> scheduleAtFixedRate(
  @Override
import java.util.concurrent.ScheduledFuture;

      Runnable command, long initialDelay, long delay, TimeUnit unit) {

  public ScheduledFuture<?> schedule(Runnable command, long delay, TimeUnit unit) {
    return delegate().scheduleAtFixedRate(command, initialDelay, period, unit);

