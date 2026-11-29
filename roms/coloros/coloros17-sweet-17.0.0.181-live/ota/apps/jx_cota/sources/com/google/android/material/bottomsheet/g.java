package com.google.android.material.bottomsheet;

import android.view.View;
import i0.o0;
import java.lang.ref.Reference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f4292c = new f(this);
    public final /* synthetic */ BottomSheetBehavior d;

    public g(BottomSheetBehavior bottomSheetBehavior) {
        this.d = bottomSheetBehavior;
    }

    public final void a(int i7) {
        BottomSheetBehavior bottomSheetBehavior = this.d;
        Reference reference = bottomSheetBehavior.viewRef;
        if (reference == null || reference.get() == null) {
            return;
        }
        this.f4290a = i7;
        if (this.f4291b) {
            return;
        }
        View view = (View) bottomSheetBehavior.viewRef.get();
        f fVar = this.f4292c;
        WeakHashMap weakHashMap = o0.f6329a;
        view.postOnAnimation(fVar);
        this.f4291b = true;
    }
}
