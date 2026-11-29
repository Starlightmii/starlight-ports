package com.oplus.otaui.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.android.internal.widget.LockPatternView;
import com.oplus.ota.R;
import dc.a;
import java.lang.reflect.Field;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public class CustomLockPatternView extends LockPatternView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8302b;

    public CustomLockPatternView(Context context) {
        super(context);
        b(null);
    }

    public final void a() {
        try {
            int i9 = this.f8301a;
            Field declaredField = LockPatternView.class.getDeclaredField("mDotActivatedColor");
            declaredField.setAccessible(true);
            declaredField.setInt(this, i9);
            int i10 = this.f8302b;
            Field declaredField2 = LockPatternView.class.getDeclaredField("mDotColor");
            declaredField2.setAccessible(true);
            declaredField2.setInt(this, i10);
        } catch (Exception e3) {
            a.o(e3, new StringBuilder("applyCustomColors: "), "CustomLockPatternView");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.CustomLockPatternView);
            this.f8301a = typedArrayObtainStyledAttributes.getColor(0, -13388315);
            this.f8302b = typedArrayObtainStyledAttributes.getColor(1, -1);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            this.f8301a = -13388315;
            this.f8302b = -1;
        }
        a();
    }

    public final void onDraw(Canvas canvas) {
        a();
        super.onDraw(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent == null) {
            l.c("CustomLockPatternView", "onTouchEvent null");
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked == 0 || actionMasked == 2) && getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDotActivatedColor(int i9) {
        this.f8301a = i9;
        invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setDotNormalColor(int i9) {
        this.f8302b = i9;
        invalidate();
    }

    public CustomLockPatternView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b(attributeSet);
    }
}
