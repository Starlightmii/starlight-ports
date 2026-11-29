package com.google.android.material.textfield;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public final class m implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AutoCompleteTextView f4842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f4843b;

    public m(o oVar, AutoCompleteTextView autoCompleteTextView) {
        this.f4843b = oVar;
        this.f4842a = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            o oVar = this.f4843b;
            oVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - oVar.f4851l;
            if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                oVar.j = false;
            }
            o.d(oVar, this.f4842a);
            oVar.j = true;
            oVar.f4851l = System.currentTimeMillis();
        }
        return false;
    }
}
