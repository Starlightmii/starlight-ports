package androidx.fragment.app;

import android.animation.Animator;

/* JADX INFO: loaded from: classes.dex */
public final class f implements androidx.core.os.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1667b;

    public /* synthetic */ f(Object obj, int i9) {
        this.f1666a = i9;
        this.f1667b = obj;
    }

    @Override // androidx.core.os.a
    public void a() {
        switch (this.f1666a) {
            case 0:
                ((Animator) this.f1667b).end();
                break;
            default:
                ((w0) this.f1667b).a();
                break;
        }
    }

    public void b() {
        ((x) this.f1667b).f1787r.J();
    }
}
