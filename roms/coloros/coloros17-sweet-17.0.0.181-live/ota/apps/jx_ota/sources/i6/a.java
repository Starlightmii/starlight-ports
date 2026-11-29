package i6;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9786a;

    public a(float f3) {
        this.f9786a = f3;
    }

    @Override // i6.c
    public final float a(RectF rectF) {
        return this.f9786a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f9786a == ((a) obj).f9786a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f9786a)});
    }
}
