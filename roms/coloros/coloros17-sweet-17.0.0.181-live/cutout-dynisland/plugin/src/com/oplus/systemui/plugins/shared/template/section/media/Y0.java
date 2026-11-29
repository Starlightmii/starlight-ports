package com.oplus.systemui.plugins.shared.template.section.media;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.C0589u7;
import com.oplus.systemui.plugins.r8.D7;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.Q3;
import com.oplus.systemui.plugins.shared.data.model.LACardSectionStyle;
import com.oplus.systemui.plugins.shared.template.component.media.view.LyricsRecyclerView;
import com.oplus.systemui.plugins.shared.template.component.media.view.SmartShapeableImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import pantanal.internal.datachannel.CardAction;

/* JADX INFO: loaded from: classes.dex */
public final class Y0 extends com.oplus.systemui.plugins.shared.template.section.entity.d {
    public final boolean A;
    public int B;
    public int C;
    public int D;
    public final int E;
    public int F;
    public final int G;
    public final com.oplus.systemui.plugins.seedling.capsule.a H;
    public String I;
    public final InterfaceC0206ge J;
    public final Context d;
    public final C0914q e;
    public final ViewGroup f;
    public final LACardSectionStyle g;
    public final Map h;
    public boolean i;
    public boolean j;
    public final SmartShapeableImageView k;
    public final SmartShapeableImageView l;
    public final ViewGroup m;
    public final LyricsRecyclerView n;
    public final FrameLayout o;
    public final int p;
    public final int q;
    public final boolean r;
    public boolean s;
    public final Q3 t;
    public com.oplus.systemui.plugins.shared.template.common.a u;
    public final C0894g v;
    public com.oplus.systemui.plugins.shared.template.section.model.media.h w;
    public final C0890e x;
    public final boolean y;
    public FrameLayout.LayoutParams z;

    public Y0(Context context, Context hostContext, C0914q vm, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.d = context;
        this.e = vm;
        this.f = containerView;
        this.g = LACardSectionStyle.p;
        this.h = kotlin.collections.a.E();
        View viewFindViewById = containerView.findViewById(R.id.img_large_album_art);
        SmartShapeableImageView smartShapeableImageView = (SmartShapeableImageView) viewFindViewById;
        smartShapeableImageView.m();
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "also(...)");
        this.k = smartShapeableImageView;
        View viewFindViewById2 = containerView.findViewById(R.id.img_large_album_art_next);
        SmartShapeableImageView smartShapeableImageView2 = (SmartShapeableImageView) viewFindViewById2;
        smartShapeableImageView2.m();
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "also(...)");
        this.l = smartShapeableImageView2;
        this.m = (ViewGroup) containerView.findViewById(R.id.lyrics_recycler_view_container);
        View viewFindViewById3 = containerView.findViewById(R.id.lyrics_recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        LyricsRecyclerView lyricsRecyclerView = (LyricsRecyclerView) viewFindViewById3;
        this.n = lyricsRecyclerView;
        View viewFindViewById4 = containerView.findViewById(R.id.img_large_album_art_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.o = (FrameLayout) viewFindViewById4;
        this.p = R.id.img_large_album_art_container;
        this.q = R.id.lyrics_recycler_view_container;
        boolean z = context.getResources().getBoolean(R.bool.config_qs_large_screen);
        this.r = z;
        this.t = new Q3(context, hostContext, containerView);
        this.v = C0894g.d.c(context);
        this.x = new C0890e(context, smartShapeableImageView, smartShapeableImageView2, ((Boolean) ((kotlinx.coroutines.flow.p) vm.e.b).getValue()).booleanValue(), new com.oplus.systemui.plugins.baseservice.common.d(25, this));
        boolean z2 = false;
        boolean z3 = com.oplus.systemui.plugins.common.config.a.c() && z;
        this.y = z3;
        this.A = com.oplus.systemui.plugins.common.config.a.d() && context.getResources().getBoolean(R.bool.config_middle_large_screen);
        this.B = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_large_album_art_margin_top);
        this.C = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_large_album_art_margin_bottom);
        this.D = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_lyric_top);
        this.E = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_lyric_start);
        this.F = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_lyric_bottom);
        this.G = context.getResources().getDimensionPixelSize(R.dimen.immersive_tablet_land_height);
        com.oplus.systemui.plugins.seedling.capsule.a aVar = new com.oplus.systemui.plugins.seedling.capsule.a(3, this);
        this.H = aVar;
        this.J = kotlin.a.b(new com.oplus.systemui.plugins.shared.data.media.model.w(14, this));
        if (!z3 && !u()) {
            z2 = true;
        }
        lyricsRecyclerView.setUseLargeTextSize(z2);
        containerView.addOnLayoutChangeListener(aVar);
    }

    public static final void m(Y0 y0, int i, int i2) {
        List listE;
        List listE2;
        y0.getClass();
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveSection", "albumSectionAnimationRunner called, curMode=" + i + ", nextMode=" + i2, null, 8);
        C0914q c0914q = y0.e;
        if (i == 1 && i2 == 2) {
            if (c0914q.q()) {
                ViewGroup viewGroup = y0.m;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                y0.n.setVisibility(0);
            }
            com.oplus.systemui.plugins.shared.template.animator.media.immersive.e eVarT = y0.t();
            com.oplus.systemui.plugins.shared.template.animator.immersive.d dVar = new com.oplus.systemui.plugins.shared.template.animator.immersive.d(true, (eVarT.isRunning() || eVarT.d || eVarT.i()) ? false : true, new Rect(), new Rect(), false, false, false, eVarT.h, 112);
            com.oplus.systemui.plugins.common.util.o.t("Template", eVarT.A, "[animateToLyricMode] " + eVarT + " ctx: " + dVar);
            ArrayList arrayListB = eVarT.f().b(dVar);
            int size = arrayListB.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayListB.get(i3);
                i3++;
                eVarT.j((C0086c5) obj);
            }
            ArrayList arrayListB2 = eVarT.g().b(dVar);
            int size2 = arrayListB2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayListB2.get(i4);
                i4++;
                eVarT.j((C0086c5) obj2);
            }
            ArrayList arrayListB3 = eVarT.h().b(dVar);
            int size3 = arrayListB3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayListB3.get(i5);
                i5++;
                eVarT.j((C0086c5) obj3);
            }
            InterfaceC0884b interfaceC0884b = eVarT.i.i;
            if (interfaceC0884b == null || (listE2 = interfaceC0884b.e()) == null) {
                listE2 = EmptyList.b;
            }
            Iterator it = listE2.iterator();
            while (it.hasNext()) {
                ArrayList arrayListB4 = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) it.next()).b(dVar);
                int size4 = arrayListB4.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = arrayListB4.get(i6);
                    i6++;
                    eVarT.j((C0086c5) obj4);
                }
            }
            return;
        }
        if (i == 2 && i2 == 1) {
            y0.x.c(!(((kotlinx.coroutines.flow.p) c0914q.m.b).getValue() instanceof com.oplus.systemui.plugins.shared.template.section.model.media.b));
            com.oplus.systemui.plugins.shared.template.animator.media.immersive.e eVarT2 = y0.t();
            W0 listener = new W0(y0);
            eVarT2.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            CopyOnWriteArrayList copyOnWriteArrayList = eVarT2.m;
            if (!copyOnWriteArrayList.contains(listener)) {
                copyOnWriteArrayList.add(listener);
            }
            com.oplus.systemui.plugins.shared.template.animator.media.immersive.e eVarT3 = y0.t();
            com.oplus.systemui.plugins.shared.template.animator.immersive.d dVar2 = new com.oplus.systemui.plugins.shared.template.animator.immersive.d(true, (eVarT3.isRunning() || eVarT3.d || eVarT3.i()) ? false : true, new Rect(), new Rect(), false, false, false, eVarT3.h, 112);
            com.oplus.systemui.plugins.common.util.o.t("Template", eVarT3.A, "[animateToAlbumMode] " + eVarT3 + " ctx: " + dVar2);
            ArrayList arrayListA = eVarT3.f().a(dVar2);
            int size5 = arrayListA.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayListA.get(i7);
                i7++;
                eVarT3.j((C0086c5) obj5);
            }
            ArrayList arrayListA2 = eVarT3.g().a(dVar2);
            int size6 = arrayListA2.size();
            int i8 = 0;
            while (i8 < size6) {
                Object obj6 = arrayListA2.get(i8);
                i8++;
                eVarT3.j((C0086c5) obj6);
            }
            ArrayList arrayListA3 = eVarT3.h().a(dVar2);
            int size7 = arrayListA3.size();
            int i9 = 0;
            while (i9 < size7) {
                Object obj7 = arrayListA3.get(i9);
                i9++;
                eVarT3.j((C0086c5) obj7);
            }
            InterfaceC0884b interfaceC0884b2 = eVarT3.i.i;
            if (interfaceC0884b2 == null || (listE = interfaceC0884b2.e()) == null) {
                listE = EmptyList.b;
            }
            Iterator it2 = listE.iterator();
            while (it2.hasNext()) {
                ArrayList arrayListA4 = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) it2.next()).a(dVar2);
                int size8 = arrayListA4.size();
                int i10 = 0;
                while (i10 < size8) {
                    Object obj8 = arrayListA4.get(i10);
                    i10++;
                    eVarT3.j((C0086c5) obj8);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0030  */
    public static final void n(Y0 y0) {
        boolean z;
        ViewGroup viewGroup;
        boolean z2 = false;
        if (y0.t.a) {
            z = false;
        } else {
            C0914q c0914q = y0.e;
            if (((Boolean) c0914q.b.g().getValue()).booleanValue() || !((Boolean) ((kotlinx.coroutines.flow.p) c0914q.e.b).getValue()).booleanValue()) {
                z = false;
            } else {
                z = true;
            }
        }
        C0890e c0890e = y0.x;
        boolean z3 = c0890e.q;
        ViewGroup viewGroup2 = c0890e.h;
        Boolean boolValueOf = viewGroup2 != null ? Boolean.valueOf(viewGroup2.isAttachedToWindow()) : null;
        InterfaceC0884b interfaceC0884b = c0890e.i;
        StringBuilder sbN = AbstractC0517rj.n("[setAnimStart] ", z3, ", ", z, ", ");
        sbN.append(boolValueOf);
        sbN.append(", activeRenderer: ");
        sbN.append(interfaceC0884b);
        com.oplus.systemui.plugins.common.util.o.d("Template", "ImmersiveBackgroundController", sbN.toString(), null, 8);
        c0890e.q = z;
        InterfaceC0884b interfaceC0884b2 = c0890e.i;
        if (interfaceC0884b2 != null) {
            if (z && (viewGroup = c0890e.h) != null && viewGroup.isAttachedToWindow()) {
                z2 = true;
            }
            interfaceC0884b2.f(z2);
        }
    }

    public static void r(D7 d7, int i) {
        d7.d(i, 3);
        d7.d(i, 4);
        d7.d(i, 6);
        d7.d(i, 7);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Object a() {
        return this.g;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.common.a b() {
        ViewParent parent;
        super.b();
        ViewGroup viewGroup = this.f;
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        ViewParent parent2 = viewGroup.getParent();
        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup2 != null) {
            viewGroup2.setClipChildren(false);
            viewGroup2.setClipToPadding(false);
        }
        ViewParent parent3 = viewGroup.getParent();
        ViewParent parent4 = parent3 != null ? parent3.getParent() : null;
        ViewGroup viewGroup3 = parent4 instanceof ViewGroup ? (ViewGroup) parent4 : null;
        if (viewGroup3 != null) {
            viewGroup3.setClipChildren(false);
            viewGroup3.setClipToPadding(false);
        }
        ViewParent parent5 = viewGroup.getParent();
        ViewParent parent6 = (parent5 == null || (parent = parent5.getParent()) == null) ? null : parent.getParent();
        ViewGroup viewGroup4 = parent6 instanceof ViewGroup ? (ViewGroup) parent6 : null;
        if (viewGroup4 != null) {
            viewGroup4.setClipChildren(false);
            viewGroup4.setClipToPadding(false);
        }
        final int i = 0;
        this.k.setOnImageShapeChanged(new Function1(this) { // from class: com.oplus.systemui.plugins.shared.template.section.media.U0
            public final /* synthetic */ Y0 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SmartShapeableImageView.ImageType imageType = (SmartShapeableImageView.ImageType) obj;
                switch (i) {
                    case 0:
                        Intrinsics.checkNotNullParameter(imageType, "<unused var>");
                        Y0 y0 = this.c;
                        y0.o(y0.k, null);
                        y0.p(((Number) ((kotlinx.coroutines.flow.p) y0.e.f.b).getValue()).intValue());
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(imageType, "<unused var>");
                        Y0 y1 = this.c;
                        y1.o(y1.l, null);
                        y1.p(((Number) ((kotlinx.coroutines.flow.p) y1.e.f.b).getValue()).intValue());
                        break;
                }
                return Unit.a;
            }
        });
        final int i2 = 1;
        this.l.setOnImageShapeChanged(new Function1(this) { // from class: com.oplus.systemui.plugins.shared.template.section.media.U0
            public final /* synthetic */ Y0 c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                SmartShapeableImageView.ImageType imageType = (SmartShapeableImageView.ImageType) obj;
                switch (i2) {
                    case 0:
                        Intrinsics.checkNotNullParameter(imageType, "<unused var>");
                        Y0 y0 = this.c;
                        y0.o(y0.k, null);
                        y0.p(((Number) ((kotlinx.coroutines.flow.p) y0.e.f.b).getValue()).intValue());
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(imageType, "<unused var>");
                        Y0 y1 = this.c;
                        y1.o(y1.l, null);
                        y1.p(((Number) ((kotlinx.coroutines.flow.p) y1.e.f.b).getValue()).intValue());
                        break;
                }
                return Unit.a;
            }
        });
        this.v.b = this;
        com.oplus.systemui.plugins.shared.template.common.a aVarA = com.oplus.systemui.plugins.shared.template.common.b.a(viewGroup, Nf.a.e, new MediaPlayerImmersiveSection$bind$6(this, null));
        this.u = aVarA;
        return aVarA;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final com.oplus.systemui.plugins.shared.template.section.viewmodel.a c() {
        return this.e;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final void dispose() {
        super.dispose();
        com.oplus.systemui.plugins.shared.template.common.a aVar = this.u;
        if (aVar != null) {
            aVar.dispose();
        }
        this.u = null;
        this.f.removeOnLayoutChangeListener(this.H);
        this.v.b = null;
        this.k.setOnImageShapeChanged(null);
        this.l.setOnImageShapeChanged(null);
        com.oplus.systemui.plugins.shared.template.animator.media.immersive.e eVarT = t();
        eVarT.f.removeOnAttachStateChangeListener(eVarT.z);
        C0890e c0890e = this.x;
        InterfaceC0884b interfaceC0884b = c0890e.i;
        if (interfaceC0884b != null) {
            interfaceC0884b.dispose();
        }
        c0890e.e.dispose();
        c0890e.f.dispose();
        c0890e.g.dispose();
        ValueAnimator valueAnimator = c0890e.t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        c0890e.t = null;
        c0890e.r.setImageDrawable(null);
        c0890e.s.setImageDrawable(null);
        c0890e.u = null;
        ViewGroup viewGroup = c0890e.h;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        ViewGroup viewGroup2 = c0890e.h;
        if (viewGroup2 != null) {
            viewGroup2.removeOnAttachStateChangeListener(c0890e.w);
        }
        c0890e.h = null;
        c0890e.i = null;
        c0890e.k = null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.d, com.oplus.systemui.plugins.shared.template.section.entity.w
    public final Map g() {
        return this.h;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.entity.w
    public final ViewGroup h() {
        return this.f;
    }

    public final void o(SmartShapeableImageView smartShapeableImageView, MediaPlayerImmersiveSection$ImmersiveLayoutMode mediaPlayerImmersiveSection$ImmersiveLayoutMode) {
        if (mediaPlayerImmersiveSection$ImmersiveLayoutMode == null) {
            mediaPlayerImmersiveSection$ImmersiveLayoutMode = x(((Number) ((kotlinx.coroutines.flow.p) this.e.f.b).getValue()).intValue());
        }
        boolean z = mediaPlayerImmersiveSection$ImmersiveLayoutMode == MediaPlayerImmersiveSection$ImmersiveLayoutMode.c;
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveSection", "applyFoldLargeAlbumArtSizeIfNeeded layoutMode: " + mediaPlayerImmersiveSection$ImmersiveLayoutMode + ", isSmallTablet: " + this.A + ", " + smartShapeableImageView.getImageShapeType(), null, 8);
        boolean z2 = this.y;
        if (!z2 && !u() && !z) {
            ViewGroup.LayoutParams layoutParams = this.z;
            if (layoutParams == null || smartShapeableImageView.getLayoutParams() == layoutParams) {
                return;
            }
            smartShapeableImageView.setLayoutParams(layoutParams);
            return;
        }
        if (this.z == null) {
            this.z = new FrameLayout.LayoutParams(smartShapeableImageView.getLayoutParams());
        }
        Context context = this.d;
        int dimensionPixelSize = z ? context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_tablet_portrait_width) : context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_fold_album_art_max_size);
        ViewGroup.LayoutParams layoutParams2 = smartShapeableImageView.getLayoutParams();
        FrameLayout.LayoutParams layoutParams3 = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
        if (layoutParams3 == null) {
            layoutParams3 = new FrameLayout.LayoutParams(smartShapeableImageView.getLayoutParams());
        }
        layoutParams3.gravity = 17;
        int iOrdinal = smartShapeableImageView.getImageShapeType().ordinal();
        if (iOrdinal == 0) {
            layoutParams3.width = u() ? -2 : dimensionPixelSize;
            if (u()) {
                dimensionPixelSize = -2;
            }
            layoutParams3.height = dimensionPixelSize;
        } else if (iOrdinal == 1) {
            layoutParams3.width = (u() || z || z2) ? -2 : dimensionPixelSize;
            if (!z && !z2) {
                dimensionPixelSize = -2;
            }
            layoutParams3.height = dimensionPixelSize;
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            layoutParams3.width = (z || z2) ? dimensionPixelSize : -2;
            if (u() || z || z2) {
                dimensionPixelSize = -2;
            }
            layoutParams3.height = dimensionPixelSize;
        }
        smartShapeableImageView.setLayoutParams(layoutParams3);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0406  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d9  */
    public final void p(int i) {
        int i2;
        int height;
        int i3;
        ViewGroup viewGroup = this.f;
        ConstraintLayout constraintLayout = viewGroup instanceof ConstraintLayout ? (ConstraintLayout) viewGroup : null;
        if (constraintLayout == null) {
            return;
        }
        boolean z = this.y;
        Context context = this.d;
        if (z || u()) {
            this.B = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_large_album_art_margin_top_fold);
            this.C = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_large_album_art_margin_bottom_fold);
            this.D = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_lyric_top_fold);
            this.F = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_lyric_bottom_fold);
        }
        MediaPlayerImmersiveSection$ImmersiveLayoutMode mediaPlayerImmersiveSection$ImmersiveLayoutModeX = x(i);
        boolean zD = com.oplus.systemui.plugins.common.config.a.d();
        boolean zC = com.oplus.systemui.plugins.common.config.a.c();
        StringBuilder sb = new StringBuilder("applyLayoutConstraintsForDevice orientation:");
        sb.append(i);
        sb.append(", layoutMode:");
        sb.append(mediaPlayerImmersiveSection$ImmersiveLayoutModeX);
        sb.append(", isSmallTablet:");
        com.heytap.log.a.A(sb, this.A, " tfl:", zD, "/");
        sb.append(zC);
        sb.append("/");
        sb.append(this.r);
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveSection", sb.toString(), null, 8);
        ViewParent parent = viewGroup.getParent();
        ConstraintLayout constraintLayout2 = parent instanceof ConstraintLayout ? (ConstraintLayout) parent : null;
        if (constraintLayout2 != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            C0589u7 c0589u7 = layoutParams instanceof C0589u7 ? (C0589u7) layoutParams : null;
            if (c0589u7 != null) {
                int iOrdinal = mediaPlayerImmersiveSection$ImmersiveLayoutModeX.ordinal();
                if (iOrdinal == 1) {
                    ((ViewGroup.MarginLayoutParams) c0589u7).width = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_tablet_portrait_width);
                    ((ViewGroup.MarginLayoutParams) c0589u7).height = -1;
                    c0589u7.q = 0;
                    c0589u7.s = 0;
                    c0589u7.z = 0.5f;
                    c0589u7.h = 0;
                    c0589u7.k = 0;
                    c0589u7.A = 0.5f;
                } else if (iOrdinal == 2) {
                    ((ViewGroup.MarginLayoutParams) c0589u7).width = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_fold_container_width);
                    ((ViewGroup.MarginLayoutParams) c0589u7).height = -1;
                    c0589u7.q = 0;
                    c0589u7.s = 0;
                    c0589u7.z = 0.5f;
                    c0589u7.h = -1;
                    c0589u7.k = -1;
                    c0589u7.A = 0.5f;
                } else if (iOrdinal == 3) {
                    ((ViewGroup.MarginLayoutParams) c0589u7).width = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_tablet_land_width);
                    ((ViewGroup.MarginLayoutParams) c0589u7).height = -1;
                    c0589u7.q = 0;
                    c0589u7.s = 0;
                    c0589u7.z = 0.5f;
                    c0589u7.h = 0;
                    c0589u7.k = 0;
                    c0589u7.A = 0.5f;
                } else if (iOrdinal == 4 || iOrdinal == 5) {
                    ((ViewGroup.MarginLayoutParams) c0589u7).width = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_fold_container_width);
                    ((ViewGroup.MarginLayoutParams) c0589u7).height = -1;
                    c0589u7.q = 0;
                    c0589u7.s = 0;
                    c0589u7.z = 0.5f;
                    c0589u7.h = -1;
                    c0589u7.k = -1;
                    c0589u7.A = 0.5f;
                } else {
                    ((ViewGroup.MarginLayoutParams) c0589u7).width = -1;
                    ((ViewGroup.MarginLayoutParams) c0589u7).height = -1;
                    c0589u7.q = -1;
                    c0589u7.s = -1;
                    c0589u7.h = -1;
                    c0589u7.k = -1;
                }
                viewGroup.setLayoutParams(c0589u7);
                constraintLayout2.requestLayout();
            }
        }
        if (mediaPlayerImmersiveSection$ImmersiveLayoutModeX == MediaPlayerImmersiveSection$ImmersiveLayoutMode.b) {
            return;
        }
        D7 d7 = new D7();
        d7.e(constraintLayout);
        int iOrdinal2 = mediaPlayerImmersiveSection$ImmersiveLayoutModeX.ordinal();
        ViewGroup viewGroup2 = this.m;
        C0914q c0914q = this.e;
        int i4 = this.q;
        int i5 = this.p;
        if (iOrdinal2 == 1) {
            o(this.k, mediaPlayerImmersiveSection$ImmersiveLayoutModeX);
            o(this.l, mediaPlayerImmersiveSection$ImmersiveLayoutModeX);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_tablet_portrait_width);
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_album_lyric_gap);
            int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_lyric_height_threshold_tablet_portrait);
            boolean z2 = viewGroup2 != null && viewGroup2.getVisibility() == 0 && c0914q.q();
            com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveSection", AbstractC0517rj.j("portraitLayoutConstraints hasLyric:", z2), null, 8);
            r(d7, i5);
            d7.c(i5);
            d7.i(i5, -2);
            d7.l(i5).d.U = dimensionPixelSize;
            d7.p(i5, 6, 0);
            d7.p(i5, 7, 0);
            r(d7, i4);
            d7.i(i4, 0);
            d7.l(i4).d.V = -1;
            d7.c(i4);
            if (z2) {
                int height2 = (constraintLayout.getHeight() - constraintLayout.getPaddingTop()) - constraintLayout.getPaddingBottom();
                if (height2 <= 0 || (i2 = ((height2 - dimensionPixelSize2) - this.F) - dimensionPixelSize3) >= dimensionPixelSize) {
                    i2 = dimensionPixelSize;
                } else if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= dimensionPixelSize && (height = (constraintLayout.getHeight() - constraintLayout.getPaddingTop()) - constraintLayout.getPaddingBottom()) > 0) {
                    int i6 = (height - this.F) - ((i2 + dimensionPixelSize2) + dimensionPixelSize3);
                    if (i6 > 0) {
                        i3 = i6 / 2;
                    } else {
                        i3 = 0;
                    }
                } else {
                    i3 = 0;
                }
                d7.h(i5, -2);
                d7.l(i5).d.V = i2;
                d7.g(this.p, 3, 0, 3, i3);
                d7.h(i4, 0);
                d7.g(this.q, 3, this.p, 4, dimensionPixelSize2);
                d7.g(this.q, 4, 0, 4, this.F);
                d7 = d7;
            } else {
                d7.h(i5, -2);
                d7.l(i5).d.V = dimensionPixelSize;
                d7.h(i4, -2);
                d7.f(i5, 3, 0, 3);
                d7.f(i5, 4, 0, 4);
                d7.f(i5, 6, 0, 6);
                d7.f(i5, 7, 0, 7);
                d7.o(0.5f, i5);
                d7.q(0.5f, i5);
                d7.f(i4, 3, 0, 3);
                d7.f(i4, 4, 0, 4);
                d7.f(i4, 6, 0, 6);
                d7.f(i4, 7, 0, 7);
            }
            d7.a(constraintLayout);
            return;
        }
        if (iOrdinal2 == 2) {
            r(d7, i5);
            d7.g(this.p, 3, 0, 3, this.B);
            d7.g(this.p, 4, this.q, 3, this.C);
            d7.c(i5);
            d7.i(i5, 0);
            d7.h(i5, 0);
            d7.l(i5).d.Z = !c0914q.q() ? 0.89f : 0.5f;
            d7.l(i5).d.v = "1:1";
            r(d7, i4);
            d7.g(this.q, 3, this.p, 4, this.D);
            d7.g(this.q, 4, 0, 4, this.F);
            d7.c(i4);
            d7.i(i4, 0);
            d7.h(i4, 0);
            d7.a(constraintLayout);
            return;
        }
        if (iOrdinal2 == 3) {
            r(d7, i5);
            d7.g(this.p, 3, 0, 3, this.B);
            d7.g(this.p, 4, 0, 4, this.C);
            d7.f(i5, 6, 0, 6);
            d7.f(i5, 7, i4, 6);
            d7.i(i5, 0);
            d7.h(i5, 0);
            d7.l(i5).d.v = "1:1";
            r(d7, i4);
            d7.g(this.q, 3, this.p, 3, this.D);
            d7.g(this.q, 4, 0, 4, this.F);
            d7.f(i4, 6, i5, 7);
            d7.f(i4, 7, 0, 7);
            d7.i(i4, 0);
            d7.h(i4, 0);
            int[] iArr = {i5, i4};
            d7.l(iArr[0]).d.Q = 2;
            d7.g(iArr[0], 6, 0, 6, -1);
            d7.g(iArr[1], 6, iArr[0], 7, -1);
            d7.g(iArr[0], 7, iArr[1], 6, -1);
            d7.g(iArr[1], 7, 0, 7, -1);
            d7.o(0.5f, i5);
            d7.p(i4, 6, this.E);
            d7.a(constraintLayout);
            return;
        }
        if (iOrdinal2 == 4 || iOrdinal2 == 5) {
            boolean z3 = viewGroup2 != null && viewGroup2.getVisibility() == 0 && c0914q.q();
            boolean z4 = this.x.r.getImageShapeType() == SmartShapeableImageView.ImageType.c;
            r(d7, i5);
            d7.i(i5, -2);
            d7.h(i5, -2);
            r(d7, i4);
            if (z3) {
                d7.f(i5, 6, 0, 6);
                d7.f(i5, 3, 0, 3);
                d7.f(i5, 4, 0, 4);
                d7.q(0.5f, i5);
                d7.g(this.q, 6, this.p, 7, this.E);
                d7.f(i4, 7, 0, 7);
                if (z4) {
                    d7.g(this.q, 3, 0, 3, this.D);
                    d7.g(this.q, 4, 0, 4, this.F);
                    d7 = d7;
                } else {
                    d7.f(i4, 3, i5, 3);
                    d7.f(i4, 4, i5, 4);
                }
                d7.i(i4, 0);
                d7.h(i4, 0);
            } else {
                d7.f(i5, 6, 0, 6);
                d7.f(i5, 7, 0, 7);
                d7.f(i5, 3, 0, 3);
                d7.f(i5, 4, 0, 4);
                d7.o(0.5f, i5);
                d7.q(0.5f, i5);
                d7.f(i4, 3, 0, 3);
                d7.f(i4, 4, 0, 4);
                d7.f(i4, 6, 0, 6);
                d7.f(i4, 7, 0, 7);
                d7.i(i4, 0);
                d7.h(i4, 0);
            }
            d7.a(constraintLayout);
        }
    }

    public final void q(ViewGroup host) {
        Intrinsics.checkNotNullParameter(host, "host");
        C0890e c0890e = this.x;
        c0890e.getClass();
        Intrinsics.checkNotNullParameter(host, "host");
        com.oplus.systemui.plugins.common.util.o.t("Template", "ImmersiveBackgroundController", "[bindHost] " + host);
        c0890e.h = host;
        com.oplus.systemui.livealert.classic.origin.n nVar = c0890e.w;
        host.removeOnAttachStateChangeListener(nVar);
        host.addOnAttachStateChangeListener(nVar);
        host.removeAllViews();
        c0890e.i = null;
        c0890e.k = null;
        c0890e.r = c0890e.a;
        c0890e.s = c0890e.b;
        com.oplus.systemui.plugins.shared.template.section.model.media.g gVar = (com.oplus.systemui.plugins.shared.template.section.model.media.g) ((kotlinx.coroutines.flow.p) this.e.m.b).getValue();
        if (gVar instanceof com.oplus.systemui.plugins.shared.template.section.model.media.a) {
            c0890e.g((com.oplus.systemui.plugins.shared.template.section.model.media.a) gVar);
        }
    }

    public final void s(String str) {
        boolean z = this.r;
        boolean z2 = z || this.i;
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveSection", "enterLyricsMode : " + z + " " + this.i, null, 8);
        C0890e c0890e = this.x;
        C0914q c0914q = this.e;
        if (!z2) {
            if (this.j) {
                com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveSection", "enter single lyrics mode,reason:".concat(str), null, 8);
                this.i = false;
                c0890e.c(!(((kotlinx.coroutines.flow.p) c0914q.m.b).getValue() instanceof com.oplus.systemui.plugins.shared.template.section.model.media.b));
                this.n.setVisibility(8);
                Bundle bundle = new Bundle();
                bundle.putBoolean(CardAction.LIFE_CIRCLE_VALUE_SHOW, false);
                com.oplus.systemui.plugins.shared.template.page.entity.i iVar = this.b;
                if (iVar != null) {
                    iVar.h(bundle, "showMediaCardAlbumArt");
                    return;
                }
                return;
            }
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(CardAction.LIFE_CIRCLE_VALUE_SHOW, !z);
        com.oplus.systemui.plugins.shared.template.page.entity.i iVar2 = this.b;
        if (iVar2 != null) {
            iVar2.h(bundle2, "showMediaCardAlbumArt");
        }
        boolean zQ = c0914q.q();
        if (this.i) {
            v(zQ, false);
            return;
        }
        this.i = true;
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveSection", "enter multi lyrics mode: ".concat(str), null, 8);
        c0890e.c(true);
        v(zQ, true);
    }

    public final com.oplus.systemui.plugins.shared.template.animator.media.immersive.e t() {
        return (com.oplus.systemui.plugins.shared.template.animator.media.immersive.e) this.J.getValue();
    }

    public final boolean u() {
        return com.oplus.systemui.plugins.common.config.a.d() && this.s && ((Number) ((kotlinx.coroutines.flow.p) this.e.f.b).getValue()).intValue() == 2;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0014  */
    /* JADX WARN: Code duplicated, block: B:11:0x0016 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:12:0x0018  */
    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    public final void v(boolean z, boolean z2) {
        int i;
        boolean z3 = true;
        ViewGroup viewGroup = this.m;
        if (viewGroup == null) {
            if (viewGroup != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                viewGroup.setVisibility(i);
            }
            z2 = true;
        } else {
            if ((viewGroup.getVisibility() == 0) != z) {
                if (viewGroup != null) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    viewGroup.setVisibility(i);
                }
                z2 = true;
            }
        }
        LyricsRecyclerView lyricsRecyclerView = this.n;
        if ((lyricsRecyclerView.getVisibility() == 0) != z) {
            lyricsRecyclerView.setVisibility(z ? 0 : 8);
        } else {
            z3 = z2;
        }
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaPlayerImmersiveSection", "lyricIsVisible isVisible: " + z + ", changed: " + z3, null, 8);
        if (z3) {
            if (com.oplus.systemui.plugins.common.config.a.d() || (this.r && com.oplus.systemui.plugins.common.config.a.c())) {
                p(this.d.getResources().getConfiguration().orientation);
            }
        }
    }

    public final void w(com.oplus.systemui.plugins.shared.template.section.model.media.h hVar) {
        if (this.r && ((Boolean) ((kotlinx.coroutines.flow.p) this.e.e.b).getValue()).booleanValue()) {
            List list = hVar.a;
            v(!(list == null || list.isEmpty()), false);
        }
        if (this.t.a) {
            this.w = hVar;
            return;
        }
        this.w = null;
        InterfaceC0206ge interfaceC0206ge = LyricsRecyclerView.A;
        this.n.o(hVar, true);
    }

    public final MediaPlayerImmersiveSection$ImmersiveLayoutMode x(int i) {
        if (!com.oplus.systemui.plugins.common.config.a.d()) {
            return (com.oplus.systemui.plugins.common.config.a.c() && this.r) ? MediaPlayerImmersiveSection$ImmersiveLayoutMode.g : MediaPlayerImmersiveSection$ImmersiveLayoutMode.b;
        }
        boolean z = this.A;
        if (i == 2) {
            return z ? MediaPlayerImmersiveSection$ImmersiveLayoutMode.f : MediaPlayerImmersiveSection$ImmersiveLayoutMode.e;
        }
        return z ? MediaPlayerImmersiveSection$ImmersiveLayoutMode.d : MediaPlayerImmersiveSection$ImmersiveLayoutMode.c;
    }

    public final void y(boolean z) {
        this.e.c.g(Boolean.valueOf(z));
    }
}
