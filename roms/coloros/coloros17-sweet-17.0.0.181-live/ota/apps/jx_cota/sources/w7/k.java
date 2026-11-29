package w7;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.database.ContentObserver;
import android.os.Handler;
import android.util.Property;
import android.view.View;
import android.widget.LinearLayout;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.anim.t;
import com.oplus.cota.main.activity.GuideActivity;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import okio.BufferedSource;
import okio.Okio;

/* JADX INFO: loaded from: classes.dex */
public final class k extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f10168b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(o oVar, Handler handler, int i7) {
        super(handler);
        this.f10167a = i7;
        this.f10168b = oVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        o oVar;
        Object objA;
        Object objA2;
        final int i7 = 2;
        int i10 = 3;
        final o oVar2 = this.f10168b;
        final int iIntValue = 0;
        switch (this.f10167a) {
            case 0:
                final o oVar3 = this.f10168b;
                String strC = v1.h.c(oVar3.f10182h);
                pa.d.b(oVar3.f10188o, "bootRegPageEnterObserver.onChange, bootRegPage: " + strC + ", pageId: " + oVar3.f10176a);
                if (ka.i.a(strC, oVar3.f10176a)) {
                    pa.d.b(oVar3.f10188o, "bootRegPageEnterObserver.onChange, execute enter animation by setting");
                    pa.d.b(oVar3.f10188o, "executeEnterAnimation, needEnterTransition: " + oVar3.f10180f);
                    if (ka.i.a(oVar3.f10180f, Boolean.TRUE)) {
                        oVar3.B = true;
                        EffectiveAnimationView effectiveAnimationView = oVar3.f10183i;
                        pa.d.b(oVar3.f10188o, "initIconEnterAnimation, needPlayIconAnimation: " + oVar3.G);
                        if (effectiveAnimationView == null || !oVar3.G) {
                            pa.d.q(oVar3.f10188o, "initIconEnterAnimation, param error, return");
                        } else {
                            try {
                                effectiveAnimationView.setProgress(0.0f);
                                effectiveAnimationView.setSpeed(1.5f);
                                effectiveAnimationView.e();
                                objA = effectiveAnimationView;
                            } catch (Throwable th) {
                                objA = ra.i.a(th);
                            }
                            Throwable thA = w9.h.a(objA);
                            if (thA != null) {
                                okio.a.p("initIconEnterAnimation, got an exception: ", thA.getMessage(), oVar3.f10188o);
                            }
                        }
                        GuideActivity guideActivity = oVar3.f10182h;
                        COUITextView cOUITextView = oVar3.j;
                        pa.d.b(oVar3.f10188o, "initTitleEnterAnimation");
                        if (guideActivity == null || cOUITextView == null) {
                            pa.d.q(oVar3.f10188o, "initTitleEnterAnimation, parameter error, return");
                        } else {
                            guideActivity.runOnUiThread(new b(cOUITextView, oVar3, 3));
                        }
                        GuideActivity guideActivity2 = oVar3.f10182h;
                        final View view = oVar3.f10184k;
                        if (guideActivity2 == null || view == null) {
                            pa.d.q(oVar3.f10188o, "initContentEnterAnimation, parameter error, return");
                        } else {
                            final float f2 = com.bumptech.glide.c.k() ? -oVar3.f10196w : oVar3.f10196w;
                            pa.d.b(oVar3.f10188o, "initContentEnterAnimation, startX: " + f2 + ", endX: 0.0");
                            if (f2 != 0.0f) {
                                guideActivity2.runOnUiThread(new Runnable() { // from class: w7.c
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Object objA3;
                                        Object objA4;
                                        Object objA5;
                                        o oVar4 = oVar3;
                                        float f10 = f2;
                                        View view2 = view;
                                        switch (i7) {
                                            case 0:
                                                ka.i.e(oVar4, "this$0");
                                                try {
                                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f, f10);
                                                    x3.b bVar = p.f10200a;
                                                    objectAnimatorOfFloat.setInterpolator(bVar);
                                                    objectAnimatorOfFloat.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_X, 1.0f, 0.9f);
                                                    objectAnimatorOfFloat2.setInterpolator(bVar);
                                                    objectAnimatorOfFloat2.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.9f);
                                                    objectAnimatorOfFloat3.setInterpolator(bVar);
                                                    objectAnimatorOfFloat3.setDuration(350L);
                                                    AnimatorSet animatorSet = new AnimatorSet();
                                                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                                                    animatorSet.addListener(new l(oVar4, 9));
                                                    animatorSet.addListener(new l(oVar4, 8));
                                                    animatorSet.addListener(new l(oVar4, 7));
                                                    animatorSet.start();
                                                    ArrayList arrayList = oVar4.A;
                                                    arrayList.add(objectAnimatorOfFloat);
                                                    arrayList.add(objectAnimatorOfFloat2);
                                                    objA3 = Boolean.valueOf(arrayList.add(objectAnimatorOfFloat3));
                                                } catch (Throwable th2) {
                                                    objA3 = ra.i.a(th2);
                                                }
                                                Throwable thA2 = w9.h.a(objA3);
                                                if (thA2 != null) {
                                                    okio.a.p("initContentReturnAnimation, got an exception: ", thA2.getMessage(), oVar4.f10188o);
                                                }
                                                break;
                                            case 1:
                                                ka.i.e(oVar4, "this$0");
                                                try {
                                                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, f10, 0.0f);
                                                    x3.b bVar2 = p.f10200a;
                                                    objectAnimatorOfFloat4.setInterpolator(bVar2);
                                                    objectAnimatorOfFloat4.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_X, 0.9f, 1.0f);
                                                    objectAnimatorOfFloat5.setInterpolator(bVar2);
                                                    objectAnimatorOfFloat5.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.9f, 1.0f);
                                                    objectAnimatorOfFloat6.setInterpolator(bVar2);
                                                    objectAnimatorOfFloat6.setDuration(350L);
                                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                                    animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                                                    animatorSet2.addListener(new l(oVar4, 6));
                                                    animatorSet2.addListener(new l(oVar4, 5));
                                                    animatorSet2.addListener(new l(oVar4, 4));
                                                    animatorSet2.start();
                                                    ArrayList arrayList2 = oVar4.f10199z;
                                                    arrayList2.add(objectAnimatorOfFloat4);
                                                    arrayList2.add(objectAnimatorOfFloat5);
                                                    objA4 = Boolean.valueOf(arrayList2.add(objectAnimatorOfFloat6));
                                                } catch (Throwable th3) {
                                                    objA4 = ra.i.a(th3);
                                                }
                                                Throwable thA3 = w9.h.a(objA4);
                                                if (thA3 != null) {
                                                    okio.a.p("initContentReenterAnimation, got an exception: ", thA3.getMessage(), oVar4.f10188o);
                                                }
                                                break;
                                            default:
                                                ka.i.e(oVar4, "this$0");
                                                try {
                                                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, f10, 0.0f);
                                                    x3.b bVar3 = p.f10200a;
                                                    objectAnimatorOfFloat7.setInterpolator(bVar3);
                                                    objectAnimatorOfFloat7.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_X, 0.9f, 1.0f);
                                                    objectAnimatorOfFloat8.setInterpolator(bVar3);
                                                    objectAnimatorOfFloat8.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.SCALE_Y, 0.9f, 1.0f);
                                                    objectAnimatorOfFloat9.setInterpolator(bVar3);
                                                    objectAnimatorOfFloat9.setDuration(350L);
                                                    AnimatorSet animatorSet3 = new AnimatorSet();
                                                    animatorSet3.playTogether(objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9);
                                                    animatorSet3.addListener(new l(oVar4, 2));
                                                    animatorSet3.addListener(new l(oVar4, 1));
                                                    animatorSet3.addListener(new l(oVar4, 0));
                                                    animatorSet3.start();
                                                    ArrayList arrayList3 = oVar4.f10197x;
                                                    arrayList3.add(objectAnimatorOfFloat7);
                                                    arrayList3.add(objectAnimatorOfFloat8);
                                                    objA5 = Boolean.valueOf(arrayList3.add(objectAnimatorOfFloat9));
                                                } catch (Throwable th4) {
                                                    objA5 = ra.i.a(th4);
                                                }
                                                Throwable thA4 = w9.h.a(objA5);
                                                if (thA4 != null) {
                                                    okio.a.p("initContentEnterAnimation, got an exception: ", thA4.getMessage(), oVar4.f10188o);
                                                }
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                        GuideActivity guideActivity3 = oVar3.f10182h;
                        final View view2 = oVar3.f10185l;
                        int i11 = oVar3.f10192s;
                        Integer numValueOf = Integer.valueOf(i11);
                        int i12 = oVar3.f10193t;
                        Integer numValueOf2 = Integer.valueOf(i12);
                        Integer num = oVar3.f10187n;
                        pa.d.b(oVar3.f10188o, "initProgressEnterAnimation, lastIndex: " + numValueOf + ", currentIndex: " + numValueOf2 + ", total: " + num);
                        if (guideActivity3 == null || view2 == null) {
                            oVar = oVar3;
                            pa.d.q(oVar.f10188o, "initProgressEnterAnimation, parameter error, return");
                        } else {
                            if (i11 >= i12) {
                                pa.d.q(oVar3.f10188o, "initProgressEnterAnimation, lastIndex >= currentIndex: " + numValueOf2 + ", return");
                            } else if (i12 > num.intValue() - 1) {
                                pa.d.q(oVar3.f10188o, "initProgressEnterAnimation, progressIndex out of bounds, return");
                            } else {
                                final float f10 = com.bumptech.glide.c.k() ? oVar3.f10196w - ((i11 + 1) * oVar3.f10195v) : oVar3.f10195v * i11;
                                float f11 = com.bumptech.glide.c.k() ? oVar3.f10196w - ((i12 + 1) * oVar3.f10195v) : i12 * oVar3.f10195v;
                                pa.d.b(oVar3.f10188o, "initProgressEnterAnimation, startScreenX: " + f10 + ", endScreenX: " + f11);
                                if (f10 != f11) {
                                    final float fI = com.bumptech.glide.c.i(view2) - view2.getTranslationX();
                                    final int i13 = 0;
                                    final float f12 = f11;
                                    oVar = oVar3;
                                    guideActivity3.runOnUiThread(new Runnable() { // from class: w7.f
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            Object objA3;
                                            Object objA4;
                                            float f13 = fI;
                                            float f14 = f10;
                                            o oVar4 = oVar3;
                                            float f15 = f12;
                                            View view3 = view2;
                                            switch (i13) {
                                                case 0:
                                                    ka.i.e(oVar4, "this$0");
                                                    try {
                                                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, (Property<View, Float>) View.TRANSLATION_X, f14 - f13, f15 - f13);
                                                        objectAnimatorOfFloat.setInterpolator(p.f10200a);
                                                        objectAnimatorOfFloat.setDuration(350L);
                                                        objectAnimatorOfFloat.start();
                                                        objA3 = Boolean.valueOf(oVar4.f10197x.add(objectAnimatorOfFloat));
                                                    } catch (Throwable th2) {
                                                        objA3 = ra.i.a(th2);
                                                    }
                                                    Throwable thA2 = w9.h.a(objA3);
                                                    if (thA2 != null) {
                                                        okio.a.p("initProgressEnterAnimation, got an exception: ", thA2.getMessage(), oVar4.f10188o);
                                                    }
                                                    break;
                                                default:
                                                    ka.i.e(oVar4, "this$0");
                                                    try {
                                                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view3, (Property<View, Float>) View.TRANSLATION_X, f14 - f13, f15 - f13);
                                                        objectAnimatorOfFloat2.setInterpolator(p.f10200a);
                                                        objectAnimatorOfFloat2.setDuration(350L);
                                                        objectAnimatorOfFloat2.start();
                                                        objA4 = Boolean.valueOf(oVar4.A.add(objectAnimatorOfFloat2));
                                                    } catch (Throwable th3) {
                                                        objA4 = ra.i.a(th3);
                                                    }
                                                    Throwable thA3 = w9.h.a(objA4);
                                                    if (thA3 != null) {
                                                        okio.a.p("initProgressReturnAnimation, got an exception: ", thA3.getMessage(), oVar4.f10188o);
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                }
                            }
                            oVar = oVar3;
                        }
                        GuideActivity guideActivity4 = oVar.f10182h;
                        LinearLayout linearLayout = oVar.f10186m;
                        if (guideActivity4 == null || linearLayout == null) {
                            pa.d.q(oVar.f10188o, "initNavigationBarEnterAnimation, parameter error, return");
                        } else {
                            float f13 = com.bumptech.glide.c.k() ? -oVar.f10196w : oVar.f10196w;
                            pa.d.b(oVar.f10188o, "initNavigationBarEnterAnimation, startX: " + f13 + ", endX: 0.0");
                            if (f13 != 0.0f) {
                                guideActivity4.runOnUiThread(new d(linearLayout, f13, oVar, 0));
                            }
                        }
                    } else {
                        oVar = oVar3;
                    }
                    oVar.s(oVar.f10182h, this, Boolean.FALSE);
                }
                break;
            case 1:
                String strC2 = v1.h.c(oVar2.f10182h);
                pa.d.b(oVar2.f10188o, "bootRegPageExitObserver.onChange, bootRegPage: " + strC2 + ", pageId: " + oVar2.f10176a);
                if (!ka.i.a(strC2, oVar2.f10176a)) {
                    pa.d.b(oVar2.f10188o, "bootRegPageExitObserver.onChange, execute exit animation by setting");
                    oVar2.f10190q = oVar2.f10176a;
                    if (strC2 == null || sa.m.E(strC2)) {
                        strC2 = oVar2.f10190q;
                    }
                    oVar2.f10191r = strC2;
                    LinkedHashMap linkedHashMap = p.f10201b;
                    Integer num2 = (Integer) linkedHashMap.get(oVar2.f10190q);
                    oVar2.f10193t = num2 != null ? num2.intValue() : 0;
                    Integer num3 = (Integer) linkedHashMap.get(oVar2.f10191r);
                    iIntValue = num3 != null ? num3.intValue() : 0;
                    oVar2.f10194u = iIntValue;
                    pa.d.b(oVar2.f10188o, "bootRegPageExitObserver.onChange, currentPage: " + oVar2.f10190q + ", currentIndex: " + oVar2.f10193t + ", nextPage: " + oVar2.f10191r + ", nextIndex: " + iIntValue);
                    String str = oVar2.f10188o;
                    Boolean bool = oVar2.f10181g;
                    StringBuilder sb = new StringBuilder("executeExitAnimation, needExitTransition: ");
                    sb.append(bool);
                    pa.d.b(str, sb.toString());
                    if (ka.i.a(oVar2.f10181g, Boolean.TRUE)) {
                        oVar2.C = true;
                        GuideActivity guideActivity5 = oVar2.f10182h;
                        COUITextView cOUITextView2 = oVar2.j;
                        pa.d.b(oVar2.f10188o, "initTitleExitAnimation");
                        if (guideActivity5 == null || cOUITextView2 == null) {
                            pa.d.q(oVar2.f10188o, "initTitleExitAnimation, parameter error, return");
                        } else {
                            guideActivity5.runOnUiThread(new b(cOUITextView2, oVar2, 4));
                        }
                        final GuideActivity guideActivity6 = oVar2.f10182h;
                        final View view3 = oVar2.f10184k;
                        if (guideActivity6 == null || view3 == null) {
                            pa.d.q(oVar2.f10188o, "initContentExitAnimation, parameter error, return");
                        } else {
                            final float f14 = com.bumptech.glide.c.k() ? oVar2.f10196w : -oVar2.f10196w;
                            pa.d.b(oVar2.f10188o, "initContentExitAnimation, startX: 0.0, endX: " + f14);
                            if (0.0f != f14) {
                                guideActivity6.runOnUiThread(new Runnable() { // from class: w7.h
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Object objA3;
                                        View view4 = view3;
                                        float f15 = f14;
                                        GuideActivity guideActivity7 = guideActivity6;
                                        o oVar4 = oVar2;
                                        ka.i.e(oVar4, "this$0");
                                        try {
                                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view4, (Property<View, Float>) View.TRANSLATION_X, 0.0f, f15);
                                            x3.b bVar = p.f10200a;
                                            objectAnimatorOfFloat.setInterpolator(bVar);
                                            objectAnimatorOfFloat.setDuration(350L);
                                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view4, (Property<View, Float>) View.SCALE_X, 1.0f, 0.9f);
                                            objectAnimatorOfFloat2.setInterpolator(bVar);
                                            objectAnimatorOfFloat2.setDuration(350L);
                                            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view4, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.9f);
                                            objectAnimatorOfFloat3.setInterpolator(bVar);
                                            objectAnimatorOfFloat3.setDuration(350L);
                                            AnimatorSet animatorSet = new AnimatorSet();
                                            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                                            animatorSet.addListener(new l(oVar4, 3));
                                            animatorSet.addListener(new m(oVar4, guideActivity7, 1));
                                            animatorSet.addListener(new m(oVar4, guideActivity7, 0));
                                            animatorSet.start();
                                            ArrayList arrayList = oVar4.f10198y;
                                            arrayList.add(objectAnimatorOfFloat);
                                            arrayList.add(objectAnimatorOfFloat2);
                                            objA3 = Boolean.valueOf(arrayList.add(objectAnimatorOfFloat3));
                                        } catch (Throwable th2) {
                                            objA3 = ra.i.a(th2);
                                        }
                                        Throwable thA2 = w9.h.a(objA3);
                                        if (thA2 != null) {
                                            okio.a.p("initContentExitAnimation, got an exception: ", thA2.getMessage(), oVar4.f10188o);
                                        }
                                    }
                                });
                            }
                        }
                        GuideActivity guideActivity7 = oVar2.f10182h;
                        LinearLayout linearLayout2 = oVar2.f10186m;
                        if (guideActivity7 == null || linearLayout2 == null) {
                            pa.d.q(oVar2.f10188o, "initNavigationBarExitAnimation, parameter error, return");
                        } else {
                            float f15 = com.bumptech.glide.c.k() ? oVar2.f10196w : -oVar2.f10196w;
                            pa.d.b(oVar2.f10188o, "initNavigationBarExitAnimation, startX: 0.0, endX: " + f15);
                            if (0.0f != f15) {
                                guideActivity7.runOnUiThread(new d(linearLayout2, f15, oVar2, i7));
                            }
                        }
                    }
                    oVar2.s(oVar2.f10182h, this, Boolean.FALSE);
                }
                break;
            case 2:
                String strC3 = v1.h.c(oVar2.f10182h);
                pa.d.b(oVar2.f10188o, "bootRegPageReenterObserver.onChange, bootRegPage: " + strC3 + ", pageId: " + oVar2.f10176a);
                if (ka.i.a(strC3, oVar2.f10176a)) {
                    pa.d.b(oVar2.f10188o, "bootRegPageReenterObserver.onChange, execute reenter animation by setting");
                    pa.d.b(oVar2.f10188o, "executeReenterAnimation, needExitTransition: " + oVar2.f10181g);
                    if (ka.i.a(oVar2.f10181g, Boolean.TRUE)) {
                        oVar2.D = true;
                        GuideActivity guideActivity8 = oVar2.f10182h;
                        COUITextView cOUITextView3 = oVar2.j;
                        pa.d.b(oVar2.f10188o, "initTitleReenterAnimation");
                        if (guideActivity8 == null || cOUITextView3 == null) {
                            pa.d.q(oVar2.f10188o, "initTitleReenterAnimation, parameter error, return");
                        } else {
                            guideActivity8.runOnUiThread(new b(cOUITextView3, oVar2, 1));
                        }
                        GuideActivity guideActivity9 = oVar2.f10182h;
                        final View view4 = oVar2.f10184k;
                        if (guideActivity9 == null || view4 == null) {
                            pa.d.q(oVar2.f10188o, "initContentReenterAnimation, parameter error, return");
                        } else {
                            final float f16 = com.bumptech.glide.c.k() ? oVar2.f10196w : -oVar2.f10196w;
                            pa.d.b(oVar2.f10188o, "initContentReenterAnimation, startX: " + f16 + ", endX: 0.0");
                            if (f16 != 0.0f) {
                                final int i14 = 1;
                                guideActivity9.runOnUiThread(new Runnable() { // from class: w7.c
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Object objA3;
                                        Object objA4;
                                        Object objA5;
                                        o oVar4 = oVar2;
                                        float f17 = f16;
                                        View view5 = view4;
                                        switch (i14) {
                                            case 0:
                                                ka.i.e(oVar4, "this$0");
                                                try {
                                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view5, (Property<View, Float>) View.TRANSLATION_X, 0.0f, f17);
                                                    x3.b bVar = p.f10200a;
                                                    objectAnimatorOfFloat.setInterpolator(bVar);
                                                    objectAnimatorOfFloat.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view5, (Property<View, Float>) View.SCALE_X, 1.0f, 0.9f);
                                                    objectAnimatorOfFloat2.setInterpolator(bVar);
                                                    objectAnimatorOfFloat2.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view5, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.9f);
                                                    objectAnimatorOfFloat3.setInterpolator(bVar);
                                                    objectAnimatorOfFloat3.setDuration(350L);
                                                    AnimatorSet animatorSet = new AnimatorSet();
                                                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                                                    animatorSet.addListener(new l(oVar4, 9));
                                                    animatorSet.addListener(new l(oVar4, 8));
                                                    animatorSet.addListener(new l(oVar4, 7));
                                                    animatorSet.start();
                                                    ArrayList arrayList = oVar4.A;
                                                    arrayList.add(objectAnimatorOfFloat);
                                                    arrayList.add(objectAnimatorOfFloat2);
                                                    objA3 = Boolean.valueOf(arrayList.add(objectAnimatorOfFloat3));
                                                } catch (Throwable th2) {
                                                    objA3 = ra.i.a(th2);
                                                }
                                                Throwable thA2 = w9.h.a(objA3);
                                                if (thA2 != null) {
                                                    okio.a.p("initContentReturnAnimation, got an exception: ", thA2.getMessage(), oVar4.f10188o);
                                                }
                                                break;
                                            case 1:
                                                ka.i.e(oVar4, "this$0");
                                                try {
                                                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view5, (Property<View, Float>) View.TRANSLATION_X, f17, 0.0f);
                                                    x3.b bVar2 = p.f10200a;
                                                    objectAnimatorOfFloat4.setInterpolator(bVar2);
                                                    objectAnimatorOfFloat4.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view5, (Property<View, Float>) View.SCALE_X, 0.9f, 1.0f);
                                                    objectAnimatorOfFloat5.setInterpolator(bVar2);
                                                    objectAnimatorOfFloat5.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view5, (Property<View, Float>) View.SCALE_Y, 0.9f, 1.0f);
                                                    objectAnimatorOfFloat6.setInterpolator(bVar2);
                                                    objectAnimatorOfFloat6.setDuration(350L);
                                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                                    animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                                                    animatorSet2.addListener(new l(oVar4, 6));
                                                    animatorSet2.addListener(new l(oVar4, 5));
                                                    animatorSet2.addListener(new l(oVar4, 4));
                                                    animatorSet2.start();
                                                    ArrayList arrayList2 = oVar4.f10199z;
                                                    arrayList2.add(objectAnimatorOfFloat4);
                                                    arrayList2.add(objectAnimatorOfFloat5);
                                                    objA4 = Boolean.valueOf(arrayList2.add(objectAnimatorOfFloat6));
                                                } catch (Throwable th3) {
                                                    objA4 = ra.i.a(th3);
                                                }
                                                Throwable thA3 = w9.h.a(objA4);
                                                if (thA3 != null) {
                                                    okio.a.p("initContentReenterAnimation, got an exception: ", thA3.getMessage(), oVar4.f10188o);
                                                }
                                                break;
                                            default:
                                                ka.i.e(oVar4, "this$0");
                                                try {
                                                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view5, (Property<View, Float>) View.TRANSLATION_X, f17, 0.0f);
                                                    x3.b bVar3 = p.f10200a;
                                                    objectAnimatorOfFloat7.setInterpolator(bVar3);
                                                    objectAnimatorOfFloat7.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view5, (Property<View, Float>) View.SCALE_X, 0.9f, 1.0f);
                                                    objectAnimatorOfFloat8.setInterpolator(bVar3);
                                                    objectAnimatorOfFloat8.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(view5, (Property<View, Float>) View.SCALE_Y, 0.9f, 1.0f);
                                                    objectAnimatorOfFloat9.setInterpolator(bVar3);
                                                    objectAnimatorOfFloat9.setDuration(350L);
                                                    AnimatorSet animatorSet3 = new AnimatorSet();
                                                    animatorSet3.playTogether(objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9);
                                                    animatorSet3.addListener(new l(oVar4, 2));
                                                    animatorSet3.addListener(new l(oVar4, 1));
                                                    animatorSet3.addListener(new l(oVar4, 0));
                                                    animatorSet3.start();
                                                    ArrayList arrayList3 = oVar4.f10197x;
                                                    arrayList3.add(objectAnimatorOfFloat7);
                                                    arrayList3.add(objectAnimatorOfFloat8);
                                                    objA5 = Boolean.valueOf(arrayList3.add(objectAnimatorOfFloat9));
                                                } catch (Throwable th4) {
                                                    objA5 = ra.i.a(th4);
                                                }
                                                Throwable thA4 = w9.h.a(objA5);
                                                if (thA4 != null) {
                                                    okio.a.p("initContentEnterAnimation, got an exception: ", thA4.getMessage(), oVar4.f10188o);
                                                }
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                        GuideActivity guideActivity10 = oVar2.f10182h;
                        LinearLayout linearLayout3 = oVar2.f10186m;
                        if (guideActivity10 == null || linearLayout3 == null) {
                            pa.d.q(oVar2.f10188o, "initNavigationBarReenterAnimation, parameter error, return");
                        } else {
                            float f17 = com.bumptech.glide.c.k() ? oVar2.f10196w : -oVar2.f10196w;
                            pa.d.b(oVar2.f10188o, "initNavigationBarReenterAnimation, startX: " + f17 + ", endX: 0.0");
                            if (f17 != 0.0f) {
                                guideActivity10.runOnUiThread(new d(linearLayout3, f17, oVar2, i10));
                            }
                        }
                    }
                    oVar2.s(oVar2.f10182h, this, Boolean.FALSE);
                }
                break;
            default:
                final o oVar4 = this.f10168b;
                String strC4 = v1.h.c(oVar4.f10182h);
                pa.d.b(oVar4.f10188o, "bootRegPageReturnObserver.onChange, bootRegPage: " + strC4 + ", pageId: " + oVar4.f10176a);
                if (!ka.i.a(strC4, oVar4.f10176a)) {
                    pa.d.b(oVar4.f10188o, "bootRegPageReturnObserver.onChange, execute return animation by setting");
                    oVar4.f10190q = oVar4.f10176a;
                    if (strC4 == null || sa.m.E(strC4)) {
                        strC4 = oVar4.f10190q;
                    }
                    oVar4.f10189p = strC4;
                    LinkedHashMap linkedHashMap2 = p.f10201b;
                    Integer num4 = (Integer) linkedHashMap2.get(oVar4.f10190q);
                    oVar4.f10193t = num4 != null ? num4.intValue() : 0;
                    Integer num5 = (Integer) linkedHashMap2.get(oVar4.f10189p);
                    int iIntValue2 = num5 != null ? num5.intValue() : 0;
                    oVar4.f10192s = iIntValue2;
                    pa.d.b(oVar4.f10188o, "bootRegPageExitObserver.onChange, lastPage: " + oVar4.f10189p + ", lastIndex: " + iIntValue2 + ", currentPage: " + oVar4.f10190q + ", currentIndex: " + oVar4.f10193t);
                    String str2 = oVar4.f10188o;
                    Boolean bool2 = oVar4.f10180f;
                    StringBuilder sb2 = new StringBuilder("ReturnTransition.onTransitionEnd, needEnterTransition: ");
                    sb2.append(bool2);
                    pa.d.b(str2, sb2.toString());
                    Boolean bool3 = oVar4.f10180f;
                    Boolean bool4 = Boolean.TRUE;
                    if (ka.i.a(bool3, bool4)) {
                        GuideActivity guideActivity11 = oVar4.f10182h;
                        pa.d.b(oVar4.f10188o, "setViewVisible, visibility: " + ((Object) 0));
                        if (guideActivity11 != null) {
                            guideActivity11.runOnUiThread(new g(oVar4, 1));
                        }
                        EffectiveAnimationView effectiveAnimationView2 = oVar4.f10183i;
                        pa.d.b(oVar4.f10188o, "initIconReturnAnimation");
                        if (effectiveAnimationView2 != null && ka.i.a(oVar4.f10179e, bool4) && ka.i.a(oVar4.f10180f, bool4)) {
                            try {
                                String strD = oVar4.d(oVar4.f10189p, oVar4.f10190q);
                                if (strD == null || sa.m.E(strD)) {
                                    pa.d.q(oVar4.f10188o, "initIconReturnAnimation, getIconAnimationRes failed, return");
                                } else {
                                    HashMap map = t.f5229a;
                                    BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(new ByteArrayInputStream(strD.getBytes())));
                                    String[] strArr = t7.a.f9409e;
                                    com.oplus.anim.a aVar = (com.oplus.anim.a) t.d(new t7.b(bufferedSourceBuffer), null, true).f5209a;
                                    if (aVar == null) {
                                        pa.d.q(oVar4.f10188o, "initIconReturnAnimation, composition is null, return");
                                    } else {
                                        effectiveAnimationView2.setComposition(aVar);
                                        effectiveAnimationView2.setProgress(1.0f);
                                        effectiveAnimationView2.setSpeed(-1.5f);
                                        effectiveAnimationView2.e();
                                        objA2 = effectiveAnimationView2;
                                        Throwable thA2 = w9.h.a(objA2);
                                        if (thA2 != null) {
                                            okio.a.p("initIconReturnAnimation, got an exception: ", thA2.getMessage(), oVar4.f10188o);
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                objA2 = ra.i.a(th2);
                            }
                        } else {
                            pa.d.q(oVar4.f10188o, "initIconReturnAnimation, parameter error, return");
                        }
                        GuideActivity guideActivity12 = oVar4.f10182h;
                        COUITextView cOUITextView4 = oVar4.j;
                        pa.d.b(oVar4.f10188o, "initTitleReturnAnimation");
                        if (guideActivity12 == null || cOUITextView4 == null) {
                            pa.d.q(oVar4.f10188o, "initTitleReturnAnimation, parameter error, return");
                        } else {
                            guideActivity12.runOnUiThread(new b(cOUITextView4, oVar4, 0));
                        }
                        GuideActivity guideActivity13 = oVar4.f10182h;
                        final View view5 = oVar4.f10184k;
                        if (guideActivity13 == null || view5 == null) {
                            pa.d.q(oVar4.f10188o, "initContentReturnAnimation, parameter error, return");
                        } else {
                            final float f18 = com.bumptech.glide.c.k() ? -oVar4.f10196w : oVar4.f10196w;
                            pa.d.b(oVar4.f10188o, "initContentReturnAnimation, startX: 0.0, endX: " + f18);
                            if (0.0f != f18) {
                                guideActivity13.runOnUiThread(new Runnable() { // from class: w7.c
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Object objA3;
                                        Object objA4;
                                        Object objA5;
                                        o oVar5 = oVar4;
                                        float f19 = f18;
                                        View view6 = view5;
                                        switch (iIntValue) {
                                            case 0:
                                                ka.i.e(oVar5, "this$0");
                                                try {
                                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.TRANSLATION_X, 0.0f, f19);
                                                    x3.b bVar = p.f10200a;
                                                    objectAnimatorOfFloat.setInterpolator(bVar);
                                                    objectAnimatorOfFloat.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.SCALE_X, 1.0f, 0.9f);
                                                    objectAnimatorOfFloat2.setInterpolator(bVar);
                                                    objectAnimatorOfFloat2.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.SCALE_Y, 1.0f, 0.9f);
                                                    objectAnimatorOfFloat3.setInterpolator(bVar);
                                                    objectAnimatorOfFloat3.setDuration(350L);
                                                    AnimatorSet animatorSet = new AnimatorSet();
                                                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                                                    animatorSet.addListener(new l(oVar5, 9));
                                                    animatorSet.addListener(new l(oVar5, 8));
                                                    animatorSet.addListener(new l(oVar5, 7));
                                                    animatorSet.start();
                                                    ArrayList arrayList = oVar5.A;
                                                    arrayList.add(objectAnimatorOfFloat);
                                                    arrayList.add(objectAnimatorOfFloat2);
                                                    objA3 = Boolean.valueOf(arrayList.add(objectAnimatorOfFloat3));
                                                } catch (Throwable th3) {
                                                    objA3 = ra.i.a(th3);
                                                }
                                                Throwable thA3 = w9.h.a(objA3);
                                                if (thA3 != null) {
                                                    okio.a.p("initContentReturnAnimation, got an exception: ", thA3.getMessage(), oVar5.f10188o);
                                                }
                                                break;
                                            case 1:
                                                ka.i.e(oVar5, "this$0");
                                                try {
                                                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.TRANSLATION_X, f19, 0.0f);
                                                    x3.b bVar2 = p.f10200a;
                                                    objectAnimatorOfFloat4.setInterpolator(bVar2);
                                                    objectAnimatorOfFloat4.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.SCALE_X, 0.9f, 1.0f);
                                                    objectAnimatorOfFloat5.setInterpolator(bVar2);
                                                    objectAnimatorOfFloat5.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.SCALE_Y, 0.9f, 1.0f);
                                                    objectAnimatorOfFloat6.setInterpolator(bVar2);
                                                    objectAnimatorOfFloat6.setDuration(350L);
                                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                                    animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                                                    animatorSet2.addListener(new l(oVar5, 6));
                                                    animatorSet2.addListener(new l(oVar5, 5));
                                                    animatorSet2.addListener(new l(oVar5, 4));
                                                    animatorSet2.start();
                                                    ArrayList arrayList2 = oVar5.f10199z;
                                                    arrayList2.add(objectAnimatorOfFloat4);
                                                    arrayList2.add(objectAnimatorOfFloat5);
                                                    objA4 = Boolean.valueOf(arrayList2.add(objectAnimatorOfFloat6));
                                                } catch (Throwable th4) {
                                                    objA4 = ra.i.a(th4);
                                                }
                                                Throwable thA4 = w9.h.a(objA4);
                                                if (thA4 != null) {
                                                    okio.a.p("initContentReenterAnimation, got an exception: ", thA4.getMessage(), oVar5.f10188o);
                                                }
                                                break;
                                            default:
                                                ka.i.e(oVar5, "this$0");
                                                try {
                                                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.TRANSLATION_X, f19, 0.0f);
                                                    x3.b bVar3 = p.f10200a;
                                                    objectAnimatorOfFloat7.setInterpolator(bVar3);
                                                    objectAnimatorOfFloat7.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.SCALE_X, 0.9f, 1.0f);
                                                    objectAnimatorOfFloat8.setInterpolator(bVar3);
                                                    objectAnimatorOfFloat8.setDuration(350L);
                                                    ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(view6, (Property<View, Float>) View.SCALE_Y, 0.9f, 1.0f);
                                                    objectAnimatorOfFloat9.setInterpolator(bVar3);
                                                    objectAnimatorOfFloat9.setDuration(350L);
                                                    AnimatorSet animatorSet3 = new AnimatorSet();
                                                    animatorSet3.playTogether(objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9);
                                                    animatorSet3.addListener(new l(oVar5, 2));
                                                    animatorSet3.addListener(new l(oVar5, 1));
                                                    animatorSet3.addListener(new l(oVar5, 0));
                                                    animatorSet3.start();
                                                    ArrayList arrayList3 = oVar5.f10197x;
                                                    arrayList3.add(objectAnimatorOfFloat7);
                                                    arrayList3.add(objectAnimatorOfFloat8);
                                                    objA5 = Boolean.valueOf(arrayList3.add(objectAnimatorOfFloat9));
                                                } catch (Throwable th5) {
                                                    objA5 = ra.i.a(th5);
                                                }
                                                Throwable thA5 = w9.h.a(objA5);
                                                if (thA5 != null) {
                                                    okio.a.p("initContentEnterAnimation, got an exception: ", thA5.getMessage(), oVar5.f10188o);
                                                }
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                        GuideActivity guideActivity14 = oVar4.f10182h;
                        final View view6 = oVar4.f10185l;
                        int i15 = oVar4.f10192s;
                        Integer numValueOf3 = Integer.valueOf(i15);
                        int i16 = oVar4.f10193t;
                        Integer numValueOf4 = Integer.valueOf(i16);
                        Integer num6 = oVar4.f10187n;
                        pa.d.b(oVar4.f10188o, "initProgressReturnAnimation, lastIndex: " + numValueOf3 + ", currentIndex: " + numValueOf4 + ", total: " + num6);
                        if (guideActivity14 == null || view6 == null) {
                            pa.d.q(oVar4.f10188o, "initProgressReturnAnimation, parameter error, return");
                        } else if (i15 >= i16) {
                            pa.d.q(oVar4.f10188o, "initProgressReturnAnimation, lastIndex >= currentIndex: " + numValueOf4 + ", return");
                        } else if (i16 > num6.intValue() - 1) {
                            pa.d.q(oVar4.f10188o, "initProgressReturnAnimation, progressIndex out of bounds, return");
                        } else {
                            float f19 = com.bumptech.glide.c.k() ? oVar4.f10196w - ((i16 + 1) * oVar4.f10195v) : i16 * oVar4.f10195v;
                            float f20 = com.bumptech.glide.c.k() ? oVar4.f10196w - ((i15 + 1) * oVar4.f10195v) : oVar4.f10195v * i15;
                            pa.d.b(oVar4.f10188o, "initProgressReturnAnimation, startScreenX: " + f19 + ", endScreenX: " + f20);
                            if (f19 != f20) {
                                final float fI2 = com.bumptech.glide.c.i(view6) - view6.getTranslationX();
                                final int i17 = 1;
                                final float f21 = f19;
                                final float f22 = f20;
                                guideActivity14.runOnUiThread(new Runnable() { // from class: w7.f
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Object objA3;
                                        Object objA4;
                                        float f110 = fI2;
                                        float f111 = f21;
                                        o oVar5 = oVar4;
                                        float f112 = f22;
                                        View view7 = view6;
                                        switch (i17) {
                                            case 0:
                                                ka.i.e(oVar5, "this$0");
                                                try {
                                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view7, (Property<View, Float>) View.TRANSLATION_X, f111 - f110, f112 - f110);
                                                    objectAnimatorOfFloat.setInterpolator(p.f10200a);
                                                    objectAnimatorOfFloat.setDuration(350L);
                                                    objectAnimatorOfFloat.start();
                                                    objA3 = Boolean.valueOf(oVar5.f10197x.add(objectAnimatorOfFloat));
                                                } catch (Throwable th3) {
                                                    objA3 = ra.i.a(th3);
                                                }
                                                Throwable thA3 = w9.h.a(objA3);
                                                if (thA3 != null) {
                                                    okio.a.p("initProgressEnterAnimation, got an exception: ", thA3.getMessage(), oVar5.f10188o);
                                                }
                                                break;
                                            default:
                                                ka.i.e(oVar5, "this$0");
                                                try {
                                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view7, (Property<View, Float>) View.TRANSLATION_X, f111 - f110, f112 - f110);
                                                    objectAnimatorOfFloat2.setInterpolator(p.f10200a);
                                                    objectAnimatorOfFloat2.setDuration(350L);
                                                    objectAnimatorOfFloat2.start();
                                                    objA4 = Boolean.valueOf(oVar5.A.add(objectAnimatorOfFloat2));
                                                } catch (Throwable th4) {
                                                    objA4 = ra.i.a(th4);
                                                }
                                                Throwable thA4 = w9.h.a(objA4);
                                                if (thA4 != null) {
                                                    okio.a.p("initProgressReturnAnimation, got an exception: ", thA4.getMessage(), oVar5.f10188o);
                                                }
                                                break;
                                        }
                                    }
                                });
                            }
                        }
                        GuideActivity guideActivity15 = oVar4.f10182h;
                        LinearLayout linearLayout4 = oVar4.f10186m;
                        if (guideActivity15 == null || linearLayout4 == null) {
                            pa.d.q(oVar4.f10188o, "initNavigationBarReturnAnimation, parameter error, return");
                        } else {
                            float f23 = com.bumptech.glide.c.k() ? -oVar4.f10196w : oVar4.f10196w;
                            pa.d.b(oVar4.f10188o, "initNavigationBarReturnAnimation, startX: 0.0, endX: " + f23);
                            if (0.0f != f23) {
                                guideActivity15.runOnUiThread(new d(oVar4, linearLayout4, f23));
                            }
                        }
                    }
                    oVar4.s(oVar4.f10182h, this, Boolean.FALSE);
                }
                break;
        }
    }
}
