package com.google.android.material.bottomsheet;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f4289a;

    public f(g gVar) {
        this.f4289a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.f4289a;
        gVar.f4291b = false;
        BottomSheetBehavior bottomSheetBehavior = gVar.d;
        o0.e eVar = bottomSheetBehavior.viewDragHelper;
        if (eVar != null && eVar.h()) {
            gVar.a(gVar.f4290a);
        } else if (bottomSheetBehavior.state == 2) {
            bottomSheetBehavior.setStateInternal(gVar.f4290a);
        }
    }
}
