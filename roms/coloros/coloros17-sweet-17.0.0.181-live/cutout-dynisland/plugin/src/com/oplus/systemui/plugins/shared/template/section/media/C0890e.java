package com.oplus.systemui.plugins.shared.template.section.media;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.C0709yf;
import com.oplus.systemui.plugins.r8.H4;
import com.oplus.systemui.plugins.r8.ViewTreeObserverOnPreDrawListenerC0627vh;
import com.oplus.systemui.plugins.shared.template.component.media.view.SmartShapeableImageView;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.shared.template.section.media.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0890e {
    public final SmartShapeableImageView a;
    public final SmartShapeableImageView b;
    public boolean c;
    public final com.oplus.systemui.plugins.baseservice.common.d d;
    public final com.heytap.log.log.h e;
    public final com.heytap.log.config.a f;
    public final H4 g;
    public ViewGroup h;
    public InterfaceC0884b i;
    public com.oplus.systemui.plugins.shared.template.section.model.media.a j;
    public com.oplus.systemui.plugins.shared.template.section.model.media.a k;
    public com.oplus.systemui.plugins.shared.template.animator.media.immersive.b l;
    public com.oplus.systemui.plugins.shared.template.animator.media.immersive.b m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public SmartShapeableImageView r;
    public SmartShapeableImageView s;
    public ValueAnimator t;
    public Drawable u;
    public boolean v;
    public final com.oplus.systemui.livealert.classic.origin.n w;

    public C0890e(Context context, SmartShapeableImageView albumArtView, SmartShapeableImageView albumArtViewNext, boolean z, com.oplus.systemui.plugins.baseservice.common.d dVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(albumArtView, "albumArtView");
        Intrinsics.checkNotNullParameter(albumArtViewNext, "albumArtViewNext");
        this.a = albumArtView;
        this.b = albumArtViewNext;
        this.c = z;
        this.d = dVar;
        this.e = new com.heytap.log.log.h(context);
        Intrinsics.checkNotNullParameter(context, "context");
        com.heytap.log.config.a aVar = new com.heytap.log.config.a();
        aVar.a = context;
        aVar.c = kotlin.a.b(new com.oplus.systemui.plugins.shared.data.media.model.w(16, aVar));
        aVar.d = AbstractC0324kl.B(new com.oplus.systemui.plugins.shared.template.animator.media.immersive.b(aVar.o(), new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(24)));
        this.f = aVar;
        this.g = new H4(context, dVar);
        this.r = albumArtView;
        this.s = albumArtViewNext;
        this.w = new com.oplus.systemui.livealert.classic.origin.n(6, this);
    }

    public final void a() {
        com.oplus.systemui.plugins.common.util.o.d("Template", "ImmersiveBackgroundController", "[onEnterImmersive] activeRenderer: " + this.i, null, 8);
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        InterfaceC0884b interfaceC0884b = this.i;
        if (interfaceC0884b != null) {
            interfaceC0884b.g();
        }
        this.c = true;
        com.oplus.systemui.plugins.shared.template.section.model.media.a aVar = this.k;
        if (aVar != null) {
            f(aVar);
        }
    }

    public final void b() {
        com.oplus.systemui.plugins.common.util.o.d("Template", "ImmersiveBackgroundController", "[onExitImmersive] activeRenderer: " + this.i, null, 8);
        InterfaceC0884b interfaceC0884b = this.i;
        if (interfaceC0884b != null) {
            interfaceC0884b.b();
        }
        this.c = false;
        com.oplus.systemui.plugins.shared.template.section.model.media.a aVar = this.k;
        if (aVar != null) {
            f(aVar);
        }
    }

    public final void c(boolean z) {
        this.r.setVisibility(this.c && z ? 0 : 8);
        if (z) {
            return;
        }
        this.s.setVisibility(8);
    }

    public final void d(com.oplus.systemui.plugins.shared.template.section.model.media.a aVar, InterfaceC0884b interfaceC0884b, InterfaceC0884b interfaceC0884b2) {
        List<C0086c5> list;
        View viewD;
        ViewGroup viewGroup;
        InterfaceC0884b interfaceC0884b3 = interfaceC0884b;
        this.i = interfaceC0884b2;
        if (interfaceC0884b3 != null) {
            interfaceC0884b3.f(false);
        }
        ViewGroup viewGroup2 = this.h;
        if (viewGroup2 != null) {
            interfaceC0884b2.c(viewGroup2);
        }
        View viewD2 = interfaceC0884b2.d();
        if (viewD2 != null) {
            viewD2.bringToFront();
        }
        if (interfaceC0884b3 == null || !this.c) {
            list = EmptyList.b;
        } else {
            com.oplus.systemui.plugins.shared.template.animator.immersive.d context = new com.oplus.systemui.plugins.shared.template.animator.immersive.d(true, !this.n, new Rect(), new Rect(), false, false, this.p, false, 176);
            ArrayList arrayList = new ArrayList();
            for (com.oplus.systemui.plugins.shared.template.animator.immersive.a aVar2 : interfaceC0884b3.e()) {
                if (aVar2 instanceof com.oplus.systemui.plugins.shared.template.animator.media.immersive.b) {
                    com.oplus.systemui.plugins.shared.template.animator.media.immersive.b bVar = (com.oplus.systemui.plugins.shared.template.animator.media.immersive.b) aVar2;
                    bVar.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    arrayList.addAll(bVar.c(context, bVar.d.j(context)));
                }
            }
            for (com.oplus.systemui.plugins.shared.template.animator.immersive.a aVar3 : interfaceC0884b2.e()) {
                if (aVar3 instanceof com.oplus.systemui.plugins.shared.template.animator.media.immersive.b) {
                    com.oplus.systemui.plugins.shared.template.animator.media.immersive.b bVar2 = (com.oplus.systemui.plugins.shared.template.animator.media.immersive.b) aVar3;
                    bVar2.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    arrayList.addAll(bVar2.c(context, bVar2.d.a(context)));
                }
            }
            if (interfaceC0884b2.a()) {
                com.oplus.systemui.plugins.shared.template.animator.media.immersive.b bVar3 = this.l;
                if (bVar3 != null) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    arrayList.addAll(bVar3.c(context, bVar3.d.j(context)));
                }
                com.oplus.systemui.plugins.shared.template.animator.media.immersive.b bVar4 = this.m;
                list = arrayList;
                if (bVar4 != null) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    arrayList.addAll(bVar4.c(context, bVar4.d.j(context)));
                    list = arrayList;
                }
            } else {
                com.oplus.systemui.plugins.shared.template.animator.media.immersive.b bVar5 = this.l;
                if (bVar5 != null) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    arrayList.addAll(bVar5.c(context, bVar5.d.a(context)));
                }
                com.oplus.systemui.plugins.shared.template.animator.media.immersive.b bVar6 = this.m;
                list = arrayList;
                if (bVar6 != null) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    arrayList.addAll(bVar6.c(context, bVar6.d.a(context)));
                    list = arrayList;
                }
            }
        }
        int size = list.size();
        boolean z = this.n;
        boolean z2 = this.p;
        ViewGroup viewGroup3 = this.h;
        int measuredWidth = this.r.getMeasuredWidth();
        int measuredHeight = this.r.getMeasuredHeight();
        StringBuilder sb = new StringBuilder("[switchRender] anim:");
        sb.append(size);
        sb.append(", isRunning: ");
        sb.append(z);
        sb.append(", lyricUiMode:");
        sb.append(z2);
        sb.append(", host: ");
        sb.append(viewGroup3);
        sb.append(", ");
        com.oplus.systemui.plugins.common.util.o.t("Template", "ImmersiveBackgroundController", AbstractC0517rj.k(sb, measuredWidth, measuredHeight, ", "));
        if (!list.isEmpty()) {
            Ref.IntRef intRef = new Ref.IntRef();
            int size2 = list.size();
            this.n = true;
            Trace.asyncTraceBegin(Trace.TRACE_TAG_VIEW, "MPImmersiveBgSwitch", hashCode());
            com.oplus.systemui.plugins.baseservice.common.d dVar = this.d;
            Bundle bundle = new Bundle();
            bundle.putString("reason", "MPImmersiveBgSwitch");
            bundle.putFloat("targetFps", 82.5f);
            bundle.putFloat("prerequisiteFps", 165.0f);
            Unit unit = Unit.a;
            dVar.C(bundle, "setProcessFps");
            for (C0086c5 c0086c5 : list) {
                int i = size2;
                c0086c5.a(new C0886c(intRef, i, interfaceC0884b3, this, aVar, c0086c5));
                interfaceC0884b3 = interfaceC0884b;
                size2 = i;
            }
            return;
        }
        if (interfaceC0884b != null && (viewD = interfaceC0884b.d()) != null && (viewGroup = this.h) != null) {
            viewGroup.removeView(viewD);
        }
        e(aVar.a(), false);
        f(aVar);
        if (interfaceC0884b != null) {
            interfaceC0884b.b();
        }
        InterfaceC0884b interfaceC0884b4 = this.i;
        if (interfaceC0884b4 != null) {
            interfaceC0884b4.g();
        }
        InterfaceC0884b interfaceC0884b5 = this.i;
        if (interfaceC0884b5 != null) {
            interfaceC0884b5.f(this.q);
        }
        InterfaceC0884b interfaceC0884b6 = this.i;
        H4 h4 = this.g;
        if (Intrinsics.areEqual(interfaceC0884b6, h4)) {
            h4.i(this.p);
        }
        com.oplus.systemui.plugins.shared.template.section.model.media.a aVar4 = this.j;
        if (aVar4 != null) {
            g(aVar4);
            this.j = null;
        }
    }

    public final void e(Drawable drawable, boolean z) {
        ValueAnimator valueAnimator = this.t;
        com.oplus.systemui.plugins.common.util.o.t("Template", "ImmersiveBackgroundController", "[updateAlbumArtIcon] animate:" + z + ", isRunning: " + (valueAnimator != null ? Boolean.valueOf(valueAnimator.isRunning()) : null));
        ValueAnimator valueAnimator2 = this.t;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            this.u = drawable;
            this.v = z;
            com.oplus.systemui.plugins.common.util.o.d("Template", "ImmersiveBackgroundController", "[updateAlbumArtView] animation is running, pending new drawable", null, 8);
            return;
        }
        if (!z) {
            this.r.setImageDrawable(drawable);
            this.r.setAlbumAlpha(255);
            this.s.setAlbumAlpha(0);
            this.s.setVisibility(8);
            Drawable drawable2 = this.u;
            if (drawable2 == null) {
                return;
            }
            boolean z2 = this.v;
            this.u = null;
            e(drawable2, z2);
            return;
        }
        Drawable realDrawable = this.r.getRealDrawable();
        if (realDrawable == null || Intrinsics.areEqual(drawable, realDrawable)) {
            this.r.setImageDrawable(drawable);
            this.r.setAlbumAlpha(255);
            this.s.setVisibility(8);
            Drawable drawable3 = this.u;
            if (drawable3 == null) {
                return;
            }
            boolean z3 = this.v;
            this.u = null;
            e(drawable3, z3);
            return;
        }
        this.s.setImageDrawable(drawable);
        this.s.setVisibility(0);
        this.s.setAlbumAlpha(0);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 255);
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.addUpdateListener(new C0709yf(16, this));
        valueAnimatorOfInt.addListener(new com.oplus.systemui.plugins.r8.X(17, this));
        valueAnimatorOfInt.start();
        this.t = valueAnimatorOfInt;
    }

    public final void f(com.oplus.systemui.plugins.shared.template.section.model.media.a aVar) {
        this.r.setVisibility(this.c && (aVar instanceof com.oplus.systemui.plugins.shared.template.section.model.media.f) && !this.p ? 0 : 8);
    }

    public final void g(com.oplus.systemui.plugins.shared.template.section.model.media.a model) {
        InterfaceC0884b interfaceC0884b;
        InterfaceC0884b interfaceC0884b2;
        View viewD;
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.n || this.o) {
            com.oplus.systemui.plugins.common.util.o.t("Template", "ImmersiveBackgroundController", "[updateFromState] pending " + model);
            this.j = model;
            return;
        }
        this.k = model;
        ViewGroup viewGroup = this.h;
        H4 h4 = this.g;
        if (viewGroup == null) {
            interfaceC0884b = null;
        } else {
            if (model instanceof com.oplus.systemui.plugins.shared.template.section.model.media.b) {
                interfaceC0884b = h4;
            } else {
                interfaceC0884b = model instanceof com.oplus.systemui.plugins.shared.template.section.model.media.c ? this.e : this.f;
            }
            Intrinsics.checkNotNull(interfaceC0884b, "null cannot be cast to non-null type com.oplus.systemui.plugins.shared.template.section.media.IBgRenderer<com.oplus.systemui.plugins.shared.template.section.model.media.ImmersiveBgModel.Active>");
        }
        if (interfaceC0884b == null) {
            return;
        }
        boolean z = false;
        boolean z2 = this.c && (interfaceC0884b2 = this.i) != null && (viewD = interfaceC0884b2.d()) != null && viewD.isAttachedToWindow();
        if (interfaceC0884b != this.i) {
            boolean z3 = model instanceof com.oplus.systemui.plugins.shared.template.section.model.media.f;
            if (z3) {
                e(model.a(), false);
            }
            if (z3 && !this.p && this.c) {
                this.r.setVisibility(0);
            }
            boolean z4 = this.r.isAttachedToWindow() && this.r.isShown();
            com.oplus.systemui.plugins.common.util.o.t("Template", "ImmersiveBackgroundController", "[updateFromState] " + this.r + " " + model + ", " + this.p + ", " + z4);
            if (z3 && !this.p && z4) {
                this.o = true;
                SmartShapeableImageView smartShapeableImageView = this.r;
                ViewTreeObserverOnPreDrawListenerC0627vh.a(smartShapeableImageView, new RunnableC0888d(smartShapeableImageView, this, model, interfaceC0884b));
            } else {
                d(model, this.i, interfaceC0884b);
            }
        } else {
            Drawable drawableA = model.a();
            if (this.c && (model instanceof com.oplus.systemui.plugins.shared.template.section.model.media.f)) {
                z = true;
            }
            e(drawableA, z);
            f(model);
            z = z2;
        }
        interfaceC0884b.h(model, z);
        ViewGroup viewGroup2 = this.h;
        if ((viewGroup2 == null || !viewGroup2.isAttachedToWindow()) && Intrinsics.areEqual(this.i, h4)) {
            h4.i(this.p);
        }
    }
}
