package com.oplus.systemui.plugins.r8;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public class Kf {
    public final int a;
    public final Wg b;
    public final C0730z8 c;
    public int d;
    public int e;
    public int f;

    public Kf(int i) {
        this.a = i;
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.b = new Wg(11);
        this.c = new C0730z8(12);
    }

    public final Object a(Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        synchronized (this.c) {
            Wg wg = this.b;
            wg.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            Object obj = ((LinkedHashMap) wg.c).get(key);
            if (obj != null) {
                this.e++;
                return obj;
            }
            this.f++;
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }
    }

    public final Object b(Object key, Object value) {
        Object oldValue;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this.c) {
            try {
                int i = this.d;
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                this.d = i + 1;
                Wg wg = this.b;
                wg.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                oldValue = ((LinkedHashMap) wg.c).put(key, value);
                if (oldValue != null) {
                    int i2 = this.d;
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(oldValue, "value");
                    this.d = i2 - 1;
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (oldValue != null) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        }
        c(this.a);
        return oldValue;
    }

    public final void c(int i) {
        Object key;
        Object oldValue;
        while (true) {
            synchronized (this.c) {
                try {
                    if (this.d < 0 || (((LinkedHashMap) this.b.c).isEmpty() && this.d != 0)) {
                        break;
                    }
                    if (this.d > i && !((LinkedHashMap) this.b.c).isEmpty()) {
                        Set setEntrySet = ((LinkedHashMap) this.b.c).entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet, "map.entries");
                        Intrinsics.checkNotNullParameter(setEntrySet, "<this>");
                        Object next = null;
                        if (setEntrySet instanceof List) {
                            List list = (List) setEntrySet;
                            if (!list.isEmpty()) {
                                next = list.get(0);
                            }
                        } else {
                            Iterator it = setEntrySet.iterator();
                            if (it.hasNext()) {
                                next = it.next();
                            }
                        }
                        Map.Entry entry = (Map.Entry) next;
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        oldValue = entry.getValue();
                        Wg wg = this.b;
                        wg.getClass();
                        Intrinsics.checkNotNullParameter(key, "key");
                        ((LinkedHashMap) wg.c).remove(key);
                        int i2 = this.d;
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(oldValue, "value");
                        this.d = i2 - 1;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(oldValue, "oldValue");
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public final String toString() {
        String str;
        synchronized (this.c) {
            try {
                int i = this.e;
                int i2 = this.f + i;
                str = "LruCache[maxSize=" + this.a + ",hits=" + this.e + ",misses=" + this.f + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
