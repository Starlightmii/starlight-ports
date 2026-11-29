package com.oplus.systemui.plugins.seedling.card.ui.view.touch;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.oplus.systemui.livealert.seedling.origin.x;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.card.ui.view.h;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final a a;
    public float b;
    public float c;
    public float d;
    public float e;
    public WeakReference f;
    public boolean g;
    public boolean h;
    public int i;
    public final Handler j;
    public long k;
    public boolean l;
    public final int m;
    public final x n;
    public h o;

    public b(Context context, a mISimpleTouchListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mISimpleTouchListener, "mISimpleTouchListener");
        this.a = mISimpleTouchListener;
        this.i = -1;
        this.j = new Handler(Looper.getMainLooper());
        this.k = System.currentTimeMillis();
        this.m = ViewConfiguration.get(context).getScaledTouchSlop();
        this.n = new x(23, this);
    }

    public final void a(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("ViewTouchHelper  state: ");
        WeakReference weakReference = this.f;
        pw.println("\tview: " + (weakReference != null ? (View) weakReference.get() : null));
        pw.println("\tinitialX: " + this.b + ", initialY: " + this.c + ", finalX: " + this.d + ", finalY: " + this.e);
        com.heytap.log.a.v("\tswipeGestureSent: ", this.g, pw);
        com.heytap.log.a.v("\tlongPressSent: ", this.h, pw);
        com.heytap.log.a.t("\tswipeDirection: ", this.i, pw);
    }

    public final void b(View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        Handler handler = this.j;
        a aVar = this.a;
        int i = 0;
        x xVar = this.n;
        if (action == 0) {
            this.f = new WeakReference(view);
            this.b = event.getRawX();
            this.c = event.getRawY();
            this.h = false;
            this.g = false;
            this.i = -1;
            this.l = false;
            handler.removeCallbacks(xVar);
            handler.postDelayed(xVar, 500L);
            h hVar = this.o;
            if (hVar != null) {
                hVar.invoke(view, event);
            }
            aVar.i(view, event);
            o.t("CapsuleCard", "ViewTouchHelper", "onTouch, ACTION_DOWN,  initialX: " + this.b + " initialY: " + this.c + " this: " + view);
            return;
        }
        if (action == 1) {
            o.t("CapsuleCard", "ViewTouchHelper", "onTouch, ACTION_UP, this: " + view);
            handler.removeCallbacks(xVar);
            h hVar2 = this.o;
            if (hVar2 != null) {
                hVar2.invoke(view, event);
            }
            i = Math.abs(System.currentTimeMillis() - this.k) > 200 ? 1 : 0;
            if (this.i < 0 && !this.h && !this.g && i != 0) {
                this.k = System.currentTimeMillis();
                if (aVar.z()) {
                    o.t("CapsuleCard", "ViewTouchHelper", "click event");
                    aVar.h(view);
                }
            }
            aVar.j(view);
            this.f = null;
            return;
        }
        if (action != 2) {
            if (action != 3) {
                return;
            }
            o.t("CapsuleCard", "ViewTouchHelper", "onTouch, ACTION_CANCEL, this: " + view);
            handler.removeCallbacks(xVar);
            h hVar3 = this.o;
            if (hVar3 != null) {
                hVar3.invoke(view, event);
            }
            aVar.j(view);
            this.f = null;
            return;
        }
        this.d = event.getRawX();
        float rawY = event.getRawY();
        this.e = rawY;
        float f = this.d - this.b;
        float f2 = rawY - this.c;
        if (!this.l) {
            float fAbs = Math.abs(f);
            float f3 = this.m;
            if (fAbs > f3 || Math.abs(f2) > f3) {
                this.l = true;
            }
        }
        h hVar4 = this.o;
        if (hVar4 != null) {
            hVar4.invoke(view, event);
        }
        aVar.g(view, event);
        if (this.h || this.g) {
            return;
        }
        if (Math.abs(f) > 50.0f || Math.abs(f2) > 50.0f) {
            o.t("Capsule", "ViewTouchHelper", "onTouch, ACTION_MOVE, swipeDirection: " + this.i + ", event: " + event + ", this: " + view);
            if (this.i < 0) {
                if (Math.tan(0.5235987755982988d) * ((double) Math.abs(f)) > Math.abs(f2)) {
                    o.t("Capsule", "ViewTouchHelper", "swipe left or right, event: " + event);
                } else {
                    o.t("Capsule", "ViewTouchHelper", "swipe top or bottom, event: " + event);
                    i = 1;
                }
                this.i = i;
            }
            handler.removeCallbacks(xVar);
        } else if (event.getClassification() == 2 && handler.hasCallbacks(xVar)) {
            o.t("CapsuleCard", "ViewTouchHelper", "deep press, event: " + event);
            handler.removeCallbacks(xVar);
            xVar.run();
        }
        int i2 = this.i;
        if (i2 == 1) {
            if (f2 >= 0.0f) {
                o.t("CapsuleCard", "ViewTouchHelper", "swipe to down");
                this.g = true;
                return;
            } else {
                o.t("CapsuleCard", "ViewTouchHelper", "swipe to up");
                this.g = true;
                aVar.b(view);
                return;
            }
        }
        if (i2 == 0) {
            if (f < 0.0f) {
                o.t("CapsuleCard", "ViewTouchHelper", "swipe to left");
                this.g = true;
                aVar.s(view);
            } else {
                o.t("CapsuleCard", "ViewTouchHelper", "swipe to right");
                this.g = true;
                aVar.w(view);
            }
        }
    }
}
