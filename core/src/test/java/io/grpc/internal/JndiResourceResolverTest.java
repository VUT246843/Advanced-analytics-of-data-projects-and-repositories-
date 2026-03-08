    } catch (javax.naming.NameNotFoundException e) {
 *
import io.grpc.internal.JndiResourceResolverFactory.JndiRecordFetcher;
  public void normalizeDataRemovesJndiFormattingForTxtRecords() {

import org.junit.runners.JUnit4;
  public void txtRecordLookup() throws Exception {
 * Licensed under the Apache License, Version 2.0 (the "License");

/**

  @Test

 *
 *
package io.grpc.internal;
}
 * distributed under the License is distributed on an "AS IS" BASIS,
 * See the License for the specific language governing permissions and
@RunWith(JUnit4.class)
        new SrvRecord("bar.example.com.", 42));
 * you may not use this file except in compliance with the License.
public class JndiResourceResolverTest {
    assertThat(resolver.resolveSrv("service.example.com")).isEqualTo(golden);
import io.grpc.internal.JndiResourceResolverFactory.RecordFetcher;
    assertEquals("blah", JndiResourceResolver.unquote("blah"));
    List<SrvRecord> golden = Arrays.asList(
/*
    when(recordFetcher.getAllRecords("TXT", "dns:///service.example.com"))
    assertEquals("blahblah", JndiResourceResolver.unquote("blah blah"));
    RecordFetcher recordFetcher = mock(RecordFetcher.class);
        .thenReturn(Arrays.asList(
  }

    JndiResourceResolver resolver = new JndiResourceResolver(recordFetcher);

 *     http://www.apache.org/licenses/LICENSE-2.0
    assertThat(resolver.resolveTxt("service.example.com")).isEqualTo(golden);
      Assume.assumeNoException(e);
import org.junit.Test;
    RecordFetcher recordFetcher = new JndiRecordFetcher();

 * limitations under the License.
  @SuppressWarnings("deprecation")
        .thenReturn(Arrays.asList("foo", "\"bar\""));
import java.util.Arrays;
  @Test
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
    }
 */
import java.util.List;
 */

    JndiResourceResolver resolver = new JndiResourceResolver(recordFetcher);
  @Test
import static org.mockito.Mockito.when;
import io.grpc.internal.JndiResourceResolverFactory.JndiResourceResolver;
    Assume.assumeNoException(new JndiResourceResolverFactory().unavailabilityCause());
    assertEquals("", JndiResourceResolver.unquote("\"\""));
        new SrvRecord("foo.example.com.", 314),
    assertEquals("blah\\blah", JndiResourceResolver.unquote("\"blah\\\\blah\""));


  }
 * You may obtain a copy of the License at
      recordFetcher.getAllRecords("SRV", "dns:///localhost");
    RecordFetcher recordFetcher = mock(RecordFetcher.class);
 * Unit tests for {@link JndiResourceResolverFactory}.
    assertEquals("blah blah", JndiResourceResolver.unquote("\"blah blah\""));

  public void jndiResolverWorks() throws Exception {
    } catch (javax.naming.CommunicationException e) {
    when(recordFetcher.getAllRecords("SRV", "dns:///service.example.com"))
  @Test
            "0 0 314 foo.example.com.", "0 0 42 bar.example.com.", "0 0 1 discard.example.com"));
import org.junit.runner.RunWith;
  }
import io.grpc.internal.DnsNameResolver.SrvRecord;
 * Unless required by applicable law or agreed to in writing, software
    try {
    assertEquals("blahfoo blah", JndiResourceResolver.unquote("blah \"foo blah\""));
 * Copyright 2018 The gRPC Authors
import static com.google.common.truth.Truth.assertThat;
import org.junit.Assume;
import static org.junit.Assert.assertEquals;
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
import static org.mockito.Mockito.mock;
  @IgnoreJRERequirement
    List<String> golden = Arrays.asList("foo", "bar");
  }
  public void srvRecordLookup() throws Exception {
    assertEquals("blah\"blah", JndiResourceResolver.unquote("\"blah\\\"blah\""));
      Assume.assumeNoException(e);
