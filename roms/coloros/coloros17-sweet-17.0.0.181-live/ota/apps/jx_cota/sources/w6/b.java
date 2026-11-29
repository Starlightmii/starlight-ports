package w6;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f10043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f10044b;

    public b(float f2, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f10043a;
            f2 += ((b) cVar).f10044b;
        }
        this.f10043a = cVar;
        this.f10044b = f2;
    }

    @Override // w6.c
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f10043a.a(rectF) + this.f10044b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f10043a.equals(bVar.f10043a) && this.f10044b == bVar.f10044b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10043a, Float.valueOf(this.f10044b)});
    }
}
