package com.oplus.systemui.plugins.seedling.common.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import com.oplus.graphics.OplusBlurParam;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class v {
    public final RectF a;
    public float b;
    public float c;
    public float d;
    public float e;
    public OplusBlurParam f;
    public final Matrix g;
    public final Rect h;
    public m i;

    public v() {
        RectF winRectF = new RectF();
        Matrix winMatrix = new Matrix();
        Rect winCrop = new Rect();
        Intrinsics.checkNotNullParameter(winRectF, "winRectF");
        Intrinsics.checkNotNullParameter(winMatrix, "winMatrix");
        Intrinsics.checkNotNullParameter(winCrop, "winCrop");
        this.a = winRectF;
        this.b = 0.0f;
        this.c = 1.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = null;
        this.g = winMatrix;
        this.h = winCrop;
        this.i = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.areEqual(this.a, vVar.a) && Float.compare(this.b, vVar.b) == 0 && Float.compare(this.c, vVar.c) == 0 && Float.compare(this.d, vVar.d) == 0 && Float.compare(this.e, vVar.e) == 0 && Intrinsics.areEqual(this.f, vVar.f) && Intrinsics.areEqual(this.g, vVar.g) && Intrinsics.areEqual(this.h, vVar.h) && Intrinsics.areEqual(this.i, vVar.i);
    }

    public final int hashCode() {
        int iB = com.heytap.log.a.b(this.e, com.heytap.log.a.b(this.d, com.heytap.log.a.b(this.c, com.heytap.log.a.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
        OplusBlurParam oplusBlurParam = this.f;
        int iHashCode = (this.h.hashCode() + ((this.g.hashCode() + ((iB + (oplusBlurParam == null ? 0 : oplusBlurParam.hashCode())) * 31)) * 31)) * 31;
        m mVar = this.i;
        return iHashCode + (mVar != null ? mVar.hashCode() : 0);
    }

    public final String toString() {
        float f = this.b;
        float f2 = this.c;
        float f3 = this.d;
        float f4 = this.e;
        OplusBlurParam oplusBlurParam = this.f;
        m mVar = this.i;
        StringBuilder sb = new StringBuilder("WctData(winRectF=");
        sb.append(this.a);
        sb.append(", winRadius=");
        sb.append(f);
        sb.append(", winWeight=");
        com.heytap.log.a.w(sb, f2, ", winAlpha=", f3, ", winBgRadius=");
        sb.append(f4);
        sb.append(", winBgBlurParam=");
        sb.append(oplusBlurParam);
        sb.append(", winMatrix=");
        sb.append(this.g);
        sb.append(", winCrop=");
        sb.append(this.h);
        sb.append(", runnable=");
        sb.append(mVar);
        sb.append(")");
        return sb.toString();
    }
}
