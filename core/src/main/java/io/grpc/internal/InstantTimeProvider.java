final class InstantTimeProvider implements TimeProvider {
package io.grpc.internal;
 *
  public long currentTimeNanos() {
/*
    long epochSeconds = now.getEpochSecond();
 *     http://www.apache.org/licenses/LICENSE-2.0

 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
/**
    Instant now = Instant.now();

import static com.google.common.math.LongMath.saturatedAdd;
 * See the License for the specific language governing permissions and
  @IgnoreJRERequirement
import java.time.Instant;
  }
 * You may obtain a copy of the License at

 */
    return saturatedAdd(TimeUnit.SECONDS.toNanos(epochSeconds), now.getNano());
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
 */
 * limitations under the License.
 *
 * you may not use this file except in compliance with the License.
  @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * Licensed under the Apache License, Version 2.0 (the "License");
 * Copyright 2024 The gRPC Authors
 *

}
 * {@link InstantTimeProvider} resolves InstantTimeProvider which implements {@link TimeProvider}.
import java.util.concurrent.TimeUnit;
