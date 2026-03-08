
 * You may obtain a copy of the License at

 * distributed under the License is distributed on an "AS IS" BASIS,
import io.opentelemetry.api.metrics.LongCounter;



    abstract Builder serverTotalSentCompressedMessageSizeCounter(LongHistogram counter);
  abstract LongHistogram clientCallRetriesCounter();


  @Nullable
    abstract Builder serverCallDurationCounter(DoubleHistogram counter);
  @Nullable
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
  }
    abstract Builder clientCallRetriesCounter(LongHistogram counter);

  abstract LongHistogram clientTotalReceivedCompressedMessageSizeCounter();
  abstract LongCounter clientAttemptCountCounter();
  @Nullable
    abstract Builder serverTotalReceivedCompressedMessageSizeCounter(


        LongHistogram counter);


 *
  @Nullable
@AutoValue


  static Builder builder() {

  @Nullable
    return new AutoValue_OpenTelemetryMetricsResource.Builder();
  @Nullable
  @Nullable
abstract class OpenTelemetryMetricsResource {
    abstract OpenTelemetryMetricsResource build();
    abstract Builder clientAttemptDurationCounter(DoubleHistogram counter);
 * limitations under the License.
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    abstract Builder clientCallTransparentRetriesCounter(LongHistogram counter);
  @AutoValue.Builder
    abstract Builder serverCallCountCounter(LongCounter counter);
package io.grpc.opentelemetry;

 * Copyright 2023 The gRPC Authors
 * See the License for the specific language governing permissions and
    abstract Builder clientAttemptCountCounter(LongCounter counter);
        LongHistogram counter);
import io.opentelemetry.api.metrics.LongHistogram;
 *     http://www.apache.org/licenses/LICENSE-2.0

    abstract Builder clientTotalReceivedCompressedMessageSizeCounter(

  @Nullable


  @Nullable
import javax.annotation.Nullable;


}

import com.google.auto.value.AutoValue;
  abstract LongHistogram clientCallTransparentRetriesCounter();
  abstract DoubleHistogram clientAttemptDurationCounter();

  abstract LongHistogram clientCallHedgesCounter();
  @Nullable
  abstract LongCounter serverCallCountCounter();
    abstract Builder clientCallHedgesCounter(LongHistogram counter);
import io.opentelemetry.api.metrics.DoubleHistogram;

 *
  abstract LongHistogram serverTotalReceivedCompressedMessageSizeCounter();
  abstract DoubleHistogram clientCallRetryDelayCounter();
    abstract Builder clientCallRetryDelayCounter(DoubleHistogram counter);

  abstract LongHistogram clientTotalSentCompressedMessageSizeCounter();

  abstract DoubleHistogram serverCallDurationCounter();
    abstract Builder clientTotalSentCompressedMessageSizeCounter(LongHistogram counter);

  abstract static class Builder {
  }
/*
  /* Server Metrics */
  abstract DoubleHistogram clientCallDurationCounter();
  @Nullable

  @Nullable
  /* Client Metrics */
  @Nullable
  abstract LongHistogram serverTotalSentCompressedMessageSizeCounter();

 * Unless required by applicable law or agreed to in writing, software

 */
 *
    abstract Builder clientCallDurationCounter(DoubleHistogram counter);
