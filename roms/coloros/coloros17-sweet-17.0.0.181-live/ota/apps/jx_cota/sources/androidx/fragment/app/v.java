package androidx.fragment.app;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class v extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f1606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f1607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b.a f1608c;
    public final /* synthetic */ androidx.activity.result.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Fragment f1609e;

    public v(Fragment fragment, u uVar, AtomicReference atomicReference, b.a aVar, androidx.activity.result.a aVar2) {
        this.f1609e = fragment;
        this.f1606a = uVar;
        this.f1607b = atomicReference;
        this.f1608c = aVar;
        this.d = aVar2;
    }

    @Override // androidx.fragment.app.x
    public final void a() {
        androidx.activity.result.g gVarJ;
        Fragment fragment = this.f1609e;
        String strGenerateActivityResultKey = fragment.generateActivityResultKey();
        u uVar = this.f1606a;
        switch (uVar.f1600a) {
            case 0:
                Fragment fragment2 = (Fragment) uVar.f1601b;
                Object obj = fragment2.mHost;
                gVarJ = !(obj instanceof androidx.activity.result.h) ? fragment2.requireActivity().j : ((androidx.activity.result.h) obj).j();
                break;
            default:
                gVarJ = (androidx.activity.result.g) uVar.f1601b;
                break;
        }
        this.f1607b.set(gVarJ.c(strGenerateActivityResultKey, fragment, this.f1608c, this.d));
    }
}
