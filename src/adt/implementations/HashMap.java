package adt.implementations;

import adt.interfaces.Collection;
import adt.interfaces.Map;
import utils.Array;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class HashMap<K, V> implements Map<K, V> {
    // Entry of the map
    private class MapEntry implements Entry<K, V> {
        private final K key;
        private V value;
        // the distance from the ideal index of the array
        private int distance;

        private MapEntry(K key, V value, int distance) {
            this.key = key;
            this.value = value;
            this.distance = distance;
        }

        @Override
        public K key() {
            return key;
        }

        @Override
        public V value() {
            return value;
        }

        // replace value and return old value
        @Override
        public V set(V value) {
            var oldValue = this.value;
            this.value = value;
            return oldValue;
        }

        @Override
        public String toString() {
            return format();
        }
    }

    private static final double GROW_CONDITION = 0.75;

    private Array<MapEntry> entries;
    private int count; // entry count

    // used to mark a removed entry
    private final MapEntry tombstone = new MapEntry(null, null, 0);

    public HashMap() {
        this(DEFAULT_SIZE);
    }

    public HashMap(int size) {
        entries = new Array<>(size);
    }

    // switch to a larger array if needed
    private void grow() {
        if (count + 1 > entries.size * GROW_CONDITION) {
            var oldEntries = entries;

            count = 0;

            // creates a new array with a larger size
            entries = new Array<>(Collection.calculateGrowth(entries.size, GROW_FACTOR));

            for (var entry : oldEntries) {
                // insert all entries from old array
                if (entry != null) insert(entry.key, entry.value);
            }
        }
    }

    // calculate the index calculated from key hashing
    private int getHashIndex(K key) {
        return key == null ? 0 : Math.floorMod(key.hashCode(), entries.size);
    }

    // get the index of the entry with the specified key, null if the entry doesn't exist
    private Integer getIndex(K key) {
        if (isEmpty()) return null;

        int hash = getHashIndex(key);

        // loop from the index calculated from hash until a null
        for (int offset = 0; offset < entries.size; offset++) {
            int index = (hash + offset) % entries.size;
            var entry = entries.get(index);

            if (entry == null) break;
            if (entry != tombstone && Objects.equals(entry.key, key)) return index;
        }

        return null;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public void clear() {
        entries.clear();
        count = 0;
    }

    @Override
    public boolean has(K key) {
        return getIndex(key) != null;
    }

    @Override
    public V insert(K key, V value) {
        var index = getIndex(key);

        // key does not exist
        if (index == null) {
            grow(); // grow if needed

            index = getHashIndex(key);

            var newEntry = new MapEntry(key, value, 0);

            while (true) {
                var entry = entries.get(index);

                // empty entry slot found
                if (entry == null || entry == tombstone) break;

                // replace current entry with new entry since it has less distance, then continue as if inserting old entry
                if (newEntry.distance > entry.distance) newEntry = entries.set(index, newEntry);

                newEntry.distance++;
                index++;
                index %= entries.size;
            }

            entries.set(index, newEntry);
            count++;

            return null;
        } else return entries.get(index).set(value); // replace value
    }

    @Override
    public V remove(K key) {
        var index = getIndex(key);
        if (index == null) return null;
        count--;
        return entries.set(index, tombstone).value; // replace with tombstone and return old entry's value
    }

    @Override
    public Entry<K, V> entry(K key) {
        var index = getIndex(key);
        return index == null ? null : entries.get(index);
    }

    @Override
    public Iterator<Entry<K, V>> iterator() {
        return new Iterator<>() {
            private int index;

            @Override
            public boolean hasNext() {
                while (index < entries.size) {
                    // if entry is not null or tombstone
                    if (entries.get(index) != null && entries.get(index) != tombstone) return true;
                    index++;
                }

                return false;
            }

            @Override
            public Entry<K, V> next() {
                if (!hasNext()) throw new NoSuchElementException();
                return entries.get(index++);
            }
        };
    }

    @Override
    public String toString() {
        return format();
    }
}
