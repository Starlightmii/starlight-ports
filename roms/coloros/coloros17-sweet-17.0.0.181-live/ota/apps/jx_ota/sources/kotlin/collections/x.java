package kotlin.collections;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x extends re.c {
    public static Map n0() {
        EmptyMap emptyMap = EmptyMap.INSTANCE;
        kotlin.jvm.internal.j.e(emptyMap, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return emptyMap;
    }

    public static int o0(int i9) {
        if (i9 < 0) {
            return i9;
        }
        if (i9 < 3) {
            return i9 + 1;
        }
        return i9 < 1073741824 ? (int) ((i9 / 0.75f) + 1.0f) : CborTagType.MAX_VALUE;
    }

    public static Map p0(Pair pair) {
        kotlin.jvm.internal.j.g(pair, "pair");
        Map mapSingletonMap = Collections.singletonMap(pair.getFirst(), pair.getSecond());
        kotlin.jvm.internal.j.f(mapSingletonMap, "singletonMap(...)");
        return mapSingletonMap;
    }

    public static Map q0(Pair... pairArr) {
        if (pairArr.length <= 0) {
            return n0();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0(pairArr.length));
        s0(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static LinkedHashMap r0(Pair... pairArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0(pairArr.length));
        s0(linkedHashMap, pairArr);
        return linkedHashMap;
    }

    public static final void s0(LinkedHashMap linkedHashMap, Pair[] pairArr) {
        for (Pair pair : pairArr) {
            linkedHashMap.put(pair.component1(), pair.component2());
        }
    }

    public static Map t0(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return n0();
        }
        if (size == 1) {
            return p0((Pair) arrayList.get(0));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(o0(arrayList.size()));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            linkedHashMap.put(pair.component1(), pair.component2());
        }
        return linkedHashMap;
    }

    public static Map u0(Map map) {
        kotlin.jvm.internal.j.g(map, "<this>");
        int size = map.size();
        if (size == 0) {
            return n0();
        }
        if (size != 1) {
            return v0(map);
        }
        kotlin.jvm.internal.j.g(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        kotlin.jvm.internal.j.f(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }

    public static LinkedHashMap v0(Map map) {
        kotlin.jvm.internal.j.g(map, "<this>");
        return new LinkedHashMap(map);
    }
}
