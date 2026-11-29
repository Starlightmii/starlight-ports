package com.oplus.systemui.livealert.seedling.origin;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class G {
    public final ArrayList a;
    public final LinkedHashMap b;

    public G(ArrayList seedlingInfoList, LinkedHashMap seedlingInfoMap) {
        Intrinsics.checkNotNullParameter(seedlingInfoList, "seedlingInfoList");
        Intrinsics.checkNotNullParameter(seedlingInfoMap, "seedlingInfoMap");
        this.a = seedlingInfoList;
        this.b = seedlingInfoMap;
    }

    public final synchronized void a(v info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.a.add(info);
        this.b.put(info.C, info);
    }

    public final synchronized void b() {
        this.a.clear();
        this.b.clear();
    }

    public final synchronized void c(v info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (!this.a.isEmpty()) {
            this.a.remove(info);
            this.b.remove(info.C);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g = (G) obj;
        return Intrinsics.areEqual(this.a, g.a) && Intrinsics.areEqual(this.b, g.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ServiceData(seedlingInfoList=" + this.a + ", seedlingInfoMap=" + this.b + ")";
    }
}
