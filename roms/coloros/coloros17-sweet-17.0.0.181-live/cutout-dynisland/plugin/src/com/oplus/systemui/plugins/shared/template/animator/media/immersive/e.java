package com.oplus.systemui.plugins.shared.template.animator.media.immersive;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.plugins.anim.AnimListener;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.oplus.systemui.livealert.classic.origin.n;
import com.oplus.systemui.livealert.seedling.origin.C0019e;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.systemui.plugins.shared.template.component.media.view.SmartShapeableImageView;
import com.oplus.systemui.plugins.shared.template.section.media.C0890e;
import com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b;
import com.oplus.systemui.plugins.shared.template.section.media.W0;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e extends com.oplus.systemui.plugins.shared.template.animator.spring.a implements AnimListener {
    public final String A;
    public final Context e;
    public final ViewGroup f;
    public boolean g;
    public boolean h;
    public final C0890e i;
    public final com.oplus.systemui.plugins.shared.template.page.entity.i j;
    public final ArrayList k;
    public boolean l;
    public final CopyOnWriteArrayList m;
    public final SmartShapeableImageView n;
    public final SmartShapeableImageView o;
    public final View p;
    public final InterfaceC0206ge q;
    public final InterfaceC0206ge r;
    public final InterfaceC0206ge s;
    public final InterfaceC0206ge t;
    public final InterfaceC0206ge u;
    public final CopyOnWriteArrayList v;
    public int w;
    public int x;
    public Bundle y;
    public final n z;

    public e(Context context, ViewGroup rootView, boolean z, boolean z2, C0890e bgController, com.oplus.systemui.plugins.shared.template.page.entity.i iVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(bgController, "bgController");
        this.e = context;
        this.f = rootView;
        this.g = z;
        this.h = z2;
        this.i = bgController;
        this.j = iVar;
        this.k = new ArrayList();
        this.m = new CopyOnWriteArrayList();
        View viewFindViewById = rootView.findViewById(R.id.img_large_album_art);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.n = (SmartShapeableImageView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.img_large_album_art_next);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.o = (SmartShapeableImageView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.lyrics_recycler_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.p = viewFindViewById3;
        final int i = 0;
        this.q = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.media.immersive.c
            public final /* synthetic */ e c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        SmartShapeableImageView smartShapeableImageView = this.c.n;
                        return new b(smartShapeableImageView, new a(0, smartShapeableImageView));
                    case 1:
                        SmartShapeableImageView smartShapeableImageView2 = this.c.o;
                        return new b(smartShapeableImageView2, new a(0, smartShapeableImageView2));
                    case 2:
                        View view = this.c.p;
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(view, new a(1, view));
                    case 3:
                        return new f(this.c.p);
                    default:
                        return new g(this.c.p);
                }
            }
        });
        final int i2 = 1;
        this.r = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.media.immersive.c
            public final /* synthetic */ e c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        SmartShapeableImageView smartShapeableImageView = this.c.n;
                        return new b(smartShapeableImageView, new a(0, smartShapeableImageView));
                    case 1:
                        SmartShapeableImageView smartShapeableImageView2 = this.c.o;
                        return new b(smartShapeableImageView2, new a(0, smartShapeableImageView2));
                    case 2:
                        View view = this.c.p;
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(view, new a(1, view));
                    case 3:
                        return new f(this.c.p);
                    default:
                        return new g(this.c.p);
                }
            }
        });
        final int i3 = 2;
        this.s = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.media.immersive.c
            public final /* synthetic */ e c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        SmartShapeableImageView smartShapeableImageView = this.c.n;
                        return new b(smartShapeableImageView, new a(0, smartShapeableImageView));
                    case 1:
                        SmartShapeableImageView smartShapeableImageView2 = this.c.o;
                        return new b(smartShapeableImageView2, new a(0, smartShapeableImageView2));
                    case 2:
                        View view = this.c.p;
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(view, new a(1, view));
                    case 3:
                        return new f(this.c.p);
                    default:
                        return new g(this.c.p);
                }
            }
        });
        final int i4 = 3;
        this.t = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.media.immersive.c
            public final /* synthetic */ e c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        SmartShapeableImageView smartShapeableImageView = this.c.n;
                        return new b(smartShapeableImageView, new a(0, smartShapeableImageView));
                    case 1:
                        SmartShapeableImageView smartShapeableImageView2 = this.c.o;
                        return new b(smartShapeableImageView2, new a(0, smartShapeableImageView2));
                    case 2:
                        View view = this.c.p;
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(view, new a(1, view));
                    case 3:
                        return new f(this.c.p);
                    default:
                        return new g(this.c.p);
                }
            }
        });
        final int i5 = 4;
        this.u = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.media.immersive.c
            public final /* synthetic */ e c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i5) {
                    case 0:
                        SmartShapeableImageView smartShapeableImageView = this.c.n;
                        return new b(smartShapeableImageView, new a(0, smartShapeableImageView));
                    case 1:
                        SmartShapeableImageView smartShapeableImageView2 = this.c.o;
                        return new b(smartShapeableImageView2, new a(0, smartShapeableImageView2));
                    case 2:
                        View view = this.c.p;
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(view, new a(1, view));
                    case 3:
                        return new f(this.c.p);
                    default:
                        return new g(this.c.p);
                }
            }
        });
        this.v = new CopyOnWriteArrayList();
        this.w = -1;
        this.x = -1;
        this.y = new Bundle();
        n nVar = new n(i5, this);
        this.z = nVar;
        addListener(this);
        rootView.addOnAttachStateChangeListener(nVar);
        b albumArtAnimator = f();
        b albumArtAnimatorNext = g();
        bgController.getClass();
        Intrinsics.checkNotNullParameter(albumArtAnimator, "albumArtAnimator");
        Intrinsics.checkNotNullParameter(albumArtAnimatorNext, "albumArtAnimatorNext");
        bgController.l = albumArtAnimator;
        bgController.m = albumArtAnimatorNext;
        this.A = "ImmersiveStateAnimator";
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.spring.a
    public final void a(int i, int i2, Bundle extras, boolean z) {
        List<com.oplus.systemui.plugins.shared.template.animator.immersive.a> listE;
        Intrinsics.checkNotNullParameter(extras, "extras");
        boolean zC = com.oplus.systemui.plugins.common.config.a.c();
        Context context = this.e;
        if ((zC && context.getResources().getBoolean(R.bool.config_qs_large_screen)) || (com.oplus.systemui.plugins.common.config.a.d() && context.getResources().getConfiguration().orientation == 2)) {
            com.oplus.systemui.plugins.shared.template.animator.immersive.a aVarH = h();
            f newStrategy = (f) this.t.getValue();
            aVarH.getClass();
            Intrinsics.checkNotNullParameter(newStrategy, "newStrategy");
            aVarH.b = newStrategy;
        } else if (com.oplus.systemui.plugins.common.config.a.d() && context.getResources().getConfiguration().orientation == 1) {
            com.oplus.systemui.plugins.shared.template.animator.immersive.a aVarH2 = h();
            g newStrategy2 = (g) this.u.getValue();
            aVarH2.getClass();
            Intrinsics.checkNotNullParameter(newStrategy2, "newStrategy");
            aVarH2.b = newStrategy2;
        }
        this.x = i2;
        this.w = i;
        this.y = extras;
        String str = this.A;
        if (!z) {
            o.t("Template", str, "[buildAnimations] wait start");
            return;
        }
        Rect rect = (Rect) extras.getParcelable("capsuleBounds", Rect.class);
        if (rect == null) {
            rect = new Rect();
        }
        Rect rect2 = rect;
        Rect rect3 = (Rect) extras.getParcelable("cardBounds", Rect.class);
        if (rect3 == null) {
            rect3 = new Rect();
        }
        int i3 = 0;
        com.oplus.systemui.plugins.shared.template.animator.immersive.d dVar = new com.oplus.systemui.plugins.shared.template.animator.immersive.d(true, (isRunning() || this.d || i()) ? false : true, rect2, rect3, false, false, false, this.h, 112);
        if (i >= 0 && i2 >= 0) {
            Iterator it = this.v.iterator();
            while (it.hasNext()) {
                ((com.oplus.systemui.plugins.shared.template.animator.immersive.e) it.next()).a(i, i2);
            }
        }
        o.t("Template", str, "[buildAnimations] ctx: " + dVar + ", toState: " + i2 + ", fromState: " + i);
        InterfaceC0884b interfaceC0884b = this.i.i;
        if (interfaceC0884b == null || (listE = interfaceC0884b.e()) == null) {
            listE = EmptyList.b;
        }
        for (com.oplus.systemui.plugins.shared.template.animator.immersive.a aVar : listE) {
            int i4 = this.w;
            if (i4 == 1 && this.x == 2) {
                ArrayList arrayListD = aVar.d(dVar);
                int size = arrayListD.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayListD.get(i5);
                    i5++;
                    c((C0086c5) obj);
                }
            } else if (i4 == 2 && this.x == 1) {
                ArrayList arrayListF = aVar.f(dVar);
                int size2 = arrayListF.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj2 = arrayListF.get(i6);
                    i6++;
                    c((C0086c5) obj2);
                }
            } else if (i4 == 0 && this.x == 2) {
                ArrayList arrayListE = aVar.e(dVar);
                int size3 = arrayListE.size();
                int i7 = 0;
                while (i7 < size3) {
                    Object obj3 = arrayListE.get(i7);
                    i7++;
                    c((C0086c5) obj3);
                }
            } else if (i4 == 2 && this.x == 0) {
                ArrayList arrayListG = aVar.g(dVar);
                int size4 = arrayListG.size();
                int i8 = 0;
                while (i8 < size4) {
                    Object obj4 = arrayListG.get(i8);
                    i8++;
                    c((C0086c5) obj4);
                }
            }
        }
        int i9 = this.w;
        View view = this.p;
        if (i9 == 1 && this.x == 2) {
            if (!this.g) {
                ArrayList arrayListD2 = f().d(dVar);
                int size5 = arrayListD2.size();
                int i10 = 0;
                while (i10 < size5) {
                    Object obj5 = arrayListD2.get(i10);
                    i10++;
                    c((C0086c5) obj5);
                }
                ArrayList arrayListD3 = g().d(dVar);
                int size6 = arrayListD3.size();
                int i11 = 0;
                while (i11 < size6) {
                    Object obj6 = arrayListD3.get(i11);
                    i11++;
                    c((C0086c5) obj6);
                }
            }
            if (context.getResources().getBoolean(R.bool.config_qs_large_screen) || this.g) {
                view.setVisibility(0);
                ArrayList arrayListD4 = h().d(dVar);
                int size7 = arrayListD4.size();
                while (i3 < size7) {
                    Object obj7 = arrayListD4.get(i3);
                    i3++;
                    c((C0086c5) obj7);
                }
                return;
            }
            return;
        }
        if (i9 == 2 && this.x == 1) {
            if (!this.g) {
                ArrayList arrayListF2 = f().f(dVar);
                int size8 = arrayListF2.size();
                int i12 = 0;
                while (i12 < size8) {
                    Object obj8 = arrayListF2.get(i12);
                    i12++;
                    c((C0086c5) obj8);
                }
                ArrayList arrayListF3 = g().f(dVar);
                int size9 = arrayListF3.size();
                int i13 = 0;
                while (i13 < size9) {
                    Object obj9 = arrayListF3.get(i13);
                    i13++;
                    c((C0086c5) obj9);
                }
            }
            if (context.getResources().getBoolean(R.bool.config_qs_large_screen) || this.g) {
                ArrayList arrayListF4 = h().f(dVar);
                int size10 = arrayListF4.size();
                while (i3 < size10) {
                    Object obj10 = arrayListF4.get(i3);
                    i3++;
                    c((C0086c5) obj10);
                }
                return;
            }
            return;
        }
        if (i9 == 0 && this.x == 2) {
            if (!this.g) {
                ArrayList arrayListE2 = f().e(dVar);
                int size11 = arrayListE2.size();
                int i14 = 0;
                while (i14 < size11) {
                    Object obj11 = arrayListE2.get(i14);
                    i14++;
                    c((C0086c5) obj11);
                }
                ArrayList arrayListE3 = g().e(dVar);
                int size12 = arrayListE3.size();
                int i15 = 0;
                while (i15 < size12) {
                    Object obj12 = arrayListE3.get(i15);
                    i15++;
                    c((C0086c5) obj12);
                }
            }
            if (context.getResources().getBoolean(R.bool.config_qs_large_screen) || this.g) {
                view.setVisibility(0);
                ArrayList arrayListE4 = h().e(dVar);
                int size13 = arrayListE4.size();
                while (i3 < size13) {
                    Object obj13 = arrayListE4.get(i3);
                    i3++;
                    c((C0086c5) obj13);
                }
                return;
            }
            return;
        }
        if (i9 == 2 && this.x == 0) {
            if (!this.g) {
                ArrayList arrayListG2 = f().g(dVar);
                int size14 = arrayListG2.size();
                int i16 = 0;
                while (i16 < size14) {
                    Object obj14 = arrayListG2.get(i16);
                    i16++;
                    c((C0086c5) obj14);
                }
                ArrayList arrayListG3 = g().g(dVar);
                int size15 = arrayListG3.size();
                int i17 = 0;
                while (i17 < size15) {
                    Object obj15 = arrayListG3.get(i17);
                    i17++;
                    c((C0086c5) obj15);
                }
            }
            if (context.getResources().getBoolean(R.bool.config_qs_large_screen) || this.g) {
                ArrayList arrayListG4 = h().g(dVar);
                int size16 = arrayListG4.size();
                while (i3 < size16) {
                    Object obj16 = arrayListG4.get(i3);
                    i3++;
                    c((C0086c5) obj16);
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.spring.a
    public final String b() {
        return this.A;
    }

    public final b f() {
        return (b) this.q.getValue();
    }

    public final b g() {
        return (b) this.r.getValue();
    }

    public final com.oplus.systemui.plugins.shared.template.animator.immersive.a h() {
        return (com.oplus.systemui.plugins.shared.template.animator.immersive.a) this.s.getValue();
    }

    public final boolean i() {
        ArrayList arrayList = this.k;
        if (arrayList == null || !arrayList.isEmpty()) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((C0086c5) obj).i) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void j(C0086c5 c0086c5) {
        ArrayList arrayList = this.k;
        if (arrayList.contains(c0086c5)) {
            return;
        }
        o.d("Template", this.A, "[manageInternalAnimation] " + this + " " + c0086c5 + ", running: " + c0086c5.i + ", internal: " + this.l, null, 8);
        arrayList.add(c0086c5);
        if (!c0086c5.i) {
            c0086c5.b(new d(this, c0086c5));
        } else if (!this.l) {
            this.l = true;
            k();
        }
        c0086c5.a(new C0019e(this, c0086c5, 2));
    }

    public final void k() {
        o.t("Template", this.A, "[manageInternalAnimation] notifyInternalStart");
        Trace.asyncTraceBegin(Trace.TRACE_TAG_VIEW, "ImmersiveStateAnimator#InternalAnimation", hashCode());
        com.oplus.systemui.plugins.shared.template.page.entity.i iVar = this.j;
        if (iVar != null) {
            Bundle bundle = new Bundle();
            bundle.putString("reason", "ImmersiveStateAnimator#InternalAnimation");
            bundle.putFloat("targetFps", 82.5f);
            bundle.putFloat("prerequisiteFps", 165.0f);
            Unit unit = Unit.a;
            iVar.h(bundle, "setProcessFps");
        }
        Iterator it = L6.r0(this.m).iterator();
        while (it.hasNext()) {
            ((W0) it.next()).getClass();
        }
    }

    public final void l() {
        if (this.w < 0 || this.x < 0) {
            return;
        }
        Iterator it = this.v.iterator();
        while (it.hasNext()) {
            ((com.oplus.systemui.plugins.shared.template.animator.immersive.e) it.next()).b(this.w, this.x);
        }
        this.w = -1;
        this.x = -1;
    }

    public final void m(int i) {
        Context context = this.e;
        int dimensionPixelSize = (i == 1 || i != 2) ? context.getResources().getDimensionPixelSize(R.dimen.media_card_immersive_large_album_art_corner_size) : context.getResources().getDimensionPixelSize(R.dimen.new_round_corner_radius_statusbar);
        float f = dimensionPixelSize;
        float f2 = i == 2 ? 3.0f : 1.1f;
        View view = (View) f().c.c;
        o.s(view).d = f;
        o.s(view).e = f2;
        o.s(view).f = i;
        View view2 = (View) g().c.c;
        o.s(view2).d = f;
        o.s(view2).e = f2;
        o.s(view2).f = i;
    }

    public final void onAnimationEnd(SpringAnimWrapper animation, boolean z, float f, float f2) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        if (z) {
            return;
        }
        l();
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.spring.a
    public final void start() {
        a(this.w, this.x, this.y, true);
        super.start();
    }
}
