package com.google.common.collect;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class LinkedListMultimap<K, V> extends b0 implements y4, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public transient Node f6221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient Node f6222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient Map f6223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient int f6224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public transient int f6225j;

    public static final class Node<K, V> extends AbstractMap.SimpleEntry<K, V> {
        Node<K, V> next;
        Node<K, V> nextSibling;
        Node<K, V> previous;
        Node<K, V> previousSibling;

        public Node(K k3, V v5) {
            super(k3, v5);
        }
    }

    public LinkedListMultimap() {
        this(12);
    }

    public static void access$300(LinkedListMultimap linkedListMultimap, Node node) {
        linkedListMultimap.getClass();
        Node<K, V> node2 = node.previous;
        if (node2 != null) {
            node2.next = node.next;
        } else {
            linkedListMultimap.f6221f = node.next;
        }
        Node<K, V> node3 = node.next;
        if (node3 != null) {
            node3.previous = node2;
        } else {
            linkedListMultimap.f6222g = node2;
        }
        if (node.previousSibling == null && node.nextSibling == null) {
            v4 v4Var = (v4) linkedListMultimap.f6223h.remove(node.getKey());
            Objects.requireNonNull(v4Var);
            v4Var.c = 0;
            linkedListMultimap.f6225j++;
        } else {
            v4 v4Var2 = (v4) linkedListMultimap.f6223h.get(node.getKey());
            Objects.requireNonNull(v4Var2);
            v4Var2.c--;
            Node<K, V> node4 = node.previousSibling;
            if (node4 == null) {
                Node<K, V> node5 = node.nextSibling;
                Objects.requireNonNull(node5);
                v4Var2.f6509a = node5;
            } else {
                node4.nextSibling = node.nextSibling;
            }
            Node<K, V> node6 = node.nextSibling;
            if (node6 == null) {
                Node<K, V> node7 = node.previousSibling;
                Objects.requireNonNull(node7);
                v4Var2.f6510b = node7;
            } else {
                node6.previousSibling = node.previousSibling;
            }
        }
        linkedListMultimap.f6224i--;
    }

    public static void access$400(LinkedListMultimap linkedListMultimap, Object obj) {
        linkedListMultimap.getClass();
        u6.s(new x4(linkedListMultimap, obj));
    }

    public static <K, V> LinkedListMultimap<K, V> create() {
        return new LinkedListMultimap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f6223h = CompactLinkedHashMap.create();
        int i9 = objectInputStream.readInt();
        for (int i10 = 0; i10 < i9; i10++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    public final Node a(Object obj, Object obj2, Node node) {
        Node<K, V> node2 = new Node<>(obj, obj2);
        if (this.f6221f == null) {
            this.f6222g = node2;
            this.f6221f = node2;
            this.f6223h.put(obj, new v4(node2));
            this.f6225j++;
        } else if (node == null) {
            Node node3 = this.f6222g;
            Objects.requireNonNull(node3);
            node3.next = node2;
            node2.previous = this.f6222g;
            this.f6222g = node2;
            v4 v4Var = (v4) this.f6223h.get(obj);
            if (v4Var == null) {
                this.f6223h.put(obj, new v4(node2));
                this.f6225j++;
            } else {
                v4Var.c++;
                Node<K, V> node4 = v4Var.f6510b;
                node4.nextSibling = node2;
                node2.previousSibling = node4;
                v4Var.f6510b = node2;
            }
        } else {
            v4 v4Var2 = (v4) this.f6223h.get(obj);
            Objects.requireNonNull(v4Var2);
            v4Var2.c++;
            node2.previous = node.previous;
            node2.previousSibling = node.previousSibling;
            node2.next = node;
            node2.nextSibling = node;
            Node<K, V> node5 = node.previousSibling;
            if (node5 == null) {
                v4Var2.f6509a = node2;
            } else {
                node5.nextSibling = node2;
            }
            Node<K, V> node6 = node.previous;
            if (node6 == null) {
                this.f6221f = node2;
            } else {
                node6.next = node2;
            }
            node.previous = node2;
            node.previousSibling = node2;
        }
        this.f6224i++;
        return node2;
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.t6
    public void clear() {
        this.f6221f = null;
        this.f6222g = null;
        this.f6223h.clear();
        this.f6224i = 0;
        this.f6225j++;
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.t6
    public boolean containsKey(Object obj) {
        return this.f6223h.containsKey(obj);
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.b0
    public Map<K, Collection<V>> createAsMap() {
        return new g8(this);
    }

    @Override // com.google.common.collect.b0
    public Set<K> createKeySet() {
        return new a8(this, 1);
    }

    @Override // com.google.common.collect.b0
    public a7 createKeys() {
        return new w6(this);
    }

    @Override // com.google.common.collect.b0
    public Iterator<Map.Entry<K, V>> entryIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public boolean isEmpty() {
        return this.f6221f == null;
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ a7 keys() {
        return super.keys();
    }

    @Override // com.google.common.collect.t6
    public boolean put(K k3, V v5) {
        a(k3, v5, null);
        return true;
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ boolean putAll(t6 t6Var) {
        return super.putAll(t6Var);
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    @Override // com.google.common.collect.t6
    public int size() {
        return this.f6224i;
    }

    @Override // com.google.common.collect.b0
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public LinkedListMultimap(int i9) {
        this.f6223h = CompactHashMap.createWithExpectedSize(i9);
    }

    public static <K, V> LinkedListMultimap<K, V> create(int i9) {
        return new LinkedListMultimap<>(i9);
    }

    public List<Map.Entry<K, V>> createEntries() {
        return new s4(this, 0);
    }

    @Override // com.google.common.collect.b0
    public List<V> createValues() {
        return new s4(this, 1);
    }

    @Override // com.google.common.collect.t6
    public List<Map.Entry<K, V>> entries() {
        Collection collectionCreateEntries = this.f6276a;
        if (collectionCreateEntries == null) {
            collectionCreateEntries = createEntries();
            this.f6276a = collectionCreateEntries;
        }
        return (List) collectionCreateEntries;
    }

    @Override // com.google.common.collect.t6
    public List<V> get(K k3) {
        return new r4(this, k3);
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public /* bridge */ /* synthetic */ boolean putAll(Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    @Override // com.google.common.collect.t6
    public List<V> removeAll(Object obj) {
        List<V> listUnmodifiableList = Collections.unmodifiableList(u6.L(new x4(this, obj)));
        u6.s(new x4(this, obj));
        return listUnmodifiableList;
    }

    @Override // com.google.common.collect.t6
    public List<V> replaceValues(K k3, Iterable<? extends V> iterable) {
        List<V> listUnmodifiableList = Collections.unmodifiableList(u6.L(new x4(this, k3)));
        x4 x4Var = new x4(this, k3);
        Iterator<? extends V> it = iterable.iterator();
        while (x4Var.hasNext() && it.hasNext()) {
            x4Var.next();
            x4Var.set(it.next());
        }
        while (x4Var.hasNext()) {
            x4Var.next();
            x4Var.remove();
        }
        while (it.hasNext()) {
            x4Var.add(it.next());
        }
        return listUnmodifiableList;
    }

    @Override // com.google.common.collect.b0, com.google.common.collect.t6
    public List<V> values() {
        return (List) super.values();
    }

    public static <K, V> LinkedListMultimap<K, V> create(t6 t6Var) {
        LinkedListMultimap<K, V> linkedListMultimap = new LinkedListMultimap<>(t6Var.keySet().size());
        linkedListMultimap.putAll(t6Var);
        return linkedListMultimap;
    }
}
