package com.google.android.setupcompat.template;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.Button;
import s6.b;

/* JADX INFO: loaded from: classes.dex */
public class FooterActionButton extends Button {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f5956a;

    public FooterActionButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b bVar;
        if (motionEvent.getAction() == 0 && (bVar = this.f5956a) != null) {
            bVar.getClass();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setFooterButton(b bVar) {
        this.f5956a = bVar;
    }
}
