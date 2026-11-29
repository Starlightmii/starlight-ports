package com.oplus.drs.core.db.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.core.view.h f7424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0.d f7425b;
    public final w9.a c;
    public final j8.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f7426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConcurrentHashMap f7427f;

    public i(androidx.core.view.h hVar, a0.d dVar, w9.a aVar, j8.c cVar) {
        final boolean z10 = true;
        final int i9 = 16;
        final float f3 = 0.75f;
        this.f7426e = new LinkedHashMap<String, h9.d>(i9, f3, z10) { // from class: com.oplus.drs.core.db.service.ConfigRepository$1
            @Override // java.util.LinkedHashMap
            public boolean removeEldestEntry(Map.Entry<String, h9.d> entry) {
                return size() > 100;
            }
        };
        new ConcurrentHashMap();
        this.f7427f = new ConcurrentHashMap();
        this.f7424a = hVar;
        this.f7425b = dVar;
        this.c = aVar;
        this.d = cVar;
    }

    public static String a(String str, String str2, String str3) {
        return str + "_" + str2 + "_" + str3;
    }

    public static Object h(Callable callable) {
        try {
            return r8.e.b().submit(callable).get();
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object i(Callable callable) throws ConfigPersistException {
        try {
            return r8.e.i(callable).get();
        } catch (Exception e3) {
            throw new ConfigPersistException("config persist failed", e3);
        }
    }

    public final h9.a b(String str, String str2) {
        String str3;
        if (str == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f7427f;
        if (str2 == null || str2.isEmpty()) {
            h9.a aVar = (h9.a) concurrentHashMap.get(str);
            if (aVar == null && (aVar = (h9.a) h(new d(this, str, 3))) != null) {
                concurrentHashMap.put(str, aVar);
            }
            return aVar;
        }
        if (str2.isEmpty()) {
            str3 = str;
        } else {
            str3 = str + (char) 1 + str2;
        }
        h9.a aVar2 = (h9.a) concurrentHashMap.get(str3);
        if (aVar2 != null) {
            return aVar2;
        }
        h9.a aVar3 = (h9.a) h(new h(this, str, str2, 1));
        if (aVar3 == null) {
            return null;
        }
        String str4 = aVar3.f9569b;
        if (str4 != null && str2.equals(str4)) {
            concurrentHashMap.put(str3, aVar3);
        }
        return aVar3;
    }

    public final h9.d c(String str, String str2, String str3) {
        if (str == null || str2 == null || str3 == null) {
            return null;
        }
        String strA = a(str, str2, str3);
        synchronized (this.f7426e) {
            try {
                h9.d dVar = (h9.d) ((LinkedHashMap) this.f7426e).get(strA);
                if (dVar != null) {
                    return dVar;
                }
                h9.d dVarG = this.f7424a.g(str, str2, str3);
                if (dVarG != null) {
                    synchronized (this.f7426e) {
                        ((HashMap) this.f7426e).put(strA, dVarG);
                    }
                }
                return dVarG;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final h9.d d(String str, String str2, String str3) {
        if (str == null || str2 == null || str3 == null) {
            return null;
        }
        String strA = a(str, str2, str3);
        synchronized (this.f7426e) {
            try {
                h9.d dVar = (h9.d) ((LinkedHashMap) this.f7426e).get(strA);
                if (dVar != null) {
                    return dVar;
                }
                try {
                    r8.e.b().execute(new aa.b((Object) this, str, (Object) str2, (Object) str3, 2));
                } catch (Throwable unused) {
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final List e(String str) {
        List list;
        return (str == null || (list = (List) h(new d(this, str, 4))) == null) ? Collections.emptyList() : list;
    }

    public final void f(ArrayList arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        synchronized (this.f7426e) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    h9.d dVar = (h9.d) it.next();
                    if (dVar != null) {
                        ((HashMap) this.f7426e).remove(a(dVar.f9597a, dVar.c, dVar.d));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean g(String str) {
        if (str == null) {
            return true;
        }
        Boolean bool = (Boolean) h(new d(this, str, 0));
        if (bool == null) {
            return false;
        }
        return !bool.booleanValue();
    }
}
