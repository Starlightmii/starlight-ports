package w6;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10087a;

    public j(float f2) {
        this.f10087a = f2;
    }

    @Override // w6.c
    public final float a(RectF rectF) {
        return rectF.height() * this.f10087a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f10087a == ((j) obj).f10087a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f10087a)});
    }
}
