package com.coui.appcompat.preference;

import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.support.preference.R$id;

/* JADX INFO: loaded from: classes.dex */
public final class z implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public COUISwitch f4342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f4343b;
    public boolean c;

    public final void a(View view, COUISwitch cOUISwitch) {
        if (this.c) {
            e2.a.c("COUISwitchPress", "attach skip, touching");
            return;
        }
        View view2 = this.f4343b;
        if (view2 == view && this.f4342a == cOUISwitch) {
            return;
        }
        if (view2 == null || view2 == view) {
            e2.a.a("COUISwitchPress", "attach bind " + view);
        } else {
            e2.a.a("COUISwitchPress", "attach migrate " + this.f4343b + " -> " + view);
            View view3 = this.f4343b;
            int i9 = R$id.coui_switch_touch_delegate_owner;
            if (view3.getTag(i9) == this) {
                this.f4343b.setOnTouchListener(null);
                this.f4343b.setTag(i9, null);
            }
        }
        this.f4343b = view;
        this.f4342a = cOUISwitch;
        if (view != null) {
            view.setOnTouchListener(this);
            view.setTag(R$id.coui_switch_touch_delegate_owner, this);
        }
    }

    public final boolean b(MotionEvent motionEvent) {
        View view = this.f4343b;
        if (view instanceof ListSelectedItemLayout) {
            ((ListSelectedItemLayout) view).a(motionEvent);
        }
        int[] iArr = new int[2];
        this.f4342a.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        this.f4343b.getLocationInWindow(iArr2);
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
        try {
            this.f4342a.setDelegateCall(true);
            return this.f4342a.onTouchEvent(motionEventObtain);
        } finally {
            this.f4342a.setDelegateCall(false);
            motionEventObtain.recycle();
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f4342a.getVisibility() != 0 || !this.f4342a.isEnabled()) {
            this.c = false;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1 && actionMasked != 3) {
                return this.c && b(motionEvent);
            }
            if (!this.c) {
                this.c = false;
                return false;
            }
            boolean zB = b(motionEvent);
            this.c = false;
            return zB;
        }
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        int[] iArr = new int[2];
        this.f4342a.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        this.f4343b.getLocationInWindow(iArr2);
        float f3 = x + (iArr2[0] - iArr[0]);
        float f10 = y6 + (iArr2[1] - iArr[1]);
        boolean z10 = f3 >= 0.0f && f3 <= ((float) this.f4342a.getWidth()) && f10 >= 0.0f && f10 <= ((float) this.f4342a.getHeight());
        this.c = z10;
        if (!z10) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder("press touch=");
        sb2.append(view);
        sb2.append(" delegate=");
        sb2.append(this.f4343b);
        sb2.append(" ok=");
        sb2.append(view == this.f4343b);
        e2.a.a("COUISwitchPress", sb2.toString());
        return b(motionEvent);
    }
}
