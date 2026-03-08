  public void withOnReadyThreshold() {
import static java.util.concurrent.TimeUnit.MILLISECONDS;
    assertThat(CallOptions.DEFAULT.withWaitForReady().withoutWaitForReady().isWaitForReady())

 * you may not use this file except in compliance with the License.
  private static final CallOptions.Key<String> OPTION_1
  private final Deadline sampleDeadline = Deadline.after(1, NANOSECONDS, ticker);
  private final CallCredentials sampleCreds = mock(CallCredentials.class);
    assertThat(allSet.getCredentials()).isSameInstanceAs(sampleCreds);
  @Test
  // Only used in noStrayModifications()
    assertThat(opt1.getOption(OPTION_1)).isEqualTo("v1");
      .withAuthority(sampleAuthority)

  }
    }

  }
  }
import static com.google.common.util.concurrent.MoreExecutors.directExecutor;
    @Override

        && Objects.equal(o1.getAuthority(), o2.getAuthority())
    assertThat(opts2.getStreamTracerFactories()).containsExactly(tracerFactory1, tracerFactory2)
import org.junit.runner.RunWith;
      .withStreamTracerFactory(tracerFactory2);
public class CallOptionsTest {
            allSet.withCallCredentials(mock(CallCredentials.class))
    CallOptions options2 = options1.withDeadline(null);

    assertThat(actual).contains("callCredentials=null");
    assertThat(allSet.getExecutor()).isSameInstanceAs(directExecutor());
    assertThat(
    CallOptions opts = CallOptions.DEFAULT.withOption(OPTION_1, "v1");
  }
    assertSame(CallOptions.DEFAULT.withWaitForReady().getWaitForReady(), Boolean.TRUE);

import org.junit.runners.JUnit4;
    CallOptions opts3 = opts2.withStreamTracerFactory(tracerFactory2);
    public ClientStreamTracer newClientStreamTracer(StreamInfo info, Metadata headers) {

  private final String sampleCompressor = "compressor";
      .withDeadline(sampleDeadline)
        .withExecutor(new SerializingExecutor(directExecutor()))
  public void toStringMatches_noDeadline() {
  @Test
    assertThat(callOptions.getOnReadyThreshold()).isEqualTo(onReadyThreshold);
 *
    assertThat(opts.getOption(OPTION_1)).isEqualTo("v2");
    }
    }
  }

  }
  @IgnoreJRERequirement
  private final Deadline.Ticker ticker = new FakeTicker();
 * distributed under the License is distributed on an "AS IS" BASIS,
  @Test
    @Override
/*
    Deadline actual = CallOptions.DEFAULT.withDeadlineAfter(Duration.ofMinutes(1L)).getDeadline();
 *     http://www.apache.org/licenses/LICENSE-2.0

import io.grpc.ClientStreamTracer.StreamInfo;

 * limitations under the License.

  private static final CallOptions.Key<String> OPTION_2
  }
  private static class FakeTicker extends Deadline.Ticker {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  }
    assertThat(allSet.toString()).contains("0.000000001s from now");
import static com.google.common.truth.Truth.assertThat;
  @Test
    CallOptions opts = CallOptions.DEFAULT.withOption(OPTION_1, "v1").withOption(OPTION_2, "v2");
  private static boolean equal(CallOptions o1, CallOptions o2) {
    callOptions = callOptions.withWaitForReady();
    String actual = allSet
  @Test
    assertThat(deadline).isSameInstanceAs(options1.getDeadline());
    int onReadyThreshold = 1024;
import static java.util.concurrent.TimeUnit.NANOSECONDS;
    assertThat(options2.getExecutor()).isNull();
import org.junit.Test;
        .isTrue();
  public void toStringMatches_withDeadline() {
  public void toStringMatches_noDeadline_default() {
            .withCallCredentials(sampleCreds)))
      return name;
  }
import static io.grpc.testing.DeadlineSubject.deadline;
  }

      return new ClientStreamTracer() {};
        .withOnReadyThreshold(1024)

/** Unit tests for {@link CallOptions}. */
    CallOptions opt2 = opt1.withOption(OPTION_1, "v2");
      .withCallCredentials(sampleCreds)
    assertThat(defaultOpt.getOption(OPTION_1)).isEqualTo("default");
    assertSame(CallOptions.DEFAULT.withoutWaitForReady().getWaitForReady(), Boolean.FALSE);
    assertThat(
 *
  @Test
  @Test
  @Test
      .withOption(OPTION_2, "value2")
    Executor executor = directExecutor();
      // Expected
    }
      .withWaitForReady()
import com.google.common.base.Objects;

    public long nanoTime() {

    String actual = CallOptions.DEFAULT.toString();

    CallOptions opts = CallOptions.DEFAULT.withOption(OPTION_1, "v1").withOption(OPTION_1, "v2");
  @Test
import static java.util.concurrent.TimeUnit.SECONDS;
  public void noStrayModifications() {
  @Test

    assertThat(options2.getDeadline()).isNull();


    CallOptions callOptions = CallOptions.DEFAULT.withOnReadyThreshold(onReadyThreshold);
    try {
    assertThat(CallOptions.DEFAULT.getStreamTracerFactories()).isEmpty();
    assertThat(actual).contains("maxOutboundMessageSize=55");

    assertThat(allSet.getAuthority()).isSameInstanceAs(sampleAuthority);
  public void withCustomOption() {
    CallOptions options2 = options1.withExecutor(null);
    CallOptions options1 = CallOptions.DEFAULT.withDeadline(deadline);
    CallOptions defaultOpt = CallOptions.DEFAULT;
 */
    assertThat(allSet.getOption(OPTION_1)).isSameInstanceAs("value1");
import static com.google.common.truth.Truth.assertAbout;
  @Test

import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import static org.junit.Assert.fail;
package io.grpc;
  public void withOptionDoesNotMutateOriginal() {
    assertThat(CallOptions.DEFAULT.getExecutor()).isNull();
  }
      .withExecutor(directExecutor())
    return Objects.equal(o1.getDeadline(), o2.getDeadline())
  // TODO(carl-mastrangelo): consider making a CallOptionsSubject for Truth.
    @Override
      .withCompression(sampleCompressor)
    Deadline expected = Deadline.after(1, MINUTES);
    assertThat(executor).isSameInstanceAs(options1.getExecutor());

  public void withCustomOptionLastOneWins() {


  public void mutation() {
    }
      fail("Should have thrown. The list should be unmodifiable.");
  public void getWaitForReady() {
  }
  }
  public void withDeadlineAfterDuration() {
        .containsExactly(tracerFactory1, tracerFactory2, tracerFactory2).inOrder();
  }
  }
    assertThat(equal(allSet, allSet.withAuthority("blah").withAuthority(sampleAuthority)))
      = CallOptions.Key.createWithDefault("option1", "default");
  @Test
@RunWith(JUnit4.class)
    assertThat(deadline).isSameInstanceAs(options1.getDeadline());


        .withMaxInboundMessageSize(44)
  public void withStreamTracerFactory() {
  @Test
    CallOptions opts2 = opts1.withStreamTracerFactory(tracerFactory2);
      opts2.getStreamTracerFactories().clear();
    FakeTracerFactory(String name) {
        .isTrue();
    assertThat(CallOptions.DEFAULT.getDeadline()).isNull();
    public String toString() {
      = CallOptions.Key.createWithDefault("option2", "default");
  private static class FakeTracerFactory extends ClientStreamTracer.Factory {
    CallOptions opts1 = CallOptions.DEFAULT.withStreamTracerFactory(tracerFactory1);
    CallOptions options1 = CallOptions.DEFAULT.withExecutor(executor);
      // Expected

    assertThat(allSet.isWaitForReady()).isTrue();
  @Test
    assertThat(opts1.getStreamTracerFactories()).containsExactly(tracerFactory1);
    assertThat(actual).contains("onReadyThreshold=1024");
    assertThat(CallOptions.DEFAULT.isWaitForReady()).isFalse();
    assertThat(actual).contains("deadline=null");
      return time;
    Deadline deadline = Deadline.after(10, SECONDS);
    assertThat(opts.getOption(OPTION_1)).isEqualTo("v1");
  public void withAndWithoutWaitForReady() {
    assertThat(CallOptions.DEFAULT.withWaitForReady().isWaitForReady()).isTrue();

  }
  @Test
    assertThat(CallOptions.DEFAULT.getDeadline()).isNull();

 * Copyright 2015 The gRPC Authors
}
        equal(allSet,
      .withStreamTracerFactory(tracerFactory1)

        .toString();
 * Licensed under the Apache License, Version 2.0 (the "License");
  private final ClientStreamTracer.Factory tracerFactory2 = new FakeTracerFactory("tracerFactory2");
  }
        .withDeadline(null)
import java.util.concurrent.Executor;
 * See the License for the specific language governing permissions and
    assertThat(actual).contains("executor=class io.grpc.internal.SerializingExecutor");
    CallOptions opt1 = defaultOpt.withOption(OPTION_1, "v1");
    assertThat(CallOptions.DEFAULT.getCredentials()).isNull();

    CallOptions opts = CallOptions.DEFAULT;
  private final String sampleAuthority = "authority";
  public void defaultsAreAllNull() {
import java.time.Duration;
            allSet.withDeadline(Deadline.after(314, NANOSECONDS)).withDeadline(sampleDeadline)))
    private long time;
    assertAbout(deadline()).that(actual).isWithin(10, MILLISECONDS).of(expected);
    assertThat(actual).contains("maxInboundMessageSize=44");
        && Objects.equal(o1.getCredentials(), o2.getCredentials());
    } catch (UnsupportedOperationException e) {
import static org.mockito.Mockito.mock;
    assertThat(allSet.getOption(OPTION_2)).isSameInstanceAs("value2");
      CallOptions.DEFAULT.getStreamTracerFactories().add(tracerFactory1);
  @Test
  public void mutateExecutor() {
  }
        .isFalse();
    final String name;

 * You may obtain a copy of the License at
    assertThat(opts3.getStreamTracerFactories())
  private final CallOptions allSet = CallOptions.DEFAULT
    assertThat(actual).contains("streamTracerFactories=[tracerFactory1, tracerFactory2]");
import static java.util.concurrent.TimeUnit.MINUTES;
  public void withCustomOptionDefault() {
        .isTrue();
    assertThat(CallOptions.DEFAULT.getExecutor()).isNull();
  }
    assertThat(callOptions.getOnReadyThreshold()).isNull();

 *
 * Unless required by applicable law or agreed to in writing, software
    try {
    assertThat(opts.getOption(OPTION_2)).isEqualTo("v2");
      fail("Should have thrown. The list should be unmodifiable.");
      .withOption(OPTION_1, "value1")
  }
    assertThat(actual).contains("waitForReady=true");
  public void withDeadlineAfter() {
  }
    assertThat(opt2.getOption(OPTION_1)).isEqualTo("v2");
    assertThat(actual).contains("compressorName=compressor");


    callOptions = callOptions.clearOnReadyThreshold();

    assertThat(executor).isSameInstanceAs(options1.getExecutor());
import io.grpc.internal.SerializingExecutor;
    assertThat(opts.getOption(OPTION_1)).isEqualTo("default");
  @Test
        .withCallCredentials(null)
    }
  @Test
    assertThat(actual).contains("authority=authority");

  @Test
        .inOrder();
  }
  public void withMultipleCustomOption() {

    assertAbout(deadline()).that(actual).isWithin(10, MILLISECONDS).of(expected);
    assertThat(actual).contains("customOptions=[[option1, value1], [option2, value2]]");
      this.name = name;
  public void allWiths() {
    Deadline actual = CallOptions.DEFAULT.withDeadlineAfter(1, MINUTES).getDeadline();
    assertThat(actual).contains("deadline=null");
        equal(allSet,
    Deadline expected = Deadline.after(1, MINUTES);
  private final ClientStreamTracer.Factory tracerFactory1 = new FakeTracerFactory("tracerFactory1");
    assertThat(CallOptions.DEFAULT.getCompressor()).isNull();
    assertThat(CallOptions.DEFAULT.getAuthority()).isNull();
    assertNull(CallOptions.DEFAULT.getWaitForReady());
    assertThat(allSet.getCompressor()).isSameInstanceAs(sampleCompressor);
    assertThat(opts.getOption(OPTION_1)).isEqualTo("v1");
    } catch (UnsupportedOperationException e) {
    assertThat(allSet.getDeadline()).isSameInstanceAs(sampleDeadline);
        .withMaxOutboundMessageSize(55)
