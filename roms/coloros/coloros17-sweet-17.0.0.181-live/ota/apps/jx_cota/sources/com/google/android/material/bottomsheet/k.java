package com.google.android.material.bottomsheet;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class k implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4296a;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f4296a) {
            case 0:
                return true;
            case 1:
                return true;
            case 2:
                return false;
            default:
                return true;
        }
    }
}
