    assertThat(matcher.matches("v22")).isTrue();
 *
    assertThat(matcher.matches("ess")).isTrue();
import org.junit.Test;
    assertThat(matcher.matches(InetAddress.getByName("10.10.20.0"))).isTrue();
    assertThat(matcher.matches("elite")).isFalse();
}
    matcher = HeaderMatcher.forExactValue("version", "v1", true);
    assertThat(matcher.matches("eSs")).isFalse();
    assertThat(matcher.matches(InetAddress.getByName("10.10.40.0"))).isFalse();
  public void ipMatcher_ipv6() throws Exception {
    assertThat(matcher.matches("Essence")).isFalse();
    CidrMatcher matcher = CidrMatcher.create(InetAddress.getByName("10.10.24.10"), 20);
    assertThat(matcher.matches("essential")).isFalse();
    assertThat(matcher.matches("esSEncE")).isTrue();

    assertThat(matcher.matches("v1")).isTrue();
package io.grpc.xds.internal;
  }
    matcher = CidrMatcher.create(InetAddress.getByName("0.0.0.0"), 20);
    assertThat(matcher.matches("")).isFalse();
    matcher = StringMatcher.forSuffix("ess", true);
/*

    assertThat(matcher.matches(null)).isFalse();
    assertThat(matcher.matches(null)).isFalse();
        .isTrue();

    assertThat(matcher.matches("")).isTrue();
    matcher = HeaderMatcher.forString("version", StringMatcher.forExact("v1", true), false);
import io.grpc.xds.internal.Matchers.CidrMatcher;



    assertThat(matcher.matches(InetAddress.getByName("10.32.20.0"))).isFalse();
    assertThat(matcher.matches("v22")).isFalse();
import io.grpc.xds.internal.Matchers.HeaderMatcher.Range;
    assertThat(matcher.matches("")).isTrue();
    assertThat(matcher.matches("ExcesS")).isFalse();
 *
  public void ipMatcher_ipv4() throws Exception {
  @Test
    assertThat(matcher.matches("esSEncESs")).isTrue();
 * See the License for the specific language governing permissions and
    assertThat(matcher.matches("v1.43")).isFalse();
    assertThat(matcher.matches(null)).isFalse();
    assertThat(matcher.matches(null)).isFalse();
    assertThat(matcher.matches("tag")).isTrue();
 * limitations under the License.
    assertThat(matcher.matches(InetAddress.getByName("0.0.31.0"))).isFalse();
 * You may obtain a copy of the License at
    assertThat(matcher.matches("v1x")).isFalse();
    assertThat(matcher.matches("essence")).isTrue();
    assertThat(matcher.matches(null)).isFalse();
    matcher = StringMatcher.forSafeRegEx(Pattern.compile("^es*.*"));
    matcher = StringMatcher.forExact("", true);

  public void headerMatcher() {
    assertThat(matcher.matches(null)).isFalse();
    assertThat(matcher.matches("es")).isFalse();
import com.google.re2j.Pattern;
    matcher = HeaderMatcher.forPresent("version", false, false);
    assertThat(matcher.matches(InetAddress.getByName("10.10.17.0"))).isTrue();
 * Copyright 2021 The gRPC Authors
    assertThat(matcher.matches((String)null)).isFalse();
  }
  public void stringMatcher() {
 * Licensed under the Apache License, Version 2.0 (the "License");
    assertThat(matcher.matches(InetAddress.getByName("0.0.15.0"))).isTrue();
    assertThat(matcher.matches(null)).isFalse();
    assertThat(matcher.matches((String)null)).isFalse();
    matcher = HeaderMatcher.forPrefix("version", "v2", false);
  @Test
    assertThat(matcher.matches(null)).isFalse();
    assertThat(matcher.matches("v2")).isTrue();
  }
    assertThat(matcher.matches("essence")).isFalse();
    assertThat(matcher.matches("elite")).isFalse();
    matcher = StringMatcher.forSuffix("ess", false);
    StringMatcher matcher = StringMatcher.forExact("essence", false);
    matcher = StringMatcher.forContains("ess");
import org.junit.runner.RunWith;
    assertThat(matcher.matches("v1")).isFalse();
    matcher = HeaderMatcher.forPrefix("version", "v2", true);
    assertThat(matcher.matches(null)).isFalse();
    assertThat(matcher.matches((String)null)).isFalse();
 * Unless required by applicable law or agreed to in writing, software
    CidrMatcher matcher = CidrMatcher.create(InetAddress.getByName("2012:00fe:d808::"), 36);
    matcher = HeaderMatcher.forPresent("version", true, false);
@RunWith(JUnit4.class)
    assertThat(matcher.matches(null)).isFalse();

    assertThat(matcher.matches("Essence")).isTrue();
    assertThat(matcher.matches(null)).isTrue();
    assertThat(matcher.matches("ExcesS")).isFalse();
    assertThat(matcher.matches("essence")).isTrue();
    assertThat(matcher.matches("xv1")).isTrue();
    assertThat(matcher.matches("")).isFalse();
  @Test

    matcher = StringMatcher.forSuffix("", true);
    assertThat(matcher.matches("v1")).isTrue();
    assertThat(matcher.matches("1v2")).isFalse();

    assertThat(matcher.matches("any")).isTrue();
    assertThat(matcher.matches("1")).isTrue();
    assertThat(matcher.matches("1")).isFalse();

    assertThat(matcher.matches("")).isFalse();
    assertThat(matcher.matches(InetAddress.getByName("2012:00fe:d000::0"))).isTrue();
  }
    assertThat(matcher.matches("v1")).isFalse();
    assertThat(matcher.matches("v1")).isFalse();
    assertThat(matcher.matches("ess")).isTrue();
    assertThat(matcher.matches(InetAddress.getByName("10.10.16.0"))).isTrue();
    assertThat(matcher.matches("Excess")).isTrue();
 *

    matcher = StringMatcher.forPrefix("", false);
    assertThat(matcher.matches(null)).isFalse();
    assertThat(matcher.matches("essence")).isTrue();
    matcher = HeaderMatcher.forSafeRegEx("version", Pattern.compile("v1\\..*"), true);
    matcher = HeaderMatcher.forString("version", StringMatcher.forExact("v1", true), true);
    assertThat(matcher.matches("es")).isFalse();
    assertThat(matcher.matches("e")).isFalse();
    assertThat(matcher.matches(InetAddress.getByName("2012:00fe:da81:0909:0008:4018:e930:b019")))
    assertThat(matcher.matches(InetAddress.getByName("2013:00fe:d000::0"))).isFalse();
    assertThat(matcher.matches("v2..")).isTrue();
    assertThat(matcher.matches("")).isFalse();
    assertThat(matcher.matches("any")).isTrue();
    matcher = HeaderMatcher.forPresent("version", false, true);
    assertThat(matcher.matches("essence")).isFalse();
    assertThat(matcher.matches(null)).isFalse();
    assertThat(matcher.matches("elite")).isFalse();
    matcher = HeaderMatcher.forContains("version", "v1", false);
    assertThat(matcher.matches("v2")).isFalse();
    assertThat(matcher.matches("xv1")).isTrue();

    matcher = StringMatcher.forPrefix("Ess", false);
    matcher = HeaderMatcher.forPresent("version", true, true);
    assertThat(matcher.matches("essential")).isFalse();
    assertThat(matcher.matches("ess")).isFalse();
    assertThat(matcher.matches("version")).isFalse();
    assertThat(matcher.matches("xv1")).isFalse();
 *     http://www.apache.org/licenses/LICENSE-2.0
    matcher = HeaderMatcher.forContains("version", "v1", true);
    assertThat(matcher.matches(null)).isFalse();
    assertThat(matcher.matches(InetAddress.getByName("10.10.24.10"))).isTrue();
    assertThat(matcher.matches("8080")).isTrue();
    assertThat(matcher.matches(null)).isFalse();
import static com.google.common.truth.Truth.assertThat;
    assertThat(matcher.matches(InetAddress.getByName("2012:00fe:d808::"))).isTrue();
    assertThat(matcher.matches("v1x")).isFalse();
    matcher = HeaderMatcher.forRange("version", Range.create(8080L, 8090L), true);
    assertThat(matcher.matches("v1x")).isTrue();
import org.junit.runners.JUnit4;
    assertThat(matcher.matches(InetAddress.getByName("10.10.31.0"))).isTrue();
    assertThat(matcher.matches("ess")).isTrue();
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * distributed under the License is distributed on an "AS IS" BASIS,
    assertThat(matcher.matches("tag")).isFalse();
    assertThat(matcher.matches("xv1")).isTrue();
    assertThat(matcher.matches("essence")).isTrue();
import java.net.InetAddress;
import io.grpc.xds.internal.Matchers.HeaderMatcher;
    assertThat(matcher.matches("1vx")).isTrue();
    assertThat(matcher.matches((String)null)).isFalse();

  @Test
    assertThat(matcher.matches(InetAddress.getByName("0.0.0.0"))).isFalse();
    HeaderMatcher matcher = HeaderMatcher.forExactValue("version", "v1", false);
    matcher = StringMatcher.forExact("essence", true);
    assertThat(matcher.matches(InetAddress.getByName("::0"))).isFalse();
    assertThat(matcher.matches(null)).isFalse();

    assertThat(matcher.matches("elite")).isFalse();

    assertThat(matcher.matches(null)).isFalse();

 * you may not use this file except in compliance with the License.
 */
import io.grpc.xds.internal.Matchers.StringMatcher;
    matcher = HeaderMatcher.forSuffix("version", "v1", false);
    assertThat(matcher.matches("1vx")).isFalse();

    assertThat(matcher.matches(InetAddress.getByName("10.32.20.0"))).isFalse();
    assertThat(matcher.matches("")).isFalse();
    matcher = StringMatcher.forPrefix("Ess", true);
    assertThat(matcher.matches( "v2")).isTrue();
    assertThat(matcher.matches(null)).isTrue();
    assertThat(matcher.matches(null)).isFalse();
    assertThat(matcher.matches("elite")).isTrue();
    matcher = HeaderMatcher.forSafeRegEx("version", Pattern.compile("v2.*"), false);
    assertThat(matcher.matches("ess")).isFalse();
public class MatcherTest {
    assertThat(matcher.matches("Essence")).isTrue();


    assertThat(matcher.matches("ES")).isFalse();
    matcher = HeaderMatcher.forSuffix("version", "v2", true);
    matcher = HeaderMatcher.forRange("version", Range.create(8080L, 8090L), false);
    assertThat(matcher.matches("8080")).isFalse();
