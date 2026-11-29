package com.google.android.material.textfield;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public final class k implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AutoCompleteTextView f5829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f5830b;

    public k(m mVar, AutoCompleteTextView autoCompleteTextView) {
        this.f5830b = mVar;
        this.f5829a = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            m mVar = this.f5830b;
            mVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - mVar.f5839l;
            if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                mVar.f5837j = false;
            }
            m.d(mVar, this.f5829a);
            mVar.f5837j = true;
            mVar.f5839l = System.currentTimeMillis();
        }
        return false;
    }
}
