package x9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class x extends v1.h {
    public static int q(int i7) {
        if (i7 < 0) {
            return i7;
        }
        if (i7 < 3) {
            return i7 + 1;
        }
        if (i7 < 1073741824) {
            return (int) ((i7 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static final void r(LinkedHashMap linkedHashMap, w9.f[] fVarArr) {
        for (w9.f fVar : fVarArr) {
            linkedHashMap.put(fVar.f10207a, fVar.f10208b);
        }
    }

    public static Map s(ArrayList arrayList) {
        u uVar = u.f10714a;
        int size = arrayList.size();
        if (size == 0) {
            return uVar;
        }
        if (size == 1) {
            w9.f fVar = (w9.f) arrayList.get(0);
            ka.i.e(fVar, "pair");
            Map mapSingletonMap = Collections.singletonMap(fVar.f10207a, fVar.f10208b);
            ka.i.d(mapSingletonMap, "singletonMap(...)");
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(q(arrayList.size()));
        int size2 = arrayList.size();
        int i7 = 0;
        while (i7 < size2) {
            Object obj = arrayList.get(i7);
            i7++;
            w9.f fVar2 = (w9.f) obj;
            linkedHashMap.put(fVar2.f10207a, fVar2.f10208b);
        }
        return linkedHashMap;
    }

    public static Map t(Map map) {
        ka.i.e(map, "<this>");
        int size = map.size();
        if (size == 0) {
            return u.f10714a;
        }
        if (size != 1) {
            return new LinkedHashMap(map);
        }
        ka.i.e(map, "<this>");
        Map.Entry entry = (Map.Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(entry.getKey(), entry.getValue());
        ka.i.d(mapSingletonMap, "with(...)");
        return mapSingletonMap;
    }
}
