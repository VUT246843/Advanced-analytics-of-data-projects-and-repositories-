      return new AutoValue_FaultConfig_FractionalPercent(numerator, denominatorType);




  }
 *
 * Unless required by applicable law or agreed to in writing, software
      return FaultDelay.create(delayNanos, false, percent);
    abstract DenominatorType denominatorType();


    private static FaultAbort create(
  abstract FaultAbort faultAbort();
 * you may not use this file except in compliance with the License.

        @Nullable Long delayNanos, boolean headerDelay, FractionalPercent percent) {
      return FaultDelay.create(null, true, percentage);
  abstract static class FractionalPercent {
  @Nullable


  abstract static class FaultDelay {

abstract class FaultConfig implements FilterConfig {
      return new AutoValue_FaultConfig_FaultAbort(status, headerAbort, percent);
      return FaultAbort.create(status, false, percent);
    static FractionalPercent perHundred(int numerator) {
@AutoValue
        int numerator, DenominatorType denominatorType) {
  @Nullable
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @AutoValue
 *

  /** Fault configurations for aborting requests. */
 *     http://www.apache.org/licenses/LICENSE-2.0
      return FractionalPercent.create(numerator, DenominatorType.MILLION);
  }
      return FractionalPercent.create(numerator, DenominatorType.HUNDRED);
package io.grpc.xds;

import javax.annotation.Nullable;

  @AutoValue

    abstract boolean headerAbort();
      @Nullable Integer maxActiveFaults) {
      return new AutoValue_FaultConfig_FaultDelay(delayNanos, headerDelay, percent);
    return FaultFilter.TYPE_URL;

    static FractionalPercent create(
    }
      return FaultAbort.create(null, true, percent);
    @Nullable
    abstract Long delayNanos();

 * limitations under the License.
  abstract Integer maxActiveFaults();
    static FaultAbort forHeader(FractionalPercent percent) {
  }
    }
        @Nullable Status status, boolean headerAbort, FractionalPercent percent) {
 *
    }

    }
    }
    }


      @Nullable FaultDelay faultDelay, @Nullable FaultAbort faultAbort,



    @Nullable
 * You may obtain a copy of the License at
    static FaultAbort forStatus(Status status, FractionalPercent percent) {
  }
    return new AutoValue_FaultConfig(faultDelay, faultAbort, maxActiveFaults);
/*
  @Override
      return FractionalPercent.create(numerator, DenominatorType.TEN_THOUSAND);
    }
      HUNDRED, TEN_THOUSAND, MILLION
  @Nullable
    abstract Status status();
  abstract FaultDelay faultDelay();


import com.google.auto.value.AutoValue;


}
  @AutoValue
    static FractionalPercent perTenThousand(int numerator) {
      checkNotNull(status, "status");
  static FaultConfig create(
    }
  }
    abstract FractionalPercent percent();
 * Licensed under the Apache License, Version 2.0 (the "License");
import io.grpc.Status;
 * Copyright 2021 The gRPC Authors
    private static FaultDelay create(
    static FaultDelay forFixedDelay(long delayNanos, FractionalPercent percent) {
 */
    }
    abstract boolean headerDelay();
    abstract int numerator();
 * See the License for the specific language governing permissions and
    abstract FractionalPercent percent();
 * distributed under the License is distributed on an "AS IS" BASIS,
import io.grpc.xds.Filter.FilterConfig;
    static FractionalPercent perMillion(int numerator) {
    static FaultDelay forHeader(FractionalPercent percentage) {
  public final String typeUrl() {
  /** Fault configurations for delaying requests. */
    enum DenominatorType {
import static com.google.common.base.Preconditions.checkNotNull;
    }

/** Fault injection configurations. */
    }
  abstract static class FaultAbort {
