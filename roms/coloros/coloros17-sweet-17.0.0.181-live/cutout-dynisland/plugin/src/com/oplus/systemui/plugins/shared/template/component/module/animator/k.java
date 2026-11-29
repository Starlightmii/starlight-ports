package com.oplus.systemui.plugins.shared.template.component.module.animator;

import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.view.animation.DecelerateInterpolator;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.shared.template.component.model.C0845a;
import com.oplus.systemui.plugins.shared.template.component.model.C0846b;
import com.oplus.systemui.plugins.shared.template.component.model.C0850f;
import com.oplus.systemui.plugins.shared.template.component.model.C0851g;
import com.oplus.systemui.plugins.shared.template.component.model.G;
import com.oplus.systemui.plugins.shared.template.component.model.H;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0852h;
import com.oplus.systemui.plugins.shared.template.component.model.J;
import com.oplus.systemui.plugins.shared.template.component.model.K;
import com.oplus.systemui.plugins.shared.template.component.model.L;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final DecelerateInterpolator j = new DecelerateInterpolator();
    public final CustomLottieView a;
    public String b;
    public L c;
    public ObjectAnimator d;
    public boolean e;
    public String f;
    public int g;
    public L h;
    public L i;

    public k(CustomLottieView picView) {
        Intrinsics.checkNotNullParameter(picView, "picView");
        this.a = picView;
    }

    public static boolean d(L l, L l2) {
        if (l2 == null || !(l instanceof J) || !(l2 instanceof J) || l.getClass() != l2.getClass()) {
            return false;
        }
        J a = (J) l;
        J b = (J) l2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        Object objG = a.g();
        if (objG == null && (objG = a.getIcon()) == null) {
            objG = a.b();
        }
        Object objG2 = b.g();
        if (objG2 == null && (objG2 = b.getIcon()) == null) {
            objG2 = b.b();
        }
        if (objG == null && objG2 == null) {
            return true;
        }
        if (objG == null || objG2 == null) {
            return false;
        }
        if (objG == objG2) {
            return true;
        }
        if ((objG instanceof Icon) && (objG2 instanceof Icon)) {
            return com.oplus.systemui.plugins.shared.utils.b.a((Icon) objG, (Icon) objG2);
        }
        return ((objG instanceof Bitmap) && (objG2 instanceof Bitmap)) ? com.heytap.log.strategy.f.k((Bitmap) objG, (Bitmap) objG2) : Intrinsics.areEqual(objG, objG2);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134  */
    /* JADX WARN: Code duplicated, block: B:69:0x0144  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    public final void a(L data, com.oplus.systemui.livealert.seedling.source.g applyContent) {
        int iHashCode;
        String str;
        String str2;
        String string;
        String strA;
        String str3;
        CustomLottieView customLottieView;
        String str4;
        int i;
        h hVar;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(applyContent, "applyContent");
        if (this.d != null) {
            this.h = data;
            return;
        }
        this.h = null;
        if (!(data.o() instanceof C0845a)) {
            if (data.o() instanceof C0846b) {
                InterfaceC0852h interfaceC0852hO = data.o();
                Intrinsics.checkNotNull(interfaceC0852hO, "null cannot be cast to non-null type com.oplus.systemui.plugins.shared.template.component.model.AnimModel.RawDrawableAnimModel");
                iHashCode = System.identityHashCode(((C0846b) interfaceC0852hO).a);
                str = "raw:";
            } else {
                if (!(data.o() instanceof C0851g)) {
                    if (data.o() instanceof C0850f) {
                        InterfaceC0852h interfaceC0852hO2 = data.o();
                        Intrinsics.checkNotNull(interfaceC0852hO2, "null cannot be cast to non-null type com.oplus.systemui.plugins.shared.template.component.model.AnimModel.UriAnimationModel");
                        strA = ((C0850f) interfaceC0852hO2).a.a();
                        str3 = "uri:";
                    } else {
                        if (data instanceof H) {
                            H h = (H) data;
                            Drawable drawable = h.a;
                            if (drawable != null) {
                                Drawable.ConstantState constantState = drawable.getConstantState();
                                StringBuilder sbL = AbstractC0517rj.l(constantState != null ? constantState.hashCode() : 0, "dm:", ":");
                                sbL.append(h.b);
                                string = sbL.toString();
                                str2 = string;
                            }
                        } else if (data instanceof G) {
                            iHashCode = ((G) data).a.hashCode();
                            str = "bm:";
                        } else if (data instanceof K) {
                            Bitmap bitmap = ((K) data).a;
                            iHashCode = bitmap != null ? bitmap.hashCode() : -1;
                            str = "pw:";
                        }
                        str2 = null;
                    }
                    if (str2 == null) {
                        b();
                        applyContent.invoke(data);
                        this.b = null;
                        this.c = null;
                        return;
                    }
                    if (com.oplus.systemui.plugins.common.util.a.b()) {
                        customLottieView = this.a;
                        if (customLottieView.isAttachedToWindow() && customLottieView.isShown() && !d(data, this.c) && (str4 = this.b) != null && !Intrinsics.areEqual(str4, str2)) {
                            b();
                            i = this.g + 1;
                            this.g = i;
                            this.i = data;
                            this.f = str2;
                            this.e = false;
                            hVar = new h(i, applyContent, data, this, str2);
                            if (customLottieView.getWidth() <= 0 && customLottieView.getHeight() > 0) {
                                hVar.invoke();
                                return;
                            } else if (customLottieView.isAttachedToWindow()) {
                                customLottieView.post(new com.oplus.systemui.livealert.seedling.source.f(i, this, hVar));
                                return;
                            } else {
                                applyContent.invoke(data);
                                e(data, str2);
                                return;
                            }
                        }
                    }
                    b();
                    applyContent.invoke(data);
                    e(data, str2);
                }
                InterfaceC0852h interfaceC0852hO3 = data.o();
                Intrinsics.checkNotNull(interfaceC0852hO3, "null cannot be cast to non-null type com.oplus.systemui.plugins.shared.template.component.model.AnimModel.ViewAnimationModel");
                iHashCode = System.identityHashCode(((C0851g) interfaceC0852hO3).a);
                str = "va:";
            }
            string = AbstractC0517rj.h(iHashCode, str);
            str2 = string;
            if (str2 == null) {
                b();
                applyContent.invoke(data);
                this.b = null;
                this.c = null;
                return;
            }
            if (com.oplus.systemui.plugins.common.util.a.b()) {
                customLottieView = this.a;
                if (customLottieView.isAttachedToWindow()) {
                    b();
                    i = this.g + 1;
                    this.g = i;
                    this.i = data;
                    this.f = str2;
                    this.e = false;
                    hVar = new h(i, applyContent, data, this, str2);
                    if (customLottieView.getWidth() <= 0) {
                    }
                    if (customLottieView.isAttachedToWindow()) {
                        customLottieView.post(new com.oplus.systemui.livealert.seedling.source.f(i, this, hVar));
                        return;
                    } else {
                        applyContent.invoke(data);
                        e(data, str2);
                        return;
                    }
                }
            }
            b();
            applyContent.invoke(data);
            e(data, str2);
        }
        InterfaceC0852h interfaceC0852hO4 = data.o();
        Intrinsics.checkNotNull(interfaceC0852hO4, "null cannot be cast to non-null type com.oplus.systemui.plugins.shared.template.component.model.AnimModel.LottieOrRawAnimModel");
        strA = ((C0845a) interfaceC0852hO4).a;
        str3 = "lottie:";
        string = com.heytap.log.a.B(str3, strA);
        str2 = string;
        if (str2 == null) {
            b();
            applyContent.invoke(data);
            this.b = null;
            this.c = null;
            return;
        }
        if (com.oplus.systemui.plugins.common.util.a.b()) {
            customLottieView = this.a;
            if (customLottieView.isAttachedToWindow()) {
                b();
                i = this.g + 1;
                this.g = i;
                this.i = data;
                this.f = str2;
                this.e = false;
                hVar = new h(i, applyContent, data, this, str2);
                if (customLottieView.getWidth() <= 0) {
                }
                if (customLottieView.isAttachedToWindow()) {
                    customLottieView.post(new com.oplus.systemui.livealert.seedling.source.f(i, this, hVar));
                    return;
                } else {
                    applyContent.invoke(data);
                    e(data, str2);
                    return;
                }
            }
        }
        b();
        applyContent.invoke(data);
        e(data, str2);
    }

    public final void b() {
        L l;
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null || this.e) {
            this.g++;
        }
        boolean z = this.e;
        String str = this.f;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.d;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        this.d = null;
        CustomLottieView customLottieView = this.a;
        customLottieView.setScaleX(1.0f);
        customLottieView.setScaleY(1.0f);
        customLottieView.setAlpha(1.0f);
        if (z && str != null && (l = this.i) != null) {
            e(l, str);
        }
        this.e = false;
        this.f = null;
        this.i = null;
        this.h = null;
    }

    public final void c() {
        CustomLottieView customLottieView = this.a;
        int width = customLottieView.getWidth();
        int height = customLottieView.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        customLottieView.setPivotX(width / 2.0f);
        customLottieView.setPivotY(height / 2.0f);
    }

    public final void e(L l, String str) {
        if (!d(l, this.c)) {
            this.b = str;
        }
        if ((l instanceof G) || (l instanceof K)) {
            this.c = l;
        } else {
            this.c = null;
        }
    }
}
