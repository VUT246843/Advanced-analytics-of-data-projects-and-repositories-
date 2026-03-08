        new CollisionLeaf<>(replaceKey, originalValue, key, value);

  }
 *
    public int hashCode() {
  }
    assertSame(null, leaf.get(key2, key2.hashCode(), 0));
    assertEquals(2, ret.size());
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
  @Test
    Key key1 = new Key(0);
  public void collisionLeaf_insert() {
    verifier.verify(CompressedIndex.combine(leaf1, key1.hashCode(), leaf2, key2.hashCode, 0));
    Object value1 = new Object();
        assertEquals(2, ret.size());
    final Key key1 = new Key(17 << 5 | 1); // 5 bit regions: (17, 1)
  @Test
    }
public class PersistentHashArrayMappedTrieTest {
    assertSame(value1, ret.get(key1, key1.hashCode(), 0));
        assertSame(value1, ret.get(key1, key1.hashCode(), 0));
        assertSame(value2, collisionLeaf.values[1].get(key2, key2.hashCode(), 0));
 */
    assertEquals(2, leaf.size());
   * A key with a settable hashcode.
    Object value = new Object();
 * you may not use this file except in compliance with the License.
    final Object value2 = new Object();
    assertTrue(ret instanceof CollisionLeaf);
    assertEquals(1, leaf2.size());
 * Licensed under the Apache License, Version 2.0 (the "License");
        new CollisionLeaf<>(key1, value1, key2, value2);
    assertSame(value1, leaf.get(key1, key1.hashCode(), 0));
    Object value1 = new Object();
        new CollisionLeaf<>(key1, value1, key2, value2);


  public void leaf_insert() {
    Key key1 = new Key(0);
    }
        assertEquals((1 << 31) | (1 << 17), collisionLeaf.bitmap);
/*
    Key key1 = new Key(0);
    Key(int hashCode) {
    Object value2 = new Object();
      throw new Error();
      this.hashCode = hashCode;
    assertSame(value2, ret.get(key2, key2.hashCode(), 0));

    Object value1 = new Object();
  }
    class Verifier {

  @Test
    verifier.verify(CompressedIndex.combine(leaf1, key1.hashCode(), leaf2, key2.hashCode(), 0));
    assertSame(value, leaf.get(key, key.hashCode(), 0));
    Verifier verifier = new Verifier();
import static org.junit.Assert.assertSame;
        assertEquals(1 << 1, collisionInternal.bitmap);
  public void collisionLeaf_assertKeysDifferent() {
    assertEquals(2, leaf.size());
        assertSame(value1, ret.get(key1, key1.hashCode(), 0));
      return String.format("Key(hashCode=%x)", hashCode);

    } catch (AssertionError expected) {


    Node<Key, Object> ret = leaf.put(insertKey, insertValue, insertKey.hashCode(), 0);
 * limitations under the License.
    Key key1 = new Key(0);
  }
    }
  }
    assertSame(value2, leaf.get(key2, key2.hashCode(), 0));

    Object value3 = new Object();
import io.grpc.PersistentHashArrayMappedTrie.CollisionLeaf;
            (CompressedIndex<Key, Object>) collisionInternal.values[0];
    assertEquals(2, ret.size());
    assertSame(value1, leaf.get(key1, key1.hashCode(), 0));
        assertSame(value2, ret.get(key2, key2.hashCode(), 0));
        CompressedIndex<Key, Object> collisionLeaf = (CompressedIndex<Key, Object>) ret;

    Verifier verifier = new Verifier();
  @Test
    assertTrue(ret instanceof CollisionLeaf);
    final Object value2 = new Object();

  public void collisionLeaf_collision() {
    }
    Node<Key, Object> ret = leaf.put(key2, value2, key2.hashCode(), 0);
    CollisionLeaf<Key, Object> leaf =
      return hashCode;
    Key key2 = new Key(0);
    try {
 * See the License for the specific language governing permissions and
    Key key = new Key(replaceKey.hashCode());

    Key key2 = new Key(key1.hashCode());
  public void leaf_collision() {
import io.grpc.PersistentHashArrayMappedTrie.Leaf;
    assertSame(replaceValue, ret.get(replaceKey, replaceKey.hashCode(), 0));
 *
    Key insertKey = new Key(1);
    Object value2 = new Object();
  @Test
      new CollisionLeaf<>(key1, new Object(), key1, new Object());
    CollisionLeaf<Key, Object> leaf =

        CompressedIndex<Key, Object> collisionInternal = (CompressedIndex<Key, Object>) ret;
  public void collisionLeaf_replace() {
    @Override
    }
package io.grpc;
    assertSame(null, leaf.get(key3, key3.hashCode(), 0));
  }
    verifier.verify(CompressedIndex.combine(leaf2, key2.hashCode(), leaf1, key1.hashCode, 0));
    final Key key1 = new Key(7);
    private final int hashCode;
    assertSame(value2, ret.get(key2, key2.hashCode(), 0));
    assertSame(null, leaf.get(key2, key2.hashCode(), 0));
    final Object value1 = new Object();
    Key key2 = new Key(key1.hashCode());
  }
 * You may obtain a copy of the License at
    final Key key2 = new Key(31 << 5 | 1); // 5 bit regions: (31, 1)
    assertSame(value, ret.get(key, key.hashCode(), 0));
    assertEquals(1, leaf.size());
    Object insertValue = new Object();
 * distributed under the License is distributed on an "AS IS" BASIS,
    final Key key2 = new Key(19);
  }

      private void verify(Node<Key, Object> ret) {
    assertSame(value1, ret.get(key1, key1.hashCode(), 0));
    assertEquals(1, leaf1.size());
    @Override


 * Unless required by applicable law or agreed to in writing, software
    assertSame(value2, ret.get(key2, key2.hashCode(), 0));
  public void compressedIndex_combine_sameIndexBit() {
  static final class Key {
  public void leaf_replace() {
        assertEquals((1 << 7) | (1 << 19), collisionLeaf.bitmap);
 *
    assertSame(value1, leaf.get(key, key.hashCode(), 0));
    Object value2 = new Object();
    Object value1 = new Object();



    assertEquals(3, ret.size());
      private void verify(Node<Key, Object> ret) {
    Node<Key, Object> ret = leaf.put(replaceKey, replaceValue, replaceKey.hashCode(), 0);

    assertSame(value1, ret.get(key1, key1.hashCode(), 0));
 *     http://www.apache.org/licenses/LICENSE-2.0
    assertEquals(1, ret.size());
import io.grpc.PersistentHashArrayMappedTrie.Node;
  @Test
import static org.junit.Assert.assertEquals;
  @Test
@RunWith(JUnit4.class)
    try {
    assertEquals(2, ret.size());
    assertTrue(ret instanceof Leaf);
        assertEquals(1, collisionInternal.values.length);
      new CollisionLeaf<>(new Key(0), new Object(), new Key(1), new Object());
    assertEquals(2, leaf.size());

      throw new Error();
}
    assertSame(insertValue, ret.get(insertKey, insertKey.hashCode(), 0));

    Key key = new Key(0);
    final Object value1 = new Object();
      }
    Leaf<Key, Object> leaf1 = new Leaf<>(key1, value1);
    verifier.verify(CompressedIndex.combine(leaf2, key2.hashCode(), leaf1, key1.hashCode(), 0));
        assertSame(value2, ret.get(key2, key2.hashCode(), 0));
    assertSame(value1, leaf.get(key1, key1.hashCode(), 0));
    Key key2 = new Key(1);

  }
    assertSame(value2, leaf.get(key2, key2.hashCode(), 0));

  @SuppressWarnings("CheckReturnValue")
    assertSame(value1, ret.get(key1, key1.hashCode(), 0));
    assertEquals(3, ret.size());
      }
    Object originalValue = new Object();
    Object value1 = new Object();
    Object replaceValue = new Object();
import org.junit.Test;
    Leaf<Key, Object> leaf1 = new Leaf<>(key1, value1);
    Node<Key, Object> ret = leaf.put(key, value2, key.hashCode(), 0);
import static junit.framework.TestCase.assertTrue;
 * Copyright 2017 The gRPC Authors

    Leaf<Key, Object> leaf2 = new Leaf<>(key2, value2);
import io.grpc.PersistentHashArrayMappedTrie.CompressedIndex;
  public void collisionLeaf_assertHashesSame() {
  public void compressedIndex_combine_differentIndexBit() {
  /**
    assertSame(value2, ret.get(key, key.hashCode(), 0));
    assertEquals(1, leaf1.size());
    assertEquals(1, leaf2.size());


    Leaf<Key, Object> leaf2 = new Leaf<>(key2, value2);
  @Test

  }
    assertSame(value1, leaf.get(key1, key1.hashCode(), 0));

import org.junit.runners.JUnit4;
    Key key1 = new Key(0);
  }
  @Test

    class Verifier {
    assertTrue(ret instanceof CompressedIndex);
    assertTrue(ret instanceof CompressedIndex);
    assertEquals(1, leaf.size());
    } catch (AssertionError expected) {
    assertSame(value3, ret.get(key3, key3.hashCode(), 0));
    Key replaceKey = new Key(0);
        assertEquals(2, ret.size());
  @SuppressWarnings("CheckReturnValue")
    }
    assertTrue(ret instanceof CollisionLeaf);

    assertSame(null, leaf.get(insertKey, insertKey.hashCode(), 0));
        assertSame(value1, collisionLeaf.values[0].get(key1, key1.hashCode(), 0));
    Key key3 = new Key(key1.hashCode());
    Leaf<Key, Object> leaf = new Leaf<>(key, value1);
        CompressedIndex<Key, Object> collisionLeaf =
        assertEquals(2, collisionLeaf.values.length);
    Object value2 = new Object();
    assertSame(value2, ret.get(key2, key2.hashCode(), 0));

   */
    assertSame(originalValue, leaf.get(replaceKey, replaceKey.hashCode(), 0));

  @Test
    assertEquals(1, leaf.size());
    }

    Leaf<Key, Object> leaf = new Leaf<>(key1, value1);



import org.junit.runner.RunWith;
    Leaf<Key, Object> leaf = new Leaf<>(key1, value1);
    Node<Key, Object> ret = leaf.put(key3, value3, key3.hashCode(), 0);
    Object value2 = new Object();
    Node<Key, Object> ret = leaf.put(key2, value2, key2.hashCode(), 0);

    public String toString() {
    CollisionLeaf<Key, Object> leaf =
