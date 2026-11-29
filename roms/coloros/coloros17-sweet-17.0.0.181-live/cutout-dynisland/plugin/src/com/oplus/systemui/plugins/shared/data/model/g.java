package com.oplus.systemui.plugins.shared.data.model;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public final LinkedHashMap a;
    public final LinkedHashMap b;

    public g(LinkedHashMap templates, LinkedHashMap dataRepo) {
        Intrinsics.checkNotNullParameter(templates, "templates");
        Intrinsics.checkNotNullParameter(dataRepo, "dataRepo");
        this.a = templates;
        this.b = dataRepo;
    }

    public final c a(Class clazz, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object obj = this.a.get(key);
        if (obj instanceof c) {
            return (c) obj;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.a, gVar.a) && Intrinsics.areEqual(this.b, gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LATemplateData(templates=" + this.a + ", dataRepo=" + this.b + ")";
    }
}
