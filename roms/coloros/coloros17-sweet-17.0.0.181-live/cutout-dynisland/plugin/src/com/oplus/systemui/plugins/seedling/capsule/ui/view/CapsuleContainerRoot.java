package com.oplus.systemui.plugins.seedling.capsule.ui.view;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.oplus.pantanal.log.printer.PrinterConfigKt;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import com.oplus.systemui.plugins.seedling.capsule.j;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.u;
import com.oplus.systemui.plugins.seedling.state.q;
import java.io.PrintWriter;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class CapsuleContainerRoot extends FrameLayout {
    public static final boolean c = com.oplus.systemui.plugins.common.config.b.d.q().a;
    public e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CapsuleContainerRoot(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void a(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("CapsuleContainerRoot state");
        pw.println("\t width=" + getWidth() + " height=" + getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (c && ((motionEvent != null && motionEvent.getAction() == 0) || ((motionEvent != null && motionEvent.getAction() == 1) || (motionEvent != null && motionEvent.getAction() == 3)))) {
            o.d("Capsule", "CapsuleContainerRoot", "dispatchTouchEvent: " + zDispatchTouchEvent + " " + motionEvent, null, 8);
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zIsEmpty;
        boolean z;
        if (c && ((motionEvent != null && motionEvent.getAction() == 0) || ((motionEvent != null && motionEvent.getAction() == 1) || (motionEvent != null && motionEvent.getAction() == 3)))) {
            o.d("Capsule", "CapsuleContainerRoot", "onInterceptTouchEvent: " + this.b + " " + motionEvent, null, 8);
        }
        e eVar = this.b;
        if (eVar == null) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        b bVar = (b) eVar;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            int source = motionEvent.getSource();
            CapsuleContainer capsuleContainer = bVar.b;
            ArrayList arrayList = capsuleContainer.k;
            if (source == 8194) {
                o.t("Capsule", "CapsuleTouchEventHandler", "isSourceMouseEvent");
                if (capsuleContainer.i(motionEvent)) {
                    zIsEmpty = arrayList.isEmpty();
                } else {
                    z = false;
                }
                bVar.o = z;
                com.heytap.log.a.u("onInterceptTouchEvent interceptEvent: ", "Capsule", "CapsuleTouchEventHandler", z);
            } else {
                zIsEmpty = arrayList.isEmpty();
            }
            z = !zIsEmpty;
            bVar.o = z;
            com.heytap.log.a.u("onInterceptTouchEvent interceptEvent: ", "Capsule", "CapsuleTouchEventHandler", z);
        }
        return bVar.o;
    }

    /* JADX WARN: Code duplicated, block: B:139:0x02e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int i;
        MotionEvent motionEvent2;
        boolean z2;
        if (c && ((motionEvent != null && motionEvent.getAction() == 0) || ((motionEvent != null && motionEvent.getAction() == 1) || (motionEvent != null && motionEvent.getAction() == 3)))) {
            o.d("Capsule", "CapsuleContainerRoot", "onTouchEvent: " + this.b + " " + motionEvent, null, 8);
        }
        e eVar = this.b;
        if (eVar == null) {
            return super.onTouchEvent(motionEvent);
        }
        b bVar = (b) eVar;
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        Handler handler = bVar.g;
        CapsuleContainer capsuleContainer = bVar.b;
        float[] fArr = bVar.e;
        VelocityTracker velocityTracker = bVar.d;
        x xVar = bVar.p;
        ViewGroup viewGroup = bVar.a;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            if (bVar.o) {
                o.t("Capsule", "CapsuleTouchEventHandler", "swipeDirection: " + bVar.m + " event: " + motionEvent + " ");
                bVar.n = MotionEvent.obtain(motionEvent);
                bVar.k = false;
                bVar.l = false;
                velocityTracker.clear();
                velocityTracker.addMovement(motionEvent);
                fArr[0] = motionEvent.getRawX();
                fArr[1] = motionEvent.getRawY();
                if (capsuleContainer.i(motionEvent)) {
                    o.t("Capsule", "CapsuleTouchEventHandler", "post performLongPress");
                    capsuleContainer.m(motionEvent);
                    handler.removeCallbacks(xVar);
                    handler.postDelayed(xVar, ViewConfiguration.getLongPressTimeout());
                }
            }
            if (bVar.o) {
                viewGroup.requestDisallowInterceptTouchEvent(true);
            }
            return bVar.o;
        }
        d dVar = bVar.c;
        if (numValueOf != null) {
            z = false;
            if (numValueOf.intValue() == 2) {
                if (!bVar.k && !bVar.l) {
                    velocityTracker.addMovement(motionEvent);
                    float rawX = motionEvent.getRawX() - fArr[0];
                    float rawY = motionEvent.getRawY() - fArr[1];
                    float fAbs = Math.abs(rawX);
                    float f = bVar.f;
                    if (fAbs > f || Math.abs(rawY) > f) {
                        if (bVar.m < 0) {
                            if (Math.tan(0.5235987755982988d) * ((double) Math.abs(rawX)) <= Math.abs(rawY) || !capsuleContainer.e()) {
                                o.t("Capsule", "CapsuleTouchEventHandler", "swipe top or bottom, inject down event, event: " + bVar.n);
                                o.t("Capsule", "CapsuleTouchEventHandler", "swipe top or bottom, inject move event, event: " + motionEvent);
                                dVar.c(bVar.n);
                                dVar.c(motionEvent);
                                i = 1;
                            } else {
                                o.t("Capsule", "CapsuleTouchEventHandler", "swipe left or right, event: " + motionEvent);
                                i = 0;
                            }
                            bVar.m = i;
                        }
                        handler.removeCallbacks(xVar);
                    } else if (motionEvent.getClassification() == 2 && handler.hasCallbacks(xVar)) {
                        handler.removeCallbacks(xVar);
                        xVar.run();
                    }
                    int i2 = bVar.m;
                    if (i2 == 1) {
                        dVar.c(motionEvent);
                        return false;
                    }
                    if (i2 == 0) {
                        int i3 = bVar.h;
                        if (rawX > 0.0f && Math.abs(motionEvent.getRawX() - fArr[0]) > i3) {
                            bVar.l = true;
                            capsuleContainer.l();
                            return false;
                        }
                        if (Math.abs(motionEvent.getRawX() - fArr[0]) > i3) {
                            bVar.l = true;
                            capsuleContainer.k();
                            return false;
                        }
                    }
                }
            }
            return z;
        }
        z = false;
        if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) {
            viewGroup.requestDisallowInterceptTouchEvent(z);
            velocityTracker.addMovement(motionEvent);
            float f2 = PrinterConfigKt.MSG_LEN_MAX;
            float f3 = bVar.i;
            velocityTracker.computeCurrentVelocity(1000, f2 * f3);
            float rawX2 = motionEvent.getRawX() - fArr[0];
            capsuleContainer.n();
            int i4 = bVar.m;
            if (i4 == 1) {
                o.t("Capsule", "CapsuleTouchEventHandler", "swipe top or bottom, inject up or cancel event, event: " + motionEvent);
                dVar.c(motionEvent);
            } else {
                if (i4 != 0 || bVar.l) {
                    if (i4 >= 0 || motionEvent.getAction() != 1 || bVar.k || bVar.l || !capsuleContainer.i(motionEvent) || !capsuleContainer.i(bVar.n) || q.i.D().c.c) {
                        if (bVar.k) {
                            motionEvent2 = null;
                            z2 = true;
                        }
                    } else if (j.b != null || Math.abs(System.currentTimeMillis() - bVar.j) > 200) {
                        bVar.j = System.currentTimeMillis();
                        o.t("Capsule", "CapsuleContainer", "onClickEvent, " + capsuleContainer.m);
                        if (capsuleContainer.m == ContentState.d) {
                            z2 = false;
                        } else {
                            u uVar = capsuleContainer.n;
                            if (uVar != null) {
                                uVar.k(new com.oplus.systemui.plugins.seedling.capsule.ui.model.a(capsuleContainer.l, capsuleContainer.x));
                            }
                            z2 = true;
                        }
                        motionEvent2 = null;
                    }
                    bVar.n = motionEvent2;
                    bVar.m = -1;
                    bVar.k = false;
                    bVar.l = false;
                    handler.removeCallbacks(xVar);
                    if (z2) {
                        return true;
                    }
                    return false;
                }
                if (rawX2 > 0.0f && Math.abs(velocityTracker.getXVelocity()) > f3 * 250.0f) {
                    bVar.l = true;
                    capsuleContainer.l();
                } else if (Math.abs(velocityTracker.getXVelocity()) > f3 * 250.0f) {
                    bVar.l = true;
                    capsuleContainer.k();
                }
            }
            motionEvent2 = null;
            z2 = false;
            bVar.n = motionEvent2;
            bVar.m = -1;
            bVar.k = false;
            bVar.l = false;
            handler.removeCallbacks(xVar);
            if (z2) {
                return true;
            }
            return false;
        }
        return z;
    }

    public final void setTouchEventHandler(e eventHandler) {
        Intrinsics.checkNotNullParameter(eventHandler, "eventHandler");
        this.b = eventHandler;
    }
}
