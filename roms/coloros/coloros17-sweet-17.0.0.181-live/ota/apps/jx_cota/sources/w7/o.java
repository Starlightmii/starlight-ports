package w7;

import android.animation.Animator;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.activity.q;
import androidx.appcompat.app.t;
import androidx.lifecycle.u;
import b4.s;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.boot.ui.R$dimen;
import com.oplus.boot.ui.R$drawable;
import com.oplus.cota.main.activity.GuideActivity;
import com.oplus.wrapper.os.SystemProperties;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import okio.BufferedSource;
import okio.Okio;
import okio.a;
import pa.d;
import ra.i;
import w7.o;
import w9.h;
import w9.k;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f10176a;
    public Boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f10179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f10180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f10181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final GuideActivity f10182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EffectiveAnimationView f10183i;
    public COUITextView j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f10184k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f10185l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LinearLayout f10186m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f10189p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f10190q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f10191r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f10192s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f10193t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10194u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f10195v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f10196w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10177b = "com.coloros.bootreg";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10178c = "com.coloros.bootreg.wizard.NEXT";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Integer f10187n = 7;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f10188o = "TransitionAnimationController";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ArrayList f10197x = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ArrayList f10198y = new ArrayList();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ArrayList f10199z = new ArrayList();
    public final ArrayList A = new ArrayList();
    public boolean F = true;
    public boolean G = true;
    public final i I = new ViewTreeObserver.OnPreDrawListener() { // from class: w7.i
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            o oVar = this.f10165a;
            ka.i.e(oVar, "this$0");
            pa.d.b(oVar.f10188o, "preDrawListener.onPreDraw");
            if (!oVar.H && !ka.i.a(v1.h.c(oVar.f10182h), oVar.f10176a)) {
                v1.h.o(oVar.f10182h, oVar.f10176a);
            }
            oVar.w(oVar.f10182h, Boolean.FALSE);
            return true;
        }
    };
    public final j J = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: w7.j
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            Object objA;
            o oVar = this.f10166a;
            ka.i.e(oVar, "this$0");
            try {
                float fH = com.bumptech.glide.c.h(oVar.f10182h);
                pa.d.b(oVar.f10188o, "globalLayoutListener.onGlobalLayout, screenWidth: " + oVar.f10196w + ", currentScreenWidth: " + fH);
                float f2 = oVar.f10196w;
                if (f2 != 0.0f && f2 != fH) {
                    oVar.f10196w = fH;
                    oVar.H = true;
                    oVar.m(oVar.f10182h, oVar.f10185l, oVar.f10187n);
                }
                objA = w9.k.f10214a;
            } catch (Throwable th) {
                objA = ra.i.a(th);
            }
            Throwable thA = w9.h.a(objA);
            if (thA != null) {
                okio.a.p("globalLayoutListener.onGlobalLayout, got an exception: ", thA.getMessage(), oVar.f10188o);
            }
        }
    };
    public final k K = new k(this, new Handler(), 0);
    public final k L = new k(this, new Handler(), 1);
    public final k M = new k(this, new Handler(), 2);
    public final k N = new k(this, new Handler(), 3);
    public final a8.a O = new a8.a(4, this);

    /* JADX WARN: Type inference failed for: r0v10, types: [w7.i] */
    /* JADX WARN: Type inference failed for: r0v11, types: [w7.j] */
    public o(GuideActivity guideActivity) {
        this.f10182h = guideActivity;
    }

    public final void a(final GuideActivity guideActivity) {
        Object objA;
        pa.d.b(this.f10188o, "addActivityObserver");
        if (guideActivity == null) {
            pa.d.q(this.f10188o, "addActivityObserver, param error, return");
            return;
        }
        try {
            guideActivity.getLifecycle().a(new androidx.lifecycle.e() { // from class: com.oplus.boot.ui.transition.TransitionAnimationController$addActivityObserver$1$1
                @Override // androidx.lifecycle.e
                public final void onDestroy(u uVar) {
                    Object objA2;
                    o oVar = this.f5243a;
                    d.b(oVar.f10188o, "addActivityObserver.onDestroy");
                    GuideActivity guideActivity2 = guideActivity;
                    try {
                        Boolean bool = Boolean.FALSE;
                        oVar.t(guideActivity2, bool);
                        oVar.r(guideActivity2, bool);
                        oVar.s(guideActivity2, oVar.K, bool);
                        oVar.s(guideActivity2, oVar.L, bool);
                        oVar.s(guideActivity2, oVar.N, bool);
                        oVar.s(guideActivity2, oVar.M, bool);
                        guideActivity2.getLifecycle().b(this);
                        objA2 = k.f10214a;
                    } catch (Throwable th) {
                        objA2 = i.a(th);
                    }
                    Throwable thA = h.a(objA2);
                    if (thA != null) {
                        a.p("addActivityObserver.onDestroy, got an exception: ", thA.getMessage(), oVar.f10188o);
                    }
                }

                @Override // androidx.lifecycle.e
                public final void onPause(u uVar) {
                    d.b(this.f5243a.f10188o, "addActivityObserver.onPause");
                }

                @Override // androidx.lifecycle.e
                public final void onResume(u uVar) {
                    o oVar = this.f5243a;
                    d.b(oVar.f10188o, "addActivityObserver.onResume");
                    Boolean bool = oVar.f10179e;
                    Boolean bool2 = Boolean.TRUE;
                    if (ka.i.a(bool, bool2) && ka.i.a(oVar.f10181g, bool2) && oVar.C && !oVar.D) {
                        oVar.b();
                    }
                    oVar.C = false;
                    oVar.D = false;
                    if (oVar.H) {
                        return;
                    }
                    GuideActivity guideActivity2 = guideActivity;
                    if (ka.i.a(v1.h.c(guideActivity2), oVar.f10176a)) {
                        return;
                    }
                    v1.h.o(guideActivity2, oVar.f10176a);
                }

                @Override // androidx.lifecycle.e
                public final void onStart(u uVar) {
                    d.b(this.f5243a.f10188o, "addActivityObserver.onStart");
                }

                @Override // androidx.lifecycle.e
                public final void onStop(u uVar) {
                    GuideActivity guideActivity2;
                    Window window;
                    View decorView;
                    o oVar = this.f5243a;
                    d.b(oVar.f10188o, "addActivityObserver.onStop");
                    if (!oVar.E || (window = (guideActivity2 = guideActivity).getWindow()) == null || (decorView = window.getDecorView()) == null) {
                        return;
                    }
                    decorView.postDelayed(new t(18, oVar, guideActivity2), 350L);
                }
            });
            objA = w9.k.f10214a;
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("addActivityObserver, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }

    public final void b() {
        pa.d.b(this.f10188o, "clearTransition");
        pa.d.b(this.f10188o, "clearAnimation");
        ArrayList arrayList = this.f10197x;
        int size = arrayList.size();
        int i7 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Animator animator = (Animator) obj;
            animator.pause();
            animator.cancel();
        }
        ArrayList arrayList2 = this.f10198y;
        int size2 = arrayList2.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList2.get(i11);
            i11++;
            Animator animator2 = (Animator) obj2;
            animator2.pause();
            animator2.cancel();
        }
        ArrayList arrayList3 = this.f10199z;
        int size3 = arrayList3.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj3 = arrayList3.get(i12);
            i12++;
            Animator animator3 = (Animator) obj3;
            animator3.pause();
            animator3.cancel();
        }
        ArrayList arrayList4 = this.A;
        int size4 = arrayList4.size();
        while (i7 < size4) {
            Object obj4 = arrayList4.get(i7);
            i7++;
            Animator animator4 = (Animator) obj4;
            animator4.pause();
            animator4.cancel();
        }
        GuideActivity guideActivity = this.f10182h;
        if (guideActivity != null) {
            guideActivity.runOnUiThread(new g(this, 0));
        }
    }

    public final void c(GuideActivity guideActivity) {
        Object objA;
        if (guideActivity == null) {
            pa.d.q(this.f10188o, "finishActivity, parameter error, return");
            return;
        }
        try {
            if (guideActivity.isFinishing() || guideActivity.isDestroyed()) {
                pa.d.q(this.f10188o, "finishActivity failed");
            } else {
                guideActivity.finish();
                pa.d.b(this.f10188o, "finishActivity success");
            }
            objA = w9.k.f10214a;
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("finishActivity, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }

    public final String d(String str, String str2) {
        if (str == null || sa.m.E(str) || str2 == null || sa.m.E(str2)) {
            pa.d.q(this.f10188o, "getIconAnimationRes, param error, return");
            return null;
        }
        if (str.equals(str2)) {
            pa.d.q(this.f10188o, "getIconAnimationRes, fromPage == toPage: " + str2 + ", return");
            return null;
        }
        try {
            String str3 = str + "_to_" + str2 + ".json";
            String str4 = "my_stock/etc/bootreg/icon/" + str3;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(str4)), sa.a.f9101a), 8192);
            try {
                StringWriter stringWriter = new StringWriter();
                char[] cArr = new char[8192];
                for (int i7 = bufferedReader.read(cArr); i7 >= 0; i7 = bufferedReader.read(cArr)) {
                    stringWriter.write(cArr, 0, i7);
                }
                String string = stringWriter.toString();
                ka.i.d(string, "toString(...)");
                bufferedReader.close();
                pa.d.b(this.f10188o, "getIconAnimationRes success, fileName: " + str3 + ", filePath: " + str4);
                return string;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    x1.j.b(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Throwable thA = w9.h.a(ra.i.a(th3));
            if (thA != null) {
                okio.a.p("getIconAnimationRes, got an exception: ", thA.getMessage(), this.f10188o);
            }
            return null;
        }
    }

    public final void e() {
        Object objA;
        Object objA2 = w9.k.f10214a;
        pa.d.f8304i = false;
        try {
            pa.d.f8304i = SystemProperties.getBoolean("persist.sys.assert.panic", false);
            objA = objA2;
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        if (w9.h.a(objA) != null) {
            Log.e("OplusBootRegUISDK_1.0.2: ", "updateLevel got an exception");
        }
        if (this.f10182h == null) {
            pa.d.q(this.f10188o, "initAnimation, activity is null, return");
            return;
        }
        pa.d.b(this.f10188o, "initAnimation, needShow: true");
        try {
            i(this.f10182h);
            l(this.f10182h);
            Boolean bool = Boolean.TRUE;
            a(this.f10182h);
            this.f10196w = com.bumptech.glide.c.h(this.f10182h);
            m(this.f10182h, this.f10185l, this.f10187n);
            j(this.f10182h, this.f10183i);
            t(this.f10182h, bool);
            if (ka.i.a(this.f10179e, bool) && ka.i.a(this.f10180f, bool) && !this.H) {
                s(this.f10182h, this.K, bool);
            }
            if (!this.H) {
                w(this.f10182h, bool);
            }
            if (!ka.i.a(this.f10179e, bool)) {
                pa.d.q(this.f10188o, "initAnimation, needTransition: " + this.f10179e + ", return");
                return;
            }
            p();
            g();
            h();
            n();
            o();
            Throwable thA = w9.h.a(objA2);
            if (thA != null) {
                okio.a.p("initAnimation, got an exception: ", thA.getMessage(), this.f10188o);
            }
        } catch (Throwable th2) {
            objA2 = ra.i.a(th2);
        }
    }

    public final void f(GuideActivity guideActivity, View view) {
        float f2;
        pa.d.b(this.f10188o, "initContent");
        if (guideActivity == null || view == null) {
            pa.d.q(this.f10188o, "initContent, parameter error, return");
            return;
        }
        Boolean bool = this.f10179e;
        Boolean bool2 = Boolean.TRUE;
        if (ka.i.a(bool, bool2) && ka.i.a(this.f10180f, bool2)) {
            f2 = com.bumptech.glide.c.k() ? -this.f10196w : this.f10196w;
        } else {
            f2 = 0.0f;
        }
        guideActivity.runOnUiThread(new e(view, f2, 1));
    }

    public final void g() {
        Object objA;
        pa.d.b(this.f10188o, "initEnterTransition");
        try {
            a aVar = new a(0);
            aVar.addListener(new n(this, 1));
            aVar.addListener(new n(this, 0));
            GuideActivity guideActivity = this.f10182h;
            Window window = guideActivity != null ? guideActivity.getWindow() : null;
            if (window != null) {
                window.setEnterTransition(aVar);
            }
            objA = w9.k.f10214a;
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("initEnterTransition, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }

    public final void h() {
        Object objA;
        pa.d.b(this.f10188o, "initExitTransition");
        try {
            a aVar = new a(1);
            aVar.addListener(new n(this, 3));
            aVar.addListener(new n(this, 2));
            GuideActivity guideActivity = this.f10182h;
            Window window = guideActivity != null ? guideActivity.getWindow() : null;
            if (window != null) {
                window.setExitTransition(aVar);
            }
            objA = w9.k.f10214a;
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("initExitTransition, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }

    public final void i(GuideActivity guideActivity) {
        Object objA;
        String strM;
        String strM2;
        pa.d.b(this.f10188o, "initExtra");
        if (guideActivity == null) {
            pa.d.q(this.f10188o, "initExtra, param error, return");
            return;
        }
        try {
            Intent intent = guideActivity.getIntent();
            if (intent != null) {
                String str = this.f10176a;
                if (str == null || sa.m.E(str)) {
                    String strM3 = com.bumptech.glide.d.m(intent, "page_id");
                    if (strM3 != null) {
                        this.f10176a = strM3;
                    }
                }
                this.f10188o = this.f10188o + "_" + this.f10176a;
                String str2 = this.f10189p;
                if (str2 == null || sa.m.E(str2)) {
                    this.f10189p = com.bumptech.glide.d.m(intent, "last_page_id");
                }
                if (sa.m.E(this.f10177b) && (strM2 = com.bumptech.glide.d.m(intent, "next_package")) != null && !sa.m.E(strM2)) {
                    this.f10177b = strM2;
                }
                if (sa.m.E(this.f10178c) && (strM = com.bumptech.glide.d.m(intent, "next_action")) != null && !sa.m.E(strM)) {
                    this.f10178c = strM;
                }
                if (this.d == null) {
                    this.d = com.bumptech.glide.d.h(intent, "is_new_jump_method");
                }
                if (this.f10179e == null) {
                    this.f10179e = com.bumptech.glide.d.h(intent, "is_need_transition");
                }
                if (this.f10180f == null) {
                    this.f10180f = com.bumptech.glide.d.h(intent, "is_need_enter_transition");
                }
                if (this.f10181g == null) {
                    this.f10181g = com.bumptech.glide.d.h(intent, "is_need_exit_transition");
                }
                Integer num = this.f10187n;
                pa.d.b(this.f10188o, "initExtra, pageId: " + this.f10176a + ", lastPage: " + this.f10189p + ", nextPackage: " + this.f10177b + ", nextAction: " + this.f10178c + ", isNewJumpMethod: " + this.d + ", needTransition: " + this.f10179e + ", needEnterTransition: " + this.f10180f + ", needExitTransition: " + this.f10181g + ", progressTotal: " + num);
                objA = intent;
            } else {
                objA = null;
            }
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("initExtra, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }

    public final void j(GuideActivity guideActivity, EffectiveAnimationView effectiveAnimationView) {
        Object objA;
        if (guideActivity == null || effectiveAnimationView == null) {
            pa.d.q(this.f10188o, "initIcon, param error, return");
            return;
        }
        Boolean bool = this.f10179e;
        Boolean bool2 = Boolean.TRUE;
        boolean z10 = ka.i.a(bool, bool2) && ka.i.a(this.f10180f, bool2) && !this.H;
        this.G = z10;
        pa.d.b(this.f10188o, "initIcon, needPlayIconAnimation: " + z10);
        try {
            effectiveAnimationView.setVisibility(4);
            String strD = d(this.f10189p, this.f10190q);
            if (strD == null || sa.m.E(strD)) {
                pa.d.b(this.f10188o, "initIcon, get icon res failed, use default res");
                u(guideActivity, effectiveAnimationView);
                effectiveAnimationView.setProgress(1.0f);
                this.G = false;
                effectiveAnimationView.setVisibility(0);
            } else {
                HashMap map = com.oplus.anim.t.f5229a;
                BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(new ByteArrayInputStream(strD.getBytes())));
                String[] strArr = t7.a.f9409e;
                com.oplus.anim.a aVar = (com.oplus.anim.a) com.oplus.anim.t.d(new t7.b(bufferedSourceBuffer), null, true).f5209a;
                u(guideActivity, effectiveAnimationView);
                if (aVar != null) {
                    effectiveAnimationView.setComposition(aVar);
                    effectiveAnimationView.setProgress(this.G ? 0.0f : 1.0f);
                }
                effectiveAnimationView.setVisibility(0);
            }
            pa.d.b(this.f10188o, "initIcon success");
            objA = effectiveAnimationView;
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            pa.d.d(this.f10188o, "initIcon, set animation res got an exception: " + thA.getMessage());
            effectiveAnimationView.setVisibility(0);
        }
    }

    public final void k(GuideActivity guideActivity, LinearLayout linearLayout) {
        float f2;
        pa.d.b(this.f10188o, "initNavigationBar");
        if (guideActivity == null || linearLayout == null) {
            pa.d.q(this.f10188o, "initNavigationBar, parameter error, return");
            return;
        }
        Boolean bool = this.f10179e;
        Boolean bool2 = Boolean.TRUE;
        if (ka.i.a(bool, bool2) && ka.i.a(this.f10180f, bool2)) {
            f2 = com.bumptech.glide.c.k() ? -this.f10196w : this.f10196w;
        } else {
            f2 = 0.0f;
        }
        guideActivity.runOnUiThread(new e(linearLayout, f2, 0));
        v(linearLayout);
    }

    public final void l(GuideActivity guideActivity) {
        Object objA;
        pa.d.b(this.f10188o, "initPage");
        if (guideActivity == null) {
            pa.d.q(this.f10188o, "initPage, param error, return");
            return;
        }
        try {
            this.f10190q = this.f10176a;
            String str = this.f10189p;
            String str2 = (str == null || sa.m.E(str)) ? this.f10190q : this.f10189p;
            this.f10189p = str2;
            LinkedHashMap linkedHashMap = p.f10201b;
            Integer num = (Integer) linkedHashMap.get(str2);
            this.f10192s = num != null ? num.intValue() : 0;
            Integer num2 = (Integer) linkedHashMap.get(this.f10190q);
            this.f10193t = num2 != null ? num2.intValue() : 0;
            String strC = v1.h.c(guideActivity);
            boolean z10 = !ka.i.a(strC, this.f10189p);
            this.H = z10;
            pa.d.b(this.f10188o, "initPage, lastPage: " + this.f10189p + ", lastIndex: " + this.f10192s + ", currentPage: " + this.f10190q + ", currentIndex: " + this.f10193t + ", bootRegPage: " + strC + ", isRepeatInit: " + z10);
            objA = w9.k.f10214a;
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("initPage, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }

    public final void m(GuideActivity guideActivity, View view, Integer num) {
        pa.d.b(this.f10188o, "initProgress");
        if (guideActivity == null || view == null) {
            pa.d.q(this.f10188o, "initProgress, parameter error, return");
            return;
        }
        if (num.intValue() == 0) {
            pa.d.q(this.f10188o, "initProgress, total == 0, return");
        } else if (this.f10193t > num.intValue() - 1) {
            pa.d.q(this.f10188o, "initProgress, index out of bounds, return");
        } else {
            guideActivity.runOnUiThread(new androidx.emoji2.text.j(this, num, view, 7));
        }
    }

    public final void n() {
        Object objA;
        pa.d.b(this.f10188o, "initReenterTransition");
        try {
            a aVar = new a(2);
            aVar.addListener(new n(this, 5));
            aVar.addListener(new n(this, 4));
            GuideActivity guideActivity = this.f10182h;
            Window window = guideActivity != null ? guideActivity.getWindow() : null;
            if (window != null) {
                window.setReenterTransition(aVar);
            }
            objA = w9.k.f10214a;
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("initReenterTransition, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }

    public final void o() {
        Object objA;
        pa.d.b(this.f10188o, "initReturnTransition");
        try {
            a aVar = new a(3);
            aVar.addListener(new n(this, 7));
            aVar.addListener(new n(this, 6));
            GuideActivity guideActivity = this.f10182h;
            Window window = guideActivity != null ? guideActivity.getWindow() : null;
            if (window != null) {
                window.setReturnTransition(aVar);
            }
            objA = w9.k.f10214a;
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("initReturnTransition, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }

    public final void p() {
        Object objA;
        Window window;
        View decorView;
        pa.d.b(this.f10188o, "initView");
        try {
            r(this.f10182h, Boolean.TRUE);
            GuideActivity guideActivity = this.f10182h;
            COUITextView cOUITextView = this.j;
            pa.d.b(this.f10188o, "initTitle");
            if (guideActivity == null || cOUITextView == null) {
                pa.d.q(this.f10188o, "initTitle, parameter error, return");
            } else {
                guideActivity.runOnUiThread(new b(this, cOUITextView));
            }
            f(this.f10182h, this.f10184k);
            k(this.f10182h, this.f10186m);
            GuideActivity guideActivity2 = this.f10182h;
            objA = (guideActivity2 == null || (window = guideActivity2.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : Boolean.valueOf(decorView.postDelayed(new g(this, 2), 350L));
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("initView, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }

    public final void q(Integer num, Boolean bool) {
        Object objA;
        pa.d.b(this.f10188o, "jumpToBootReg, action: null, packageName: null, extraFrom: cota, resultCode: " + num + ", needFinish: " + bool + ", needShow: true");
        Boolean bool2 = Boolean.TRUE;
        pa.d.b(this.f10188o, "jumpToBootReg, action: null, packageName: null, extraFrom: cota, resultCode: " + num + ", needFinish: " + bool + ", hasShow: " + bool2);
        String str = this.f10178c;
        String str2 = this.f10177b;
        String str3 = sa.m.E("cota") ? "extra_skip_last" : "cota";
        int iIntValue = num.intValue();
        this.E = bool.booleanValue();
        try {
            Intent intent = new Intent(str);
            intent.setPackage(str2);
            intent.putExtra("extraFrom", str3);
            intent.putExtra("resultCode", iIntValue);
            GuideActivity guideActivity = this.f10182h;
            if (guideActivity == null) {
                objA = null;
            } else if (ka.i.a(this.f10179e, bool2) && ka.i.a(this.f10181g, bool2)) {
                guideActivity.startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(guideActivity, new Pair[0]).toBundle());
                pa.d.b(this.f10188o, "jumpToBootReg, with transition");
                objA = guideActivity;
            } else {
                guideActivity.startActivity(intent);
                pa.d.b(this.f10188o, "jumpToBootReg, without transition");
                objA = guideActivity;
                if (this.E) {
                    pa.d.b(this.f10188o, "jumpToBootReg, finish immediately");
                    c(this.f10182h);
                    objA = guideActivity;
                }
            }
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("jumpToBootReg, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }

    public final void r(GuideActivity guideActivity, Boolean bool) {
        Object objA;
        pa.d.b(this.f10188o, "setBackPressedCallback, needTransition: " + this.f10179e + ", valid: " + bool);
        if (!ka.i.a(this.f10179e, Boolean.TRUE) || guideActivity == null) {
            pa.d.q(this.f10188o, "setBackPressedCallback, param error, return");
            return;
        }
        try {
            boolean zBooleanValue = bool.booleanValue();
            a8.a aVar = this.O;
            if (zBooleanValue) {
                q qVar = guideActivity.f208g;
                qVar.getClass();
                ka.i.e(aVar, "onBackPressedCallback");
                qVar.f251b.addLast(aVar);
                aVar.f241b.add(new androidx.activity.p(qVar, aVar));
                qVar.c();
                aVar.f242c = qVar.f252c;
            } else {
                aVar.b();
            }
            objA = w9.k.f10214a;
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("addBackPressedCallback, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    public final void s(Activity activity, ContentObserver contentObserver, Boolean bool) {
        Object objA;
        pa.d.b(this.f10188o, "setContentObserver, valid: " + bool);
        if (activity == null || contentObserver == null) {
            pa.d.q(this.f10188o, "setContentObserver, param error, return");
            return;
        }
        try {
            boolean zBooleanValue = bool.booleanValue();
            objA = w9.k.f10214a;
            if (zBooleanValue) {
                ContentResolver contentResolver = activity.getContentResolver();
                if (contentResolver != null) {
                    contentResolver.registerContentObserver(Uri.withAppendedPath(h9.a.f6277a, "bootreg_page"), false, contentObserver);
                } else {
                    objA = null;
                }
            } else {
                ContentResolver contentResolver2 = activity.getContentResolver();
                if (contentResolver2 != null) {
                    contentResolver2.unregisterContentObserver(contentObserver);
                } else {
                    objA = null;
                }
            }
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("setContentObserver, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    public final void t(GuideActivity guideActivity, Boolean bool) {
        Object objA;
        View decorView;
        ViewTreeObserver viewTreeObserver;
        View decorView2;
        ViewTreeObserver viewTreeObserver2;
        pa.d.b(this.f10188o, "setGlobalLayoutListener, valid: " + bool);
        if (guideActivity == null) {
            pa.d.q(this.f10188o, "setGlobalLayoutListener, param error, return");
            return;
        }
        try {
            boolean zBooleanValue = bool.booleanValue();
            objA = w9.k.f10214a;
            j jVar = this.J;
            if (zBooleanValue) {
                Window window = guideActivity.getWindow();
                if (window == null || (decorView2 = window.getDecorView()) == null || (viewTreeObserver2 = decorView2.getViewTreeObserver()) == null) {
                    objA = null;
                } else {
                    viewTreeObserver2.addOnGlobalLayoutListener(jVar);
                }
            } else {
                Window window2 = guideActivity.getWindow();
                if (window2 == null || (decorView = window2.getDecorView()) == null || (viewTreeObserver = decorView.getViewTreeObserver()) == null) {
                    objA = null;
                } else {
                    viewTreeObserver.removeOnGlobalLayoutListener(jVar);
                }
            }
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("setGlobalLayoutListener, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }

    public final void u(GuideActivity guideActivity, EffectiveAnimationView effectiveAnimationView) {
        Object objA;
        if (guideActivity == null || effectiveAnimationView == null) {
            pa.d.q(this.f10188o, "setIconBackground, param error, return");
            return;
        }
        try {
            pa.d.b(this.f10188o, "setIconBackground start");
            Drawable drawableN = pa.e.n(effectiveAnimationView.getContext(), R$drawable.bootreg_icon_background_color);
            Resources resources = guideActivity.getResources();
            if (resources == null) {
                return;
            }
            int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.bootreg_icon_margin_top);
            Resources resources2 = guideActivity.getResources();
            if (resources2 == null) {
                return;
            }
            int dimensionPixelSize2 = resources2.getDimensionPixelSize(R$dimen.bootreg_icon_bg_width);
            Resources resources3 = guideActivity.getResources();
            if (resources3 == null) {
                return;
            }
            int dimensionPixelSize3 = resources3.getDimensionPixelSize(R$dimen.bootreg_icon_bg_height);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize2, dimensionPixelSize3, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            if (drawableN != null) {
                drawableN.setBounds(0, 0, dimensionPixelSize2, dimensionPixelSize3);
            }
            if (drawableN != null) {
                drawableN.draw(canvas);
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize2);
            ka.i.d(bitmapCreateBitmap2, "createBitmap(originBitma…originWidth, originWidth)");
            Resources resources4 = effectiveAnimationView.getContext().getResources();
            ka.i.d(resources4, "icon.context.resources");
            guideActivity.runOnUiThread(new androidx.emoji2.text.j(effectiveAnimationView, new BitmapDrawable(resources4, bitmapCreateBitmap2), this, 6));
            objA = w9.k.f10214a;
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("setIconBackground, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }

    public final void v(View view) {
        Object objA;
        pa.d.b(this.f10188o, "setNavigationBarTouch");
        if (!ka.i.a(this.f10179e, Boolean.TRUE) || view == null) {
            pa.d.q(this.f10188o, "setNavigationBarTouch, parameter error, return");
            return;
        }
        try {
            if (view instanceof Button) {
                ((Button) view).setOnTouchListener(new s(4, this));
                return;
            }
            if (view instanceof ViewGroup) {
                int childCount = ((ViewGroup) view).getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    v(((ViewGroup) view).getChildAt(i7));
                }
                objA = w9.k.f10214a;
                Throwable thA = w9.h.a(objA);
                if (thA != null) {
                    okio.a.p("setNavigationBarTouch, got an exception: ", thA.getMessage(), this.f10188o);
                }
            }
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    public final void w(GuideActivity guideActivity, Boolean bool) {
        Object objA;
        View decorView;
        ViewTreeObserver viewTreeObserver;
        View decorView2;
        ViewTreeObserver viewTreeObserver2;
        pa.d.b(this.f10188o, "setPreDrawListener, isRepeatInit: " + this.H + ", valid: " + bool);
        if (this.H || guideActivity == null) {
            pa.d.q(this.f10188o, "setPreDrawListener, param error, return");
            return;
        }
        try {
            boolean zBooleanValue = bool.booleanValue();
            objA = w9.k.f10214a;
            i iVar = this.I;
            if (zBooleanValue) {
                Window window = guideActivity.getWindow();
                if (window == null || (decorView2 = window.getDecorView()) == null || (viewTreeObserver2 = decorView2.getViewTreeObserver()) == null) {
                    objA = null;
                } else {
                    viewTreeObserver2.addOnPreDrawListener(iVar);
                }
            } else {
                Window window2 = guideActivity.getWindow();
                if (window2 == null || (decorView = window2.getDecorView()) == null || (viewTreeObserver = decorView.getViewTreeObserver()) == null) {
                    objA = null;
                } else {
                    viewTreeObserver.removeOnPreDrawListener(iVar);
                }
            }
        } catch (Throwable th) {
            objA = ra.i.a(th);
        }
        Throwable thA = w9.h.a(objA);
        if (thA != null) {
            okio.a.p("setPreDrawListener, got an exception: ", thA.getMessage(), this.f10188o);
        }
    }
}
