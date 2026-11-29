package com.coui.appcompat.anim.ability;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.poplist.COUITouchRecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f3209b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i(Object obj, float f3, int i9) {
        this.f3208a = i9;
        this.c = obj;
        this.f3209b = f3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3208a) {
            case 0:
                p this$0 = (p) this.c;
                kotlin.jvm.internal.j.g(this$0, "this$0");
                this$0.d(this.f3209b);
                break;
            case 1:
                COUITouchRecyclerView cOUITouchRecyclerView = (COUITouchRecyclerView) this.c;
                if (cOUITouchRecyclerView.f3869u != null) {
                    cOUITouchRecyclerView.B();
                    s2.a aVar = cOUITouchRecyclerView.f3869u;
                    float f3 = this.f3209b * 10000.0f;
                    s2.h hVar = aVar.f12922e;
                    hVar.b();
                    hVar.f12964g.f(hVar.f12961b);
                    hVar.f12962e = f3;
                    hVar.c = ((Integer) s2.h.f12959j.evaluate(f3 / 10000.0f, 0, Integer.valueOf(hVar.d))).intValue();
                    Drawable drawable = hVar.f12965h;
                    if (drawable != null) {
                        drawable.invalidateSelf();
                    }
                    COUISwitch cOUISwitch = hVar.f12966i;
                    if (cOUISwitch != null) {
                        cOUISwitch.invalidate();
                    }
                    hVar.f12964g.j(f3);
                    hVar.f12964g.k(0.0f);
                    hVar.f12963f = Float.MAX_VALUE;
                    cOUITouchRecyclerView.A = true;
                    break;
                }
                break;
            default:
                View view = (View) this.c;
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        int i9 = (int) ((this.f3209b * view.getContext().getResources().getDisplayMetrics().density) + 0.5f);
                        if (marginLayoutParams.bottomMargin != i9) {
                            marginLayoutParams.bottomMargin = i9;
                            view.setLayoutParams(marginLayoutParams);
                        }
                        break;
                    }
                }
                break;
        }
    }
}
