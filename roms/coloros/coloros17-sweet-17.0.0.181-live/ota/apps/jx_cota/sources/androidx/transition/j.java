package androidx.transition;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class j extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Rect f2193b;

    public /* synthetic */ j(int i7, Rect rect) {
        this.f2192a = i7;
        this.f2193b = rect;
    }

    @Override // androidx.transition.s
    public final Rect a() {
        switch (this.f2192a) {
            case 0:
                return this.f2193b;
            default:
                Rect rect = this.f2193b;
                if (rect.isEmpty()) {
                    return null;
                }
                return rect;
        }
    }
}
