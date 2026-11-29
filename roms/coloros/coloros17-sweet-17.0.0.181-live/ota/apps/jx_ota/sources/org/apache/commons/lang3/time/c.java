package org.apache.commons.lang3.time;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f12427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12428b;

    public c(Object... objArr) {
        this.f12427a = objArr;
        this.f12428b = Objects.hash(objArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            return Arrays.deepEquals(this.f12427a, ((c) obj).f12427a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12428b;
    }
}
