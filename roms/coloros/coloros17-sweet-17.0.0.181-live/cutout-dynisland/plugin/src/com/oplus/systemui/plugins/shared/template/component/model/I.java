package com.oplus.systemui.plugins.shared.template.component.model;

import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class I {
    public final String a;
    public final Object b;

    public I(Object obj, String configSignature) {
        Intrinsics.checkNotNullParameter(configSignature, "configSignature");
        this.a = configSignature;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof I) {
            I i = (I) obj;
            if (Intrinsics.areEqual(this.a, i.a)) {
                Object obj2 = this.b;
                Object obj3 = i.b;
                if (obj2 == obj3) {
                    return true;
                }
                if (obj2 == null || obj3 == null) {
                    return false;
                }
                if ((obj2 instanceof Icon) && (obj3 instanceof Icon)) {
                    return com.oplus.systemui.plugins.shared.utils.b.a((Icon) obj2, (Icon) obj3);
                }
                return ((obj2 instanceof Bitmap) && (obj3 instanceof Bitmap)) ? com.heytap.log.strategy.f.k((Bitmap) obj2, (Bitmap) obj3) : Intrinsics.areEqual(obj2, obj3);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PicModelCacheKey(configSignature=" + this.a + ", visualResource=" + this.b + ")";
    }
}
