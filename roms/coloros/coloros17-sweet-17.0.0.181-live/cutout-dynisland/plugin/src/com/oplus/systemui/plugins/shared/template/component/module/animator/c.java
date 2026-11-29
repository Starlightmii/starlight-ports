package com.oplus.systemui.plugins.shared.template.component.module.animator;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import android.view.animation.Animation;
import com.oplus.systemui.livealert.classic.origin.n;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0374mf;
import com.oplus.systemui.plugins.r8.X;
import com.oplus.systemui.plugins.seedling.animatorscenes.x0;
import com.oplus.systemui.plugins.shared.template.component.model.C0845a;
import com.oplus.systemui.plugins.shared.template.component.model.C0846b;
import com.oplus.systemui.plugins.shared.template.component.model.C0847c;
import com.oplus.systemui.plugins.shared.template.component.model.C0848d;
import com.oplus.systemui.plugins.shared.template.component.model.C0850f;
import com.oplus.systemui.plugins.shared.template.component.model.C0851g;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0849e;
import com.oplus.systemui.plugins.shared.template.component.model.InterfaceC0852h;
import com.oplus.systemui.plugins.shared.template.component.module.AnimationAnimationListenerC0864b;
import com.oplus.systemui.plugins.shared.template.component.view.CustomLottieView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public final CustomLottieView a;
    public final com.oplus.systemui.plugins.baseservice.common.d b;
    public final a c;
    public boolean d;
    public boolean e;
    public final b f;
    public final n g;

    public c(CustomLottieView customLottieView, com.oplus.systemui.plugins.baseservice.common.d dVar) {
        this.a = customLottieView;
        this.b = dVar;
        Intrinsics.checkNotNullParameter("", "lottieRes");
        a aVar = new a();
        aVar.a = null;
        aVar.b = null;
        aVar.c = "";
        aVar.d = false;
        aVar.e = 0;
        aVar.f = null;
        this.c = aVar;
        new X(13, this);
        this.f = new b(this);
        this.g = new n(5, this);
    }

    public final void a(InterfaceC0852h anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        if (anim instanceof C0845a) {
            C0845a c0845a = (C0845a) anim;
            b(c0845a.b, c0845a.a);
            return;
        }
        if (anim instanceof C0850f) {
            C0850f c0850f = (C0850f) anim;
            InterfaceC0849e interfaceC0849e = c0850f.a;
            if (interfaceC0849e instanceof C0847c) {
                b(c0850f.b, ((C0847c) interfaceC0849e).b);
                return;
            } else {
                if (!(interfaceC0849e instanceof C0848d)) {
                    throw new NoWhenBranchMatchedException();
                }
                c(((C0848d) interfaceC0849e).b);
                return;
            }
        }
        if (anim instanceof C0846b) {
            c(((C0846b) anim).a);
            return;
        }
        if (!(anim instanceof C0851g)) {
            throw new NoWhenBranchMatchedException();
        }
        Animation animation = ((C0851g) anim).a;
        CustomLottieView customLottieView = (CustomLottieView) this.b.c;
        a aVar = this.c;
        try {
            aVar.b = animation;
            animation.setRepeatCount(0);
            animation.setAnimationListener(new AnimationAnimationListenerC0864b(2, this));
            Intrinsics.checkNotNullParameter(animation, "animation");
            customLottieView.setVisibility(0);
            customLottieView.startAnimation(animation);
        } catch (Exception e) {
            o.h("Template", "PictureModule", "failed to load ViewAnimation", e);
            aVar.b = null;
            customLottieView.clearAnimation();
        }
    }

    public final void b(int i, String str) {
        a aVar = this.c;
        if (Intrinsics.areEqual(aVar.c, str)) {
            return;
        }
        aVar.e = i;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        aVar.c = str;
        String strH = AbstractC0517rj.h(str.hashCode(), "lottie_");
        aVar.d = C0374mf.b.a(strH) != null;
        d();
        CustomLottieView customLottieView = this.a;
        if (!customLottieView.i.i()) {
            customLottieView.g(str, strH);
        } else {
            customLottieView.g(str, strH);
            aVar.f = new Pair(str, strH);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(Drawable drawable) {
        a aVar = this.c;
        try {
            Drawable drawable2 = com.heytap.log.core.bean.b.L(drawable);
            aVar.a = drawable2;
            com.oplus.systemui.plugins.baseservice.common.d dVar = this.b;
            Intrinsics.checkNotNullParameter(drawable2, "drawable");
            CustomLottieView customLottieView = (CustomLottieView) dVar.c;
            customLottieView.setVisibility(0);
            customLottieView.setImageDrawable(drawable2);
            Animatable2 animatable2 = drawable2 instanceof Animatable2 ? (Animatable2) drawable2 : null;
            if (animatable2 != null) {
                animatable2.start();
            }
        } catch (Exception e) {
            o.h("Template", "PictureModule", "failed to load RawDrawableAnim", e);
            aVar.a = null;
        }
    }

    public final void d() {
        boolean z = this.d;
        a aVar = this.c;
        boolean z2 = !z && aVar.e != 0 && aVar.d && this.e;
        o.c("Template", "PictureModule", null, new x0(this, z2, 2));
        int i = (z2 && aVar.e == 1) ? 0 : -1;
        CustomLottieView customLottieView = this.a;
        customLottieView.setRepeatCount(i);
        com.airbnb.lottie.b bVar = customLottieView.i;
        if (z2 && !bVar.i()) {
            customLottieView.f();
            return;
        }
        if (!this.d) {
            if (z2) {
                return;
            }
            customLottieView.m = false;
            bVar.j();
            return;
        }
        customLottieView.m = false;
        bVar.j();
        if (aVar.d) {
            customLottieView.setProgress(1.0f);
        }
    }
}
