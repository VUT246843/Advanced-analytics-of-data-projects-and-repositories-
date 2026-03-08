  }
        return o instanceof EqualObject;
    Attributes attr1 = Attributes.newBuilder().set(key, v1).build();

  }
  @Test

    Attributes newAttrs = attrsBuilder.discard(YOLO_KEY).build();
    assertThat(newAttrs.keysForTest()).doesNotContain(YOLO_KEY);
    assertThat(attrs.keysForTest()).hasSize(2);
  }

  @Test
  private static final Attributes.Key<String> YOLO_KEY = Attributes.Key.create("yolo");
 * Licensed under the Apache License, Version 2.0 (the "License");

  }
    Attributes newAttrs = attrs.toBuilder().discard(YOLO_KEY).build();
  public void valueEquality() {
  }
package io.grpc;
    EqualObject v2 = new EqualObject();
        .set(YOLO_KEY, "Or not to be?")
  public void empty() {
  public void toBuilder() {
        .toBuilder()

        .build();
    assertEquals(attr1.hashCode(), attr2.hashCode());

        .set(YOLO_KEY, "To be?")

    assertNull(newAttrs.get(YOLO_KEY));
  }
    assertNull(newAttrs.get(YOLO_KEY));

 *     http://www.apache.org/licenses/LICENSE-2.0
import static org.junit.Assert.assertEquals;
    assertNotSame(v1, v2);
    assertThat(Attributes.EMPTY.keysForTest()).isEmpty();
    assertThat(newAttrs.keysForTest()).doesNotContain(YOLO_KEY);
        .set(Attributes.Key.create("yolo"), "I'm not a duplicate")
@RunWith(JUnit4.class)
        .set(YOLO_KEY, "To be?")
  public void discard_baseAttributes() {
  }
    Attributes attrs = Attributes.newBuilder().set(YOLO_KEY, "value").build();
    assertThat(attrs.keysForTest()).hasSize(2);
    Attributes.Builder attrs = Attributes.newBuilder().set(YOLO_KEY, "value");
    }


  @Test
        .build()
import org.junit.Test;
    Attributes attrs = Attributes.newBuilder()
    Attributes attrs = Attributes.newBuilder()
import static com.google.common.truth.Truth.assertThat;

    assertSame("To be, or not to be?", attrs.get(YOLO_KEY));
    Attributes newAttrs = attrs.discard(YOLO_KEY).build();
    Attributes.Builder attrsBuilder = attrs.toBuilder().set(YOLO_KEY, "other value");
  public void duplicates() {
  @Test
    assertThat(attrs.get(YOLO_KEY)).isEqualTo("Or not to be?");
 * You may obtain a copy of the License at


}
  @Test

  public void buildAttributes() {

    assertThat(attrs.get(YOLO_KEY)).isEqualTo("Or not to be?");
    EqualObject v1 = new EqualObject();
  }
    assertThat(newAttrs.keysForTest()).doesNotContain(YOLO_KEY);
import org.junit.runners.JUnit4;
  public void discard_noBase() {
      }
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    Attributes.Key<EqualObject> key = Attributes.Key.create("ints");
    assertNull(newAttrs.get(YOLO_KEY));
        return 42;
  @Test
/*


 * limitations under the License.
  @Test
 *

        .set(YOLO_KEY, "Or not to be?")
      @Override public boolean equals(Object o) {
 *
/** Unit tests for {@link Attributes}. */
public class AttributesTest {
        .build();
    class EqualObject {
    Attributes attrs = Attributes.newBuilder().set(YOLO_KEY, "To be, or not to be?").build();
  }
import static org.junit.Assert.assertSame;
    assertEquals(v1, v2);
 * See the License for the specific language governing permissions and
  public void discard_empty() {
 *
      }

    assertThat(attrs.keysForTest()).hasSize(1);

        .set(Attributes.Key.create("yolo"), "I'm not a duplicate")
    Attributes newAttrs = Attributes.EMPTY.toBuilder().discard(YOLO_KEY).build();

 * Copyright 2016 The gRPC Authors
import org.junit.runner.RunWith;
  public void discard_baseAttributesAndBuilder() {
  @Test
 * distributed under the License is distributed on an "AS IS" BASIS,
import static org.junit.Assert.assertNotSame;
  @Test
      @Override public int hashCode() {
 * Unless required by applicable law or agreed to in writing, software
    Attributes attrs = Attributes.newBuilder().set(YOLO_KEY, "value").build();
    assertNull(newAttrs.get(YOLO_KEY));
 */
    assertEquals(attr1, attr2);
    Attributes attr2 = Attributes.newBuilder().set(key, v2).build();
 * you may not use this file except in compliance with the License.
    
import static org.junit.Assert.assertNull;
    assertThat(newAttrs.keysForTest()).doesNotContain(YOLO_KEY);
