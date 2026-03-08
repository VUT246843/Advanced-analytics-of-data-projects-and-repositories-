    }
import java.util.concurrent.Executor;
  public void applyRequestMetadata_secondFails() {

      this.status = status;
      }
      assertThat(this.status).isNull();
    }

  private static final Metadata.Key<String> METADATA_KEY =




    assertThat(applier.status).isSameInstanceAs(failure);
    assertThat(applier.status).isSameInstanceAs(failure);
    callCredentials.applyRequestMetadata(requestInfo, appExecutor, applier);

 *
    }
 * limitations under the License.
    @Override public void fail(Status status) {
    callCredentials = new CompositeCallCredentials(
  }
 * you may not use this file except in compliance with the License.
  private CompositeCallCredentials callCredentials;
  private FakeMetadataApplier applier = new FakeMetadataApplier();
  }
    Status failure = Status.UNAVAILABLE.withDescription("expected");
 *
        new FakeCallCredentials(createMetadata(METADATA_KEY, "value2")));
      assertThat(this.status).isNull();
  private static class FakeMetadataApplier extends CallCredentials.MetadataApplier {

import org.junit.Test;
/*

 * See the License for the specific language governing permissions and
import org.junit.runner.RunWith;
      assertThat(this.headers).isNull();
        applier.apply(headers);
  private Executor appExecutor;
    }
        new FakeCallCredentials(failure));

      } else {
    private final Metadata headers;
    @Override public void apply(Metadata headers) {
    callCredentials.applyRequestMetadata(requestInfo, appExecutor, applier);
    assertThat(applier.headers.getAll(METADATA_KEY)).containsExactly("value1", "value2");
    Status failure = Status.UNAVAILABLE.withDescription("expected");
        new FakeCallCredentials(createMetadata(METADATA_KEY, "value2")));
    metadata.put(key, value);
 * Unless required by applicable law or agreed to in writing, software
  public void applyRequestMetadata_firstFails() {
  @Test
        new FakeCallCredentials(createMetadata(METADATA_KEY, "value1")),
      this.status = status;
      this.headers = headers;
    private final Status status;
        CallCredentials.RequestInfo requestInfo, Executor appExecutor,
  }
      this.headers = null;
    callCredentials.applyRequestMetadata(requestInfo, appExecutor, applier);
  }
 * Copyright 2020 The gRPC Authors



    return metadata;
        new FakeCallCredentials(failure),
    public FakeCallCredentials(Status status) {
  }
    @Override public void applyRequestMetadata(

        new FakeCallCredentials(createMetadata(METADATA_KEY, "value1")),
 * You may obtain a copy of the License at
      this.headers = headers;
 * Licensed under the Apache License, Version 2.0 (the "License");
  private static class FakeCallCredentials extends CallCredentials {
        applier.fail(status);
package io.grpc;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
public final class CompositeCallCredentialsTest {
    public FakeCallCredentials(Metadata headers) {
import org.junit.runners.JUnit4;
  @Test

 *
}
  }
    }
  private CallCredentials.RequestInfo requestInfo;
 * distributed under the License is distributed on an "AS IS" BASIS,
    Metadata metadata = new Metadata();
      this.status = null;
 *     http://www.apache.org/licenses/LICENSE-2.0
  @Test
  public void applyRequestMetadata_bothSucceed() {
    private Metadata headers;
 */
    assertThat(applier.headers).isNotNull();
      Metadata.Key.of("key", Metadata.ASCII_STRING_MARSHALLER);
@RunWith(JUnit4.class)
    callCredentials = new CompositeCallCredentials(
    private Status status;
  private static Metadata createMetadata(Metadata.Key<String> key, String value) {
import static com.google.common.truth.Truth.assertThat;

    callCredentials = new CompositeCallCredentials(
        CallCredentials.MetadataApplier applier) {
      if (headers != null) {
      assertThat(this.headers).isNull();
