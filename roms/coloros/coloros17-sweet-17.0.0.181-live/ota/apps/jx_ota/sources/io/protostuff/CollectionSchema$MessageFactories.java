package io.protostuff;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Stack;
import java.util.TreeSet;
import java.util.Vector;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Collection' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CollectionSchema$MessageFactories implements e {
    public static final CollectionSchema$MessageFactories ArrayBlockingQueue;
    public static final CollectionSchema$MessageFactories ArrayDeque;
    public static final CollectionSchema$MessageFactories ArrayList;
    public static final CollectionSchema$MessageFactories BlockingDeque;
    public static final CollectionSchema$MessageFactories BlockingQueue;
    public static final CollectionSchema$MessageFactories Collection;
    public static final CollectionSchema$MessageFactories ConcurrentLinkedDeque;
    public static final CollectionSchema$MessageFactories ConcurrentLinkedQueue;
    public static final CollectionSchema$MessageFactories ConcurrentSkipListSet;
    public static final CollectionSchema$MessageFactories CopyOnWriteArrayList;
    public static final CollectionSchema$MessageFactories CopyOnWriteArraySet;
    public static final CollectionSchema$MessageFactories Deque;
    public static final CollectionSchema$MessageFactories HashSet;
    public static final CollectionSchema$MessageFactories LinkedBlockingDeque;
    public static final CollectionSchema$MessageFactories LinkedBlockingQueue;
    public static final CollectionSchema$MessageFactories LinkedHashSet;
    public static final CollectionSchema$MessageFactories LinkedList;
    public static final CollectionSchema$MessageFactories List;
    public static final CollectionSchema$MessageFactories NavigableSet;
    public static final CollectionSchema$MessageFactories PriorityBlockingQueue;
    public static final CollectionSchema$MessageFactories PriorityQueue;
    public static final CollectionSchema$MessageFactories Queue;
    public static final CollectionSchema$MessageFactories Set;
    public static final CollectionSchema$MessageFactories SortedSet;
    public static final CollectionSchema$MessageFactories Stack;
    public static final CollectionSchema$MessageFactories TreeSet;
    public static final CollectionSchema$MessageFactories Vector;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ CollectionSchema$MessageFactories[] f9983a;
    public final Class<?> typeClass;

    static {
        Class<ArrayList> cls = ArrayList.class;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories = new CollectionSchema$MessageFactories("Collection", 0, cls) { // from class: io.protostuff.CollectionSchema$MessageFactories.1
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new ArrayList();
            }
        };
        Collection = collectionSchema$MessageFactories;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories2 = new CollectionSchema$MessageFactories("List", 1, cls) { // from class: io.protostuff.CollectionSchema$MessageFactories.2
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new ArrayList();
            }
        };
        List = collectionSchema$MessageFactories2;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories3 = new CollectionSchema$MessageFactories("ArrayList", 2, cls) { // from class: io.protostuff.CollectionSchema$MessageFactories.3
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new ArrayList();
            }
        };
        ArrayList = collectionSchema$MessageFactories3;
        Class<LinkedList> cls2 = LinkedList.class;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories4 = new CollectionSchema$MessageFactories("LinkedList", 3, cls2) { // from class: io.protostuff.CollectionSchema$MessageFactories.4
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new LinkedList();
            }
        };
        LinkedList = collectionSchema$MessageFactories4;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories5 = new CollectionSchema$MessageFactories("CopyOnWriteArrayList", 4, CopyOnWriteArrayList.class) { // from class: io.protostuff.CollectionSchema$MessageFactories.5
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new CopyOnWriteArrayList();
            }
        };
        CopyOnWriteArrayList = collectionSchema$MessageFactories5;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories6 = new CollectionSchema$MessageFactories("Stack", 5, Stack.class) { // from class: io.protostuff.CollectionSchema$MessageFactories.6
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new Stack();
            }
        };
        Stack = collectionSchema$MessageFactories6;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories7 = new CollectionSchema$MessageFactories("Vector", 6, Vector.class) { // from class: io.protostuff.CollectionSchema$MessageFactories.7
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new Vector();
            }
        };
        Vector = collectionSchema$MessageFactories7;
        Class<HashSet> cls3 = HashSet.class;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories8 = new CollectionSchema$MessageFactories("Set", 7, cls3) { // from class: io.protostuff.CollectionSchema$MessageFactories.8
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new HashSet();
            }
        };
        Set = collectionSchema$MessageFactories8;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories9 = new CollectionSchema$MessageFactories("HashSet", 8, cls3) { // from class: io.protostuff.CollectionSchema$MessageFactories.9
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new HashSet();
            }
        };
        HashSet = collectionSchema$MessageFactories9;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories10 = new CollectionSchema$MessageFactories("LinkedHashSet", 9, LinkedHashSet.class) { // from class: io.protostuff.CollectionSchema$MessageFactories.10
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new LinkedHashSet();
            }
        };
        LinkedHashSet = collectionSchema$MessageFactories10;
        Class<TreeSet> cls4 = TreeSet.class;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories11 = new CollectionSchema$MessageFactories("SortedSet", 10, cls4) { // from class: io.protostuff.CollectionSchema$MessageFactories.11
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new TreeSet();
            }
        };
        SortedSet = collectionSchema$MessageFactories11;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories12 = new CollectionSchema$MessageFactories("NavigableSet", 11, cls4) { // from class: io.protostuff.CollectionSchema$MessageFactories.12
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new TreeSet();
            }
        };
        NavigableSet = collectionSchema$MessageFactories12;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories13 = new CollectionSchema$MessageFactories("TreeSet", 12, cls4) { // from class: io.protostuff.CollectionSchema$MessageFactories.13
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new TreeSet();
            }
        };
        TreeSet = collectionSchema$MessageFactories13;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories14 = new CollectionSchema$MessageFactories("ConcurrentSkipListSet", 13, ConcurrentSkipListSet.class) { // from class: io.protostuff.CollectionSchema$MessageFactories.14
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new ConcurrentSkipListSet();
            }
        };
        ConcurrentSkipListSet = collectionSchema$MessageFactories14;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories15 = new CollectionSchema$MessageFactories("CopyOnWriteArraySet", 14, CopyOnWriteArraySet.class) { // from class: io.protostuff.CollectionSchema$MessageFactories.15
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new CopyOnWriteArraySet();
            }
        };
        CopyOnWriteArraySet = collectionSchema$MessageFactories15;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories16 = new CollectionSchema$MessageFactories("Queue", 15, cls2) { // from class: io.protostuff.CollectionSchema$MessageFactories.16
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new LinkedList();
            }
        };
        Queue = collectionSchema$MessageFactories16;
        Class<LinkedBlockingQueue> cls5 = LinkedBlockingQueue.class;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories17 = new CollectionSchema$MessageFactories("BlockingQueue", 16, cls5) { // from class: io.protostuff.CollectionSchema$MessageFactories.17
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new LinkedBlockingQueue();
            }
        };
        BlockingQueue = collectionSchema$MessageFactories17;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories18 = new CollectionSchema$MessageFactories("LinkedBlockingQueue", 17, cls5) { // from class: io.protostuff.CollectionSchema$MessageFactories.18
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new LinkedBlockingQueue();
            }
        };
        LinkedBlockingQueue = collectionSchema$MessageFactories18;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories19 = new CollectionSchema$MessageFactories("Deque", 18, cls2) { // from class: io.protostuff.CollectionSchema$MessageFactories.19
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new LinkedList();
            }
        };
        Deque = collectionSchema$MessageFactories19;
        Class<LinkedBlockingDeque> cls6 = LinkedBlockingDeque.class;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories20 = new CollectionSchema$MessageFactories("BlockingDeque", 19, cls6) { // from class: io.protostuff.CollectionSchema$MessageFactories.20
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new LinkedBlockingDeque();
            }
        };
        BlockingDeque = collectionSchema$MessageFactories20;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories21 = new CollectionSchema$MessageFactories("LinkedBlockingDeque", 20, cls6) { // from class: io.protostuff.CollectionSchema$MessageFactories.21
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new LinkedBlockingDeque();
            }
        };
        LinkedBlockingDeque = collectionSchema$MessageFactories21;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories22 = new CollectionSchema$MessageFactories("ArrayBlockingQueue", 21, ArrayBlockingQueue.class) { // from class: io.protostuff.CollectionSchema$MessageFactories.22
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new ArrayBlockingQueue(10);
            }
        };
        ArrayBlockingQueue = collectionSchema$MessageFactories22;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories23 = new CollectionSchema$MessageFactories("ArrayDeque", 22, ArrayDeque.class) { // from class: io.protostuff.CollectionSchema$MessageFactories.23
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new ArrayDeque();
            }
        };
        ArrayDeque = collectionSchema$MessageFactories23;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories24 = new CollectionSchema$MessageFactories("ConcurrentLinkedQueue", 23, ConcurrentLinkedQueue.class) { // from class: io.protostuff.CollectionSchema$MessageFactories.24
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new ConcurrentLinkedQueue();
            }
        };
        ConcurrentLinkedQueue = collectionSchema$MessageFactories24;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories25 = new CollectionSchema$MessageFactories("ConcurrentLinkedDeque", 24, ConcurrentLinkedDeque.class) { // from class: io.protostuff.CollectionSchema$MessageFactories.25
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new ConcurrentLinkedDeque();
            }
        };
        ConcurrentLinkedDeque = collectionSchema$MessageFactories25;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories26 = new CollectionSchema$MessageFactories("PriorityBlockingQueue", 25, PriorityBlockingQueue.class) { // from class: io.protostuff.CollectionSchema$MessageFactories.26
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new PriorityBlockingQueue();
            }
        };
        PriorityBlockingQueue = collectionSchema$MessageFactories26;
        CollectionSchema$MessageFactories collectionSchema$MessageFactories27 = new CollectionSchema$MessageFactories("PriorityQueue", 26, PriorityQueue.class) { // from class: io.protostuff.CollectionSchema$MessageFactories.27
            @Override // io.protostuff.CollectionSchema$MessageFactories, io.protostuff.e
            public <V> Collection<V> newMessage() {
                return new PriorityQueue();
            }
        };
        PriorityQueue = collectionSchema$MessageFactories27;
        f9983a = new CollectionSchema$MessageFactories[]{collectionSchema$MessageFactories, collectionSchema$MessageFactories2, collectionSchema$MessageFactories3, collectionSchema$MessageFactories4, collectionSchema$MessageFactories5, collectionSchema$MessageFactories6, collectionSchema$MessageFactories7, collectionSchema$MessageFactories8, collectionSchema$MessageFactories9, collectionSchema$MessageFactories10, collectionSchema$MessageFactories11, collectionSchema$MessageFactories12, collectionSchema$MessageFactories13, collectionSchema$MessageFactories14, collectionSchema$MessageFactories15, collectionSchema$MessageFactories16, collectionSchema$MessageFactories17, collectionSchema$MessageFactories18, collectionSchema$MessageFactories19, collectionSchema$MessageFactories20, collectionSchema$MessageFactories21, collectionSchema$MessageFactories22, collectionSchema$MessageFactories23, collectionSchema$MessageFactories24, collectionSchema$MessageFactories25, collectionSchema$MessageFactories26, collectionSchema$MessageFactories27};
    }

    public CollectionSchema$MessageFactories(String str, int i9, Class cls, d dVar) {
        super(str, i9);
        this.typeClass = cls;
    }

    public static boolean accept(String str) {
        return f.f9996b.contains(str);
    }

    public static CollectionSchema$MessageFactories getFactory(Class<? extends Collection<?>> cls) {
        if (cls.getName().startsWith("java.util")) {
            return valueOf(cls.getSimpleName());
        }
        return null;
    }

    public static CollectionSchema$MessageFactories valueOf(String str) {
        return (CollectionSchema$MessageFactories) Enum.valueOf(CollectionSchema$MessageFactories.class, str);
    }

    public static CollectionSchema$MessageFactories[] values() {
        return (CollectionSchema$MessageFactories[]) f9983a.clone();
    }

    @Override // io.protostuff.e
    public abstract /* synthetic */ Collection newMessage();

    public Class<?> typeClass() {
        return this.typeClass;
    }

    public static CollectionSchema$MessageFactories getFactory(String str) {
        return valueOf(str);
    }
}
