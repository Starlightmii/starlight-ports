package com.oplus.systemui.plugins.seedling.card.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.coui.appcompat.spotlight.COUISpotLightEffect$SpotLightType;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0030a5;
import com.oplus.systemui.plugins.r8.C0058b5;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.C0353lm;
import com.oplus.systemui.plugins.r8.Z4;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public final String a;
    public final Triple b;
    public final C0058b5 c;
    public final Path d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;

    public k(Context context, String logTag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        this.a = logTag;
        this.b = com.oplus.systemui.plugins.seedling.util.c.f();
        C0058b5 c0058b5 = new C0058b5();
        C0030a5 c0030a5 = c0058b5.c;
        ContextThemeWrapper context2 = new ContextThemeWrapper(context, R.style.Theme_COUI_Main_Light);
        COUISpotLightEffect$SpotLightType type = COUISpotLightEffect$SpotLightType.b;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        if (c0030a5 != null) {
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(type, "type");
            Z4 z4 = C0030a5.u;
            Z4 z5 = AbstractC0423o8.C(context2) ? C0030a5.w : C0030a5.v;
            c0030a5.t = z5;
            z5.getClass();
            Z4 z6 = c0030a5.t;
            c0030a5.o = z6.b;
            c0030a5.p = z6.c;
            float f = z6.d;
            c0030a5.q = f;
            c0030a5.r = f * 2.0f;
            float f2 = z6.e;
            C0353lm c0353lm = c0030a5.b;
            c0353lm.e = f2;
            c0353lm.g = z6.f;
            c0353lm.o = true;
            c0353lm.h = z6.g;
            c0353lm.l = z6.h;
            c0353lm.k = z6.i;
            c0353lm.p = true;
            c0030a5.s = z6.a;
        }
        this.c = c0058b5;
        this.d = new Path();
        this.e = -1;
        com.oplus.systemui.livealert.seedling.source.e listener = new com.oplus.systemui.livealert.seedling.source.e(this);
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (c0030a5 != null) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            c0030a5.f = listener;
        }
    }

    public final void a(int i, int i2, MotionEvent motionEvent, int i3) {
        float f = i2;
        float fD = AbstractC0594uc.d(motionEvent.getX(i), 0.0f, f);
        float y = motionEvent.getY(i);
        float f2 = i3;
        this.c.a(fD / f, AbstractC0594uc.d(y, 0.0f, f2) / f2);
    }

    public final void b(Canvas canvas, int i, int i2) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.h && i > 0 && i2 > 0) {
            int iSave = canvas.save();
            canvas.translate(0.0f, 0.0f);
            Path path = this.d;
            try {
                com.oplus.systemui.plugins.common.util.k.a(path, 0, 0, i, i2, this.b);
                if (!path.isEmpty()) {
                    iSave = canvas.save();
                    canvas.clipPath(path);
                    try {
                        this.c.draw(canvas);
                        canvas.restoreToCount(iSave);
                    } finally {
                        canvas.restoreToCount(iSave);
                    }
                }
            } catch (Throwable th) {
                canvas.restoreToCount(iSave);
                throw th;
            }
        }
    }

    public final void c(MotionEvent ev) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(ev, "ev");
        C0058b5 c0058b5 = this.c;
        int iWidth = c0058b5.getBounds().width();
        int iHeight = c0058b5.getBounds().height();
        String str = this.a;
        if (iWidth <= 0 || iHeight <= 0) {
            if (ev.getActionMasked() == 0) {
                o.d("CapsuleCard", str, "[SpotLight] touch ignored action=DOWN (bounds zero)", null, 8);
                return;
            }
            return;
        }
        int actionMasked = ev.getActionMasked();
        if (actionMasked == 0) {
            this.i = false;
            this.f = true;
            int actionIndex = ev.getActionIndex();
            this.e = ev.getPointerId(actionIndex);
            this.g = false;
            a(actionIndex, iWidth, ev, iHeight);
            C0030a5 c0030a5 = c0058b5.c;
            if (c0030a5 != null) {
                c0030a5.a(true);
            }
            this.h = true;
            o.d("CapsuleCard", str, "[SpotLight] ACTION_DOWN glow ptr=" + this.e + " norm=(" + (ev.getX(actionIndex) / iWidth) + ", " + (ev.getY(actionIndex) / iHeight) + ")", null, 8);
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.f) {
                    int iFindPointerIndex = ev.findPointerIndex(this.e);
                    if (iFindPointerIndex >= 0) {
                        numValueOf = Integer.valueOf(iFindPointerIndex);
                    } else if (ev.getPointerCount() <= 0) {
                        numValueOf = null;
                    } else {
                        int pointerId = ev.getPointerId(0);
                        this.e = pointerId;
                        o.d("CapsuleCard", str, AbstractC0517rj.h(pointerId, "[SpotLight] adopt ptr="), null, 8);
                        numValueOf = 0;
                    }
                    if (numValueOf != null) {
                        int iIntValue = numValueOf.intValue();
                        float x = ev.getX(iIntValue);
                        float y = ev.getY(iIntValue);
                        if (x >= 0.0f && x <= iWidth && y >= 0.0f && y <= iHeight) {
                            if (!this.g && this.h && !this.i) {
                                a(iIntValue, iWidth, ev, iHeight);
                                return;
                            }
                            this.g = false;
                            this.i = false;
                            a(iIntValue, iWidth, ev, iHeight);
                            C0030a5 c0030a6 = c0058b5.c;
                            if (c0030a6 != null) {
                                c0030a6.a(true);
                            }
                            this.h = true;
                            o.d("CapsuleCard", str, "[SpotLight] re-enter bounds glow", null, 8);
                            return;
                        }
                        if (this.g) {
                            return;
                        }
                        this.g = true;
                        if (!this.i) {
                            this.h = true;
                            C0030a5 c0030a7 = c0058b5.c;
                            if (c0030a7 != null) {
                                c0030a7.a(false);
                            }
                            this.i = true;
                        }
                        StringBuilder sbN = com.heytap.log.a.n("[SpotLight] left bounds extinguish w=", iWidth, iHeight, " h=", " raw=(");
                        sbN.append(x);
                        sbN.append(",");
                        sbN.append(y);
                        sbN.append(")");
                        o.d("CapsuleCard", str, sbN.toString(), null, 8);
                        return;
                    }
                    return;
                }
                return;
            }
            if (actionMasked != 3) {
                return;
            }
        }
        if (this.f) {
            if (!this.g) {
                int iFindPointerIndex2 = ev.findPointerIndex(this.e);
                if (iFindPointerIndex2 < 0) {
                    iFindPointerIndex2 = ev.getActionIndex();
                }
                a(iFindPointerIndex2, iWidth, ev, iHeight);
            }
            if (!this.i) {
                this.h = true;
                C0030a5 c0030a8 = c0058b5.c;
                if (c0030a8 != null) {
                    c0030a8.a(false);
                }
                this.i = true;
            }
            this.f = false;
            this.e = -1;
            this.g = false;
            o.d("CapsuleCard", str, "[SpotLight] ACTION_UP/CANCEL extinguish", null, 8);
        }
    }

    public final void d(FrameLayout callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0058b5 c0058b5 = this.c;
        c0058b5.setCallback(callback);
        o.d("CapsuleCard", this.a, "[SpotLight] onAttachedToWindow bounds=" + c0058b5.getBounds(), null, 8);
    }

    public final void e() {
        o.d("CapsuleCard", this.a, "[SpotLight] onDetachedFromWindow clearCallback", null, 8);
        this.c.setCallback(null);
        f();
    }

    public final void f() {
        this.i = false;
        this.f = false;
        C0058b5 c0058b5 = this.c;
        C0030a5 c0030a5 = c0058b5.c;
        if (c0030a5 != null) {
            C0086c5 c0086c5 = c0030a5.c;
            if (c0086c5 != null) {
                if (c0086c5.i) {
                    c0086c5.c();
                }
                c0086c5.j(0.0f);
                c0030a5.b(0.0f);
            }
            C0086c5 c0086c6 = c0030a5.d;
            if (c0086c6 != null && c0086c6.i && c0086c6.l()) {
                c0086c6.o();
                c0086c6.j(0.0f);
            }
            C0086c5 c0086c7 = c0030a5.e;
            if (c0086c7 != null && c0086c7.i && c0086c7.l()) {
                c0086c7.o();
                c0086c7.j(0.0f);
            }
        }
        this.e = -1;
        this.g = false;
        this.h = false;
        c0058b5.invalidateSelf();
    }

    public final void g(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.c.setBounds(0, 0, i, i2);
    }
}
