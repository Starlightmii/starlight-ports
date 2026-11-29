package i6;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f9787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f9788b;

    public b(float f3, c cVar) {
        while (cVar instanceof b) {
            cVar = ((b) cVar).f9787a;
            f3 += ((b) cVar).f9788b;
        }
        this.f9787a = cVar;
        this.f9788b = f3;
    }

    @Override // i6.c
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.f9787a.a(rectF) + this.f9788b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9787a.equals(bVar.f9787a) && this.f9788b == bVar.f9788b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9787a, Float.valueOf(this.f9788b)});
    }
}
