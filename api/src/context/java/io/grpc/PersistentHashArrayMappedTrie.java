 */
    public Leaf(K key, V value) {
    private static final int BITS_MASK = 0x1F;
      }
        return new CompressedIndex<>(indexBit1, values, node.size());
    public Node<K,V> put(K key, V value, int hash, int bitsConsumed) {
    }
    }
 */
      int compressedIndex = compressedIndex(indexBit);
  // Not actually annotated to avoid depending on guava
      } else {
        newValues[keyIndex] = value;
    }
          Node<K,V> nodeCopy = node1;


        Node<K,V> node = combine(node1, hash1, node2, hash2, bitsConsumed + BITS);
    @Override
        return null;
        return new CollisionLeaf<>(newKeys, newValues);
    @Override
      assert key1 != key2;
    private CollisionLeaf(K[] keys, V[] values) {
      valuesSb.append("CompressedIndex(")
import java.util.Arrays;
        if (keys[i] == key) {
            values[compressedIndex].put(key, value, hash, bitsConsumed + BITS);
      }

        return new CompressedIndex<>(indexBit1 | indexBit2, values, node1.size() + node2.size());
    return root.put(key, value, key.hashCode(), 0);
    public Node<K,V> put(K key, V value, int hash, int bitsConsumed) {
 * limitations under the License.
        return new CollisionLeaf<>(this.key, this.value, key, value);
    }
        System.arraycopy(values, 0, newValues, 0, compressedIndex);

      return (hash >>> bitsConsumed) & BITS_MASK;

      valuesSb.append("CollisionLeaf(");
      int compressedIndex = compressedIndex(indexBit);
        return value;
  // Not actually annotated to avoid depending on guava

  }

      this.key = key;

    // -1 if not found
      if (thisHash != hash) {
        newValues[keys.length] = value;
/*
    @Override
 *
      } else {
   * Returns a new trie where the key is set to the specified value.
      return 1 << uncompressedIndex;
      if (this.key == key) {
            newValues,
      return 1;
      } else if (this.key == key) {
/**
      int indexBit2 = indexBit(hash2, bitsConsumed);
  static <K,V> Node<K,V> put(Node<K,V> root, K key, V value) {
      if ((bitmap & indexBit) == 0) {
      int indexBit1 = indexBit(hash1, bitsConsumed);
    int size();
    final Node<K,V>[] values;
      }
      for (int i = 0; i < values.length; i++) {
    @Override
            values.length - compressedIndex);
        return new CompressedIndex<>(newBitmap, newValues, size() + 1);
    static <K,V> Node<K,V> combine(
        // Replace
      return String.format("Leaf(key=%s value=%s)", key, value);
  }

 * paper.
      this((K[]) new Object[] {key1, key2}, (V[]) new Object[] {value1, value2});
        }
      this.keys = keys;
    public int size() {

    private static final int BITS = 5;
      }
 * You may obtain a copy of the License at
        int newBitmap = bitmap | indexBit;
 * Licensed under the Apache License, Version 2.0 (the "License");
      }
        @SuppressWarnings("unchecked")
      StringBuilder valuesSb = new StringBuilder();
      if (indexBit1 == indexBit2) {
          return values[i];
    private CompressedIndex(int bitmap, Node<K,V>[] values, int size) {
      return valuesSb.append(")").toString();
    @Override

      if ((bitmap & indexBit) == 0) {
        Node<K,V>[] values = (Node<K,V>[]) new Node<?,?>[] {node};
        System.arraycopy(
  // Not actually annotated to avoid depending on guava
    public V get(K key, int hash, int bitsConsumed) {
        return CompressedIndex.combine(

 * favors simplicity and low memory allocation during insertion. Although the

    public V get(K key, int hash, int bitsConsumed) {
 * distributed under the License is distributed on an "AS IS" BASIS,
      int indexBit = indexBit(hash, bitsConsumed);
        @SuppressWarnings("unchecked")
        return new CompressedIndex<>(bitmap, newValues, newSize);
   */
   * Returns the value with the specified key, or {@code null} if it does not exist.
      return null;
  /**
      for (int i = 0; i < keys.length; i++) {
    }
  // @VisibleForTesting
    private static int indexBit(int hash, int bitsConsumed) {

  static final class CollisionLeaf<K,V> implements Node<K,V> {
        int newSize = size();
      return null;
 * Bagwell (2000). The rest of the implementation is ignorant of/ignores the
    @Override
        Node<K,V> node1, int hash1, Node<K,V> node2, int hash2, int bitsConsumed) {

            new Leaf<>(key, value), hash, this, thisHash, bitsConsumed);
      return size;
      }
        V[] newValues = Arrays.copyOf(values, keys.length + 1);
    }
    }
    @Override
    CollisionLeaf(K key1, V value1, K key2, V value2) {
    if (root == null) {
      int indexBit = indexBit(hash, bitsConsumed);
 *     http://www.apache.org/licenses/LICENSE-2.0
    @SuppressWarnings("unchecked")
        newKeys[keys.length] = key;
    }
      } else {
    private int indexOfKey(K key) {
      assert key1.hashCode() == key2.hashCode();
            new Leaf<>(key, value), hash, this, thisHash, bitsConsumed);
      }

}
          return i;
    }
        return CompressedIndex.combine(
      int uncompressedIndex = uncompressedIndex(hash, bitsConsumed);
    @Override
    }
        // Make node1 the smallest
  }
    public int size() {
 * you may not use this file except in compliance with the License.
      int keyIndex;
  static final class CompressedIndex<K,V> implements Node<K,V> {
    @Override
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.

    V get(K key, int hash, int bitsConsumed);
      } else if ((keyIndex = indexOfKey(key)) != -1) {
    private int compressedIndex(int indexBit) {
        newSize -= values[compressedIndex].size();
 *
    public int size() {
    private final V[] values;
 * Unless required by applicable law or agreed to in writing, software
            values,
      this.value = value;
    }
    final int bitmap;
        newSize += newValues[compressedIndex].size();
      for (Node<K, V> value : values) {

    }
    }
    // All keys must have same hash, but not have the same reference
        K[] newKeys = Arrays.copyOf(keys, keys.length);
      StringBuilder valuesSb = new StringBuilder();
    @Override
 * asymptotics are good, it is optimized for small sizes like less than 20;
        }
final class PersistentHashArrayMappedTrie {
   */
        // Insert

  }
    }

    @Override
    public String toString() {
            compressedIndex,
  }
 * A persistent (copy-on-write) hash tree/trie. Collisions are handled
        // Insert
      this.values = values;
 *
    Node<K,V> put(K key, V value, int hash, int bitsConsumed);
    }
      } else {
 * See the License for the specific language governing permissions and
        Node<K,V>[] values = (Node<K,V>[]) new Node<?,?>[] {node1, node2};
      return Integer.bitCount(bitmap & (indexBit - 1));
        Node<K,V>[] newValues = (Node<K,V>[]) new Node<?,?>[values.length + 1];
        if (keys[i] == key) {
    }
        valuesSb.append("(key=").append(keys[i]).append(" value=").append(values[i]).append(") ");
package io.grpc;

    public Node<K,V> put(K key, V value, int hash, int bitsConsumed) {
    if (root == null) {
    @Override
    }
  interface Node<K,V> {
  // @VisibleForTesting

    // @VisibleForTesting
        // Hash collision
        }
      return valuesSb.append(")").toString();
      int thisHash = this.key.hashCode();

        // Replace
      assert hash1 != hash2;
 * linearly. Delete is not supported, but replacement is. The implementation
    private final K[] keys;
        Node<K,V>[] newValues = Arrays.copyOf(values, values.length);
  static final class Leaf<K,V> implements Node<K,V> {
        V[] newValues = Arrays.copyOf(values, keys.length);

    }
    private final int size;
          node1 = node2;
        newKeys[keyIndex] = key;

      if (thisHash != hash) {
    public String toString() {
        // Insert
    return root.get(key, key.hashCode(), 0);
        return null;
            compressedIndex + 1,
  // @VisibleForTesting
      this.values = values;
    // Not actually annotated to avoid depending on guava


        // Yet another hash collision
        if (uncompressedIndex(hash1, bitsConsumed) > uncompressedIndex(hash2, bitsConsumed)) {
      this.size = size;

      }
      }

      int thisHash = keys[0].hashCode();
    }
  }
        return new Leaf<>(key, value);
    private final V value;
  /**
          .append(String.format("bitmap=%s ", Integer.toBinaryString(bitmap)));
        newValues[compressedIndex] = new Leaf<>(key, value);
      return values.length;
 * <p>Inspired by popcnt-based compression seen in Ideal Hash Trees, Phil
          node2 = nodeCopy;
    public String toString() {

    }
        K[] newKeys = Arrays.copyOf(keys, keys.length + 1);
      this.bitmap = bitmap;
    }
    public V get(K key, int hash, int bitsConsumed) {
    }
    private final K key;
 * Copyright 2017 The gRPC Authors
        @SuppressWarnings("unchecked")
        valuesSb.append(value).append(" ");
      } else {
    }
  static <K,V> V get(Node<K,V> root, K key) {
 *
 * "unbelievably large" would be 100.
        return new CollisionLeaf<>(newKeys, newValues);
      return new Leaf<>(key, value);
        newValues[compressedIndex] =

  private PersistentHashArrayMappedTrie() {}
        // Replace
    private static int uncompressedIndex(int hash, int bitsConsumed) {
      for (int i = 0; i < keys.length; i++) {
      return -1;
      }


      return values[compressedIndex].get(key, hash, bitsConsumed + BITS);

