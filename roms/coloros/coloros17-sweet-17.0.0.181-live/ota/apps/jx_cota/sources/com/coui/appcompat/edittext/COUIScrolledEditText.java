package com.coui.appcompat.edittext;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes.dex */
public class COUIScrolledEditText extends COUIEditText {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f3303s0;

    public COUIScrolledEditText(Context context) {
        super(context);
    }

    @Override // com.coui.appcompat.edittext.COUIEditText, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 2) {
            this.f3303s0 = getPaddingBottom() + getPaddingTop() + (getMaxLines() * getLineHeight());
            if (getHeight() >= this.f3303s0 && getLineCount() > 1) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public COUIScrolledEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public COUIScrolledEditText(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
