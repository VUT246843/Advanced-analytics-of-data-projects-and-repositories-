 *
 * Unless required by applicable law or agreed to in writing, software
 * See the License for the specific language governing permissions and
public class InternalLogIdTest {
    InternalLogId name = InternalLogId.allocate("foo", "deets");
 *     http://www.apache.org/licenses/LICENSE-2.0
 */

  }
 * you may not use this file except in compliance with the License.
    Truth.assertThat(name.toString()).matches("InternalLogIdTest\\$\\d+<\\d+>: \\(deets\\)");
import org.junit.runners.JUnit4;
import org.junit.Test;
 * Copyright 2018 The gRPC Authors

    Truth.assertThat(name.toString()).matches("InternalLogIdTest<\\d+>: \\(deets\\)");
import com.google.common.truth.Truth;

    InternalLogId name = InternalLogId.allocate(new Serializable() {}.getClass(), "deets");
  @Test
  }
    InternalLogId name = InternalLogId.allocate(getClass(), "deets");
  public void shortAnonymousClassName() {
import java.io.Serializable;
@RunWith(JUnit4.class)
  }
  }
    Truth.assertThat(name.toString()).matches("foo<\\d+>: \\(deets\\)");
 *
 * Licensed under the Apache License, Version 2.0 (the "License");


 * limitations under the License.
  public void toString_includesDetails() {
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test

 * distributed under the License is distributed on an "AS IS" BASIS,
}
  @Test
  
/*
    InternalLogId name = InternalLogId.allocate("foo", NO_DETAILS);
  private static final String NO_DETAILS = null;
 * You may obtain a copy of the License at
  public void shortClassName() {

  @Test
    Truth.assertThat(name.shortName()).matches("foo<\\d+>");
  public void shortName() {
package io.grpc;
import org.junit.runner.RunWith;
 *
