package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class s0 extends a8.e {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final boolean f4111w;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Rect f4112h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f4113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f4114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Rect f4115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Rect f4116l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Rect f4117m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Rect f4118n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Rect f4119o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Rect f4120p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public View f4121q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4122r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4123s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f4124t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f4125u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4126v;

    static {
        f4111w = e2.a.f8630b || Log.isLoggable("PopupMenuDomain", 3);
    }

    public final void X() {
        Log.d("PopupMenuDomain", "mWindow = " + this.f4112h + " mAnchor = " + this.f4113i + " mAnchorOutsets = " + this.f4119o + " mWindowBarriers = " + this.f4120p + " mMainMenu = " + this.f4114j + " mMainMenuRelocated = " + this.f4115k + " mSubMenu = " + this.f4116l + " mSubMenuAnchor = " + this.f4118n + " mGlobalOffsetX = 0 mGlobalOffsetY = 0");
    }

    public final void Y(Rect rect) {
        Rect rect2 = this.f4113i;
        int i9 = rect2.left;
        Rect rect3 = this.f4119o;
        rect.set(i9 - rect3.left, rect2.top - rect3.top, rect2.right + rect3.right, rect2.bottom + rect3.bottom);
    }

    public final void Z(Rect rect) {
        Rect rect2 = this.f4112h;
        int i9 = rect2.left;
        Rect rect3 = this.f4120p;
        rect.set(i9 + rect3.left, rect2.top + rect3.top, rect2.right - rect3.right, rect2.bottom - rect3.bottom);
        if (f4111w) {
            Log.d("PopupMenuDomain", "PopupMenuDomain getAvailableRect mWindow.left " + rect2.left + " mWindowBarriers.left " + rect3.left + " mWindow.top " + rect2.top + " mWindowBarriers.top " + rect3.top + " mWindow.right " + rect2.right + " mWindowBarriers.right " + rect3.right + " mWindow.bottom " + rect2.bottom + " mWindowBarriers.bottom " + rect3.bottom);
        }
    }

    public final int a0() {
        Rect rect = this.f4112h;
        int i9 = rect.bottom;
        Rect rect2 = this.f4120p;
        return (i9 - rect2.bottom) - (rect.top + rect2.top);
    }

    public final int b0() {
        MenuRotationHelper$PhysicalHAlign menuRotationHelper$PhysicalHAlign;
        Rect rect = this.f4114j;
        if (rect.isEmpty()) {
            menuRotationHelper$PhysicalHAlign = MenuRotationHelper$PhysicalHAlign.CENTER;
        } else {
            int iCenterX = this.f4113i.centerX();
            int iCenterX2 = rect.centerX();
            Rect rect2 = this.f4112h;
            int i9 = rect2.left;
            Rect rect3 = this.f4120p;
            int i10 = i9 + rect3.left;
            int i11 = rect2.right - rect3.right;
            if (rect.left == i10) {
                menuRotationHelper$PhysicalHAlign = MenuRotationHelper$PhysicalHAlign.LEFT;
            } else if (rect.right == i11) {
                menuRotationHelper$PhysicalHAlign = MenuRotationHelper$PhysicalHAlign.RIGHT;
            } else if (iCenterX2 == iCenterX) {
                menuRotationHelper$PhysicalHAlign = MenuRotationHelper$PhysicalHAlign.CENTER;
            } else {
                menuRotationHelper$PhysicalHAlign = iCenterX2 < iCenterX ? MenuRotationHelper$PhysicalHAlign.LEFT : MenuRotationHelper$PhysicalHAlign.RIGHT;
            }
        }
        int i12 = r0.f4108a[menuRotationHelper$PhysicalHAlign.ordinal()];
        if (i12 != 1) {
            return i12 != 2 ? 1 : 2;
        }
        return 0;
    }

    public final boolean c0() {
        Rect rect = this.f4114j;
        return !rect.isEmpty() && rect.centerY() > this.f4113i.centerY();
    }

    public final float d0(int i9, float f3, boolean z10) {
        Rect rect = this.f4113i;
        float f10 = z10 ? rect.right : rect.left;
        float f11 = z10 ? rect.left : rect.right;
        float fCenterX = rect.centerX();
        if (i9 == 0) {
            fCenterX = f10 + f3;
        } else if (i9 == 2) {
            fCenterX = f11 - f3;
        }
        return Math.max(Math.min(f10, f11), Math.min(Math.max(f10, f11), fCenterX));
    }
}
