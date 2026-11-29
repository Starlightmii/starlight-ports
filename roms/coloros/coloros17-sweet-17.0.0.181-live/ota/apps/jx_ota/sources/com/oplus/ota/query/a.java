package com.oplus.ota.query;

import java.util.HashMap;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f8065a = "0";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f8066b;

    public a(HashMap map) {
        this.f8066b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return j.b(this.f8065a, aVar.f8065a) && j.b(this.f8066b, aVar.f8066b);
    }

    public final int hashCode() {
        return this.f8066b.hashCode() + (this.f8065a.hashCode() * 31);
    }

    public final String toString() {
        return "CheckDownResult(otaCheckDownResult=" + this.f8065a + ", opexCheckDownResult=" + this.f8066b + ")";
    }
}
