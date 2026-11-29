package w6;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10042a;

    public a(float f2) {
        this.f10042a = f2;
    }

    @Override // w6.c
    public final float a(RectF rectF) {
        return this.f10042a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f10042a == ((a) obj).f10042a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f10042a)});
    }
}
