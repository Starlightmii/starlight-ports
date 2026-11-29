package com.oplus.drs.core.ingest.step;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public abstract g a(n9.a aVar);

    public String b() {
        return getClass().getSimpleName().replace("Step", "");
    }

    public final g c(n9.a aVar) {
        HashMap map;
        ArrayList arrayList = aVar.f11881b;
        boolean z10 = false;
        boolean z11 = (arrayList == null || arrayList.isEmpty()) ? false : true;
        if (aVar.c() && (map = aVar.d) != null && !map.isEmpty()) {
            z10 = true;
        }
        return (z11 || z10) ? a(aVar) : g.a("empty_input");
    }
}
