package io.protostuff;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Map' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MapSchema$MessageFactories implements l {
    public static final MapSchema$MessageFactories ConcurrentHashMap;
    public static final MapSchema$MessageFactories ConcurrentMap;
    public static final MapSchema$MessageFactories ConcurrentNavigableMap;
    public static final MapSchema$MessageFactories ConcurrentSkipListMap;
    public static final MapSchema$MessageFactories HashMap;
    public static final MapSchema$MessageFactories Hashtable;
    public static final MapSchema$MessageFactories IdentityHashMap;
    public static final MapSchema$MessageFactories LinkedHashMap;
    public static final MapSchema$MessageFactories Map;
    public static final MapSchema$MessageFactories NavigableMap;
    public static final MapSchema$MessageFactories Properties;
    public static final MapSchema$MessageFactories SortedMap;
    public static final MapSchema$MessageFactories TreeMap;
    public static final MapSchema$MessageFactories WeakHashMap;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ MapSchema$MessageFactories[] f9984a;
    public final Class<?> typeClass;

    static {
        Class<HashMap> cls = HashMap.class;
        MapSchema$MessageFactories mapSchema$MessageFactories = new MapSchema$MessageFactories("Map", 0, cls) { // from class: io.protostuff.MapSchema$MessageFactories.1
            @Override // io.protostuff.MapSchema$MessageFactories, io.protostuff.l
            public <K, V> Map<K, V> newMessage() {
                return new HashMap();
            }
        };
        Map = mapSchema$MessageFactories;
        Class<TreeMap> cls2 = TreeMap.class;
        MapSchema$MessageFactories mapSchema$MessageFactories2 = new MapSchema$MessageFactories("SortedMap", 1, cls2) { // from class: io.protostuff.MapSchema$MessageFactories.2
            @Override // io.protostuff.MapSchema$MessageFactories, io.protostuff.l
            public <K, V> Map<K, V> newMessage() {
                return new TreeMap();
            }
        };
        SortedMap = mapSchema$MessageFactories2;
        MapSchema$MessageFactories mapSchema$MessageFactories3 = new MapSchema$MessageFactories("NavigableMap", 2, cls2) { // from class: io.protostuff.MapSchema$MessageFactories.3
            @Override // io.protostuff.MapSchema$MessageFactories, io.protostuff.l
            public <K, V> Map<K, V> newMessage() {
                return new TreeMap();
            }
        };
        NavigableMap = mapSchema$MessageFactories3;
        MapSchema$MessageFactories mapSchema$MessageFactories4 = new MapSchema$MessageFactories("HashMap", 3, cls) { // from class: io.protostuff.MapSchema$MessageFactories.4
            @Override // io.protostuff.MapSchema$MessageFactories, io.protostuff.l
            public <K, V> Map<K, V> newMessage() {
                return new HashMap();
            }
        };
        HashMap = mapSchema$MessageFactories4;
        MapSchema$MessageFactories mapSchema$MessageFactories5 = new MapSchema$MessageFactories("LinkedHashMap", 4, LinkedHashMap.class) { // from class: io.protostuff.MapSchema$MessageFactories.5
            @Override // io.protostuff.MapSchema$MessageFactories, io.protostuff.l
            public <K, V> Map<K, V> newMessage() {
                return new LinkedHashMap();
            }
        };
        LinkedHashMap = mapSchema$MessageFactories5;
        MapSchema$MessageFactories mapSchema$MessageFactories6 = new MapSchema$MessageFactories("TreeMap", 5, cls2) { // from class: io.protostuff.MapSchema$MessageFactories.6
            @Override // io.protostuff.MapSchema$MessageFactories, io.protostuff.l
            public <K, V> Map<K, V> newMessage() {
                return new TreeMap();
            }
        };
        TreeMap = mapSchema$MessageFactories6;
        MapSchema$MessageFactories mapSchema$MessageFactories7 = new MapSchema$MessageFactories("WeakHashMap", 6, WeakHashMap.class) { // from class: io.protostuff.MapSchema$MessageFactories.7
            @Override // io.protostuff.MapSchema$MessageFactories, io.protostuff.l
            public <K, V> Map<K, V> newMessage() {
                return new WeakHashMap();
            }
        };
        WeakHashMap = mapSchema$MessageFactories7;
        MapSchema$MessageFactories mapSchema$MessageFactories8 = new MapSchema$MessageFactories("IdentityHashMap", 7, IdentityHashMap.class) { // from class: io.protostuff.MapSchema$MessageFactories.8
            @Override // io.protostuff.MapSchema$MessageFactories, io.protostuff.l
            public <K, V> Map<K, V> newMessage() {
                return new IdentityHashMap();
            }
        };
        IdentityHashMap = mapSchema$MessageFactories8;
        MapSchema$MessageFactories mapSchema$MessageFactories9 = new MapSchema$MessageFactories("Hashtable", 8, Hashtable.class) { // from class: io.protostuff.MapSchema$MessageFactories.9
            @Override // io.protostuff.MapSchema$MessageFactories, io.protostuff.l
            public <K, V> Map<K, V> newMessage() {
                return new Hashtable();
            }
        };
        Hashtable = mapSchema$MessageFactories9;
        Class<ConcurrentHashMap> cls3 = ConcurrentHashMap.class;
        MapSchema$MessageFactories mapSchema$MessageFactories10 = new MapSchema$MessageFactories("ConcurrentMap", 9, cls3) { // from class: io.protostuff.MapSchema$MessageFactories.10
            @Override // io.protostuff.MapSchema$MessageFactories, io.protostuff.l
            public <K, V> Map<K, V> newMessage() {
                return new ConcurrentHashMap();
            }
        };
        ConcurrentMap = mapSchema$MessageFactories10;
        MapSchema$MessageFactories mapSchema$MessageFactories11 = new MapSchema$MessageFactories("ConcurrentHashMap", 10, cls3) { // from class: io.protostuff.MapSchema$MessageFactories.11
            @Override // io.protostuff.MapSchema$MessageFactories, io.protostuff.l
            public <K, V> Map<K, V> newMessage() {
                return new ConcurrentHashMap();
            }
        };
        ConcurrentHashMap = mapSchema$MessageFactories11;
        Class<ConcurrentSkipListMap> cls4 = ConcurrentSkipListMap.class;
        MapSchema$MessageFactories mapSchema$MessageFactories12 = new MapSchema$MessageFactories("ConcurrentNavigableMap", 11, cls4) { // from class: io.protostuff.MapSchema$MessageFactories.12
            @Override // io.protostuff.MapSchema$MessageFactories, io.protostuff.l
            public <K, V> Map<K, V> newMessage() {
                return new ConcurrentSkipListMap();
            }
        };
        ConcurrentNavigableMap = mapSchema$MessageFactories12;
        MapSchema$MessageFactories mapSchema$MessageFactories13 = new MapSchema$MessageFactories("ConcurrentSkipListMap", 12, cls4) { // from class: io.protostuff.MapSchema$MessageFactories.13
            @Override // io.protostuff.MapSchema$MessageFactories, io.protostuff.l
            public <K, V> Map<K, V> newMessage() {
                return new ConcurrentSkipListMap();
            }
        };
        ConcurrentSkipListMap = mapSchema$MessageFactories13;
        MapSchema$MessageFactories mapSchema$MessageFactories14 = new MapSchema$MessageFactories("Properties", 13, Properties.class) { // from class: io.protostuff.MapSchema$MessageFactories.14
            @Override // io.protostuff.MapSchema$MessageFactories, io.protostuff.l
            public <K, V> Map<K, V> newMessage() {
                return new Properties();
            }
        };
        Properties = mapSchema$MessageFactories14;
        f9984a = new MapSchema$MessageFactories[]{mapSchema$MessageFactories, mapSchema$MessageFactories2, mapSchema$MessageFactories3, mapSchema$MessageFactories4, mapSchema$MessageFactories5, mapSchema$MessageFactories6, mapSchema$MessageFactories7, mapSchema$MessageFactories8, mapSchema$MessageFactories9, mapSchema$MessageFactories10, mapSchema$MessageFactories11, mapSchema$MessageFactories12, mapSchema$MessageFactories13, mapSchema$MessageFactories14};
    }

    public MapSchema$MessageFactories(String str, int i9, Class cls, i iVar) {
        super(str, i9);
        this.typeClass = cls;
    }

    public static boolean accept(String str) {
        return m.c.contains(str);
    }

    public static MapSchema$MessageFactories getFactory(Class<? extends Map<?, ?>> cls) {
        if (cls.getName().startsWith("java.util")) {
            return valueOf(cls.getSimpleName());
        }
        return null;
    }

    public static MapSchema$MessageFactories valueOf(String str) {
        return (MapSchema$MessageFactories) Enum.valueOf(MapSchema$MessageFactories.class, str);
    }

    public static MapSchema$MessageFactories[] values() {
        return (MapSchema$MessageFactories[]) f9984a.clone();
    }

    @Override // io.protostuff.l
    public abstract /* synthetic */ Map newMessage();

    public Class<?> typeClass() {
        return this.typeClass;
    }

    public static MapSchema$MessageFactories getFactory(String str) {
        return valueOf(str);
    }
}
