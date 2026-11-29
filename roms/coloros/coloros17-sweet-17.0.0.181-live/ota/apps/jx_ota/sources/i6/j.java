package i6;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9827a;

    public j(float f3) {
        this.f9827a = f3;
    }

    @Override // i6.c
    public final float a(RectF rectF) {
        return rectF.height() * this.f9827a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f9827a == ((j) obj).f9827a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f9827a)});
    }
}
