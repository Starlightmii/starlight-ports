package com.google.android.material.bottomsheet;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class l extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4298b;

    public /* synthetic */ l(int i7, Object obj) {
        this.f4297a = i7;
        this.f4298b = obj;
    }

    private final void a(View view, float f2) {
    }

    private final void b(View view, float f2) {
    }

    @Override // com.google.android.material.bottomsheet.d
    public final void onSlide(View view, float f2) {
        int i7 = this.f4297a;
    }

    @Override // com.google.android.material.bottomsheet.d
    public final void onStateChanged(View view, int i7) {
        switch (this.f4297a) {
            case 0:
                if (i7 == 5) {
                    ((n) this.f4298b).cancel();
                }
                break;
            default:
                if (i7 == 5) {
                    o.access$100((o) this.f4298b);
                }
                break;
        }
    }
}
