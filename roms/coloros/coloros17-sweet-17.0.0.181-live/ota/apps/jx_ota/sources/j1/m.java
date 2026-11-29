package j1;

import android.util.Log;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit$Property;
import com.coui.appcompat.animation.touchanimation.COUITouchMotionAnimator$DeformAnchor;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10314b;
    public float c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10315e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f10316f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u f10319i;

    public final float a() {
        u uVar;
        u uVar2;
        if (this.f10317g > 0 && (uVar = this.f10319i) != null && uVar.g() != null) {
            if (!this.f10316f) {
                u uVar3 = this.f10319i;
                if (!(uVar3 == null ? false : uVar3.f2078a)) {
                    boolean z10 = n.f10320z;
                }
            }
            float f3 = this.f10313a;
            float f10 = 0.0f;
            if (this.f10317g > 0 && (uVar2 = this.f10319i) != null && uVar2.g() != null) {
                float f11 = this.f10317g * 0.5f;
                u uVar4 = this.f10319i;
                COUITouchMotionAnimator$DeformAnchor cOUITouchMotionAnimator$DeformAnchor = (uVar4 == null || !uVar4.f2078a) ? null : (COUITouchMotionAnimator$DeformAnchor) uVar4.c;
                if (cOUITouchMotionAnimator$DeformAnchor != null) {
                    int iOrdinal = cOUITouchMotionAnimator$DeformAnchor.ordinal();
                    if (iOrdinal != 1) {
                        f10 = iOrdinal != 4 ? this.f10317g * 0.5f : this.f10317g;
                    }
                } else {
                    f10 = uVar4.g().c;
                }
                float f12 = f11 - f10;
                float f13 = this.c - 1.0f;
                float f14 = f12 * f13;
                if (n.f10320z) {
                    StringBuilder sb2 = new StringBuilder("computePivotCompensationX: defaultPivotX=");
                    sb2.append(f11);
                    sb2.append(" actualPivotX=");
                    sb2.append(f10);
                    sb2.append(" pivotDelta=");
                    androidx.view.e.z(sb2, f12, " scaleDelta=", f13, " compensation=");
                    sb2.append(f14);
                    Log.d("TouchMotionAnimator", sb2.toString());
                }
                f10 = f14;
            }
            return f3 + f10;
        }
        return this.f10313a;
    }

    public final float b() {
        u uVar;
        u uVar2;
        if (this.f10318h > 0 && (uVar = this.f10319i) != null && uVar.g() != null) {
            if (!this.f10316f) {
                u uVar3 = this.f10319i;
                if (!(uVar3 == null ? false : uVar3.f2078a)) {
                    boolean z10 = n.f10320z;
                }
            }
            float f3 = this.f10314b;
            float f10 = 0.0f;
            if (this.f10318h > 0 && (uVar2 = this.f10319i) != null && uVar2.g() != null) {
                float f11 = this.f10318h * 0.5f;
                u uVar4 = this.f10319i;
                COUITouchMotionAnimator$DeformAnchor cOUITouchMotionAnimator$DeformAnchor = (uVar4 == null || !uVar4.f2078a) ? null : (COUITouchMotionAnimator$DeformAnchor) uVar4.c;
                if (cOUITouchMotionAnimator$DeformAnchor != null) {
                    int iOrdinal = cOUITouchMotionAnimator$DeformAnchor.ordinal();
                    if (iOrdinal != 0) {
                        f10 = iOrdinal != 2 ? this.f10318h * 0.5f : this.f10318h;
                    }
                } else {
                    f10 = uVar4.g().d;
                }
                float f12 = f11 - f10;
                float f13 = this.d - 1.0f;
                float f14 = f12 * f13;
                if (n.f10320z) {
                    StringBuilder sb2 = new StringBuilder("computePivotCompensationY: defaultPivotY=");
                    sb2.append(f11);
                    sb2.append(" actualPivotY=");
                    sb2.append(f10);
                    sb2.append(" pivotDelta=");
                    androidx.view.e.z(sb2, f12, " scaleDelta=", f13, " compensation=");
                    sb2.append(f14);
                    Log.d("TouchMotionAnimator", sb2.toString());
                }
                f10 = f14;
            }
            return f3 + f10;
        }
        return this.f10314b;
    }

    public final void c(COUIIComposeMotionUnit$Property cOUIIComposeMotionUnit$Property, float f3) {
        int i9 = l.f10312a[cOUIIComposeMotionUnit$Property.ordinal()];
        if (i9 == 1) {
            this.f10313a += f3;
            return;
        }
        if (i9 == 2) {
            this.f10314b += f3;
            return;
        }
        if (i9 == 3) {
            this.c = (f3 - 1.0f) + this.c;
        } else if (i9 == 4) {
            this.d = (f3 - 1.0f) + this.d;
        } else {
            if (i9 != 5) {
                return;
            }
            this.f10315e *= f3;
        }
    }

    public final void d() {
        this.f10315e = 1.0f;
        this.f10313a = 0.0f;
        this.f10314b = 0.0f;
        this.c = 1.0f;
        this.d = 1.0f;
    }
}
