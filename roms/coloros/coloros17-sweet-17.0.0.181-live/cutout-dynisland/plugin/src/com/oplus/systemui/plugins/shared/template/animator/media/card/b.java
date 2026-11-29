package com.oplus.systemui.plugins.shared.template.animator.media.card;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.android.systemui.plugins.anim.AnimListener;
import com.android.systemui.plugins.anim.SpringAnimWrapper;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e;
import com.oplus.systemui.plugins.shared.template.animator.immersive.d;
import com.oplus.systemui.plugins.shared.template.component.media.view.OplusLottieAnimationView;
import com.oplus.systemui.plugins.shared.template.component.media.view.RotatableImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b extends com.oplus.systemui.plugins.shared.template.animator.spring.a implements AnimListener {
    public boolean e;
    public boolean f;
    public final RotatableImageView g;
    public final OplusLottieAnimationView h;
    public final OplusLottieAnimationView i;
    public final ImageView j;
    public final InterfaceC0206ge k;
    public final InterfaceC0206ge l;
    public final InterfaceC0206ge m;
    public final InterfaceC0206ge n;
    public com.oplus.systemui.plugins.shared.template.animator.immersive.a o;
    public View p;
    public int q;
    public int r;
    public final CopyOnWriteArrayList s;
    public final String t;

    public b(Context context, View rootView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.e = false;
        this.f = false;
        View viewFindViewById = rootView.findViewById(R.id.img_album_art);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.g = (RotatableImageView) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.img_top_right_Immersive_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.h = (OplusLottieAnimationView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.img_top_right_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.i = (OplusLottieAnimationView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.img_content_label);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.j = (ImageView) viewFindViewById4;
        final int i = 0;
        this.k = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.media.card.a
            public final /* synthetic */ b c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.g, new e(20));
                    case 1:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.h, new e(22));
                    case 2:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.i, new e(21));
                    default:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.j, new e(21));
                }
            }
        });
        final int i2 = 1;
        this.l = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.media.card.a
            public final /* synthetic */ b c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.g, new e(20));
                    case 1:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.h, new e(22));
                    case 2:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.i, new e(21));
                    default:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.j, new e(21));
                }
            }
        });
        final int i3 = 2;
        this.m = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.media.card.a
            public final /* synthetic */ b c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.g, new e(20));
                    case 1:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.h, new e(22));
                    case 2:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.i, new e(21));
                    default:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.j, new e(21));
                }
            }
        });
        final int i4 = 3;
        this.n = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.shared.template.animator.media.card.a
            public final /* synthetic */ b c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i4) {
                    case 0:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.g, new e(20));
                    case 1:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.h, new e(22));
                    case 2:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.i, new e(21));
                    default:
                        return new com.oplus.systemui.plugins.shared.template.animator.immersive.a(this.c.j, new e(21));
                }
            }
        });
        this.q = -1;
        this.r = -1;
        this.s = new CopyOnWriteArrayList();
        addListener(this);
        this.t = "CardStateAnimator";
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.spring.a
    public final void a(int i, int i2, Bundle extras, boolean z) {
        Intrinsics.checkNotNullParameter(extras, "extras");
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
        d dVar = new d(z, (isRunning() || this.d) ? false : true, rect2, rect3, this.e, this.f, false, false, 128);
        boolean z2 = (this.r == i2 && this.q == i) ? false : true;
        this.r = i2;
        this.q = i;
        if (z2 && isRunning()) {
            Iterator it = this.s.iterator();
            while (it.hasNext()) {
                ((com.oplus.systemui.plugins.shared.template.animator.immersive.e) it.next()).a(i, i2);
            }
        }
        o.t("Template", this.t, "[buildAnimations] ctx: " + dVar + ", toState: " + i2 + ", fromState: " + i);
        InterfaceC0206ge interfaceC0206ge = this.n;
        InterfaceC0206ge interfaceC0206ge2 = this.m;
        InterfaceC0206ge interfaceC0206ge3 = this.l;
        InterfaceC0206ge interfaceC0206ge4 = this.k;
        if (i == 1 && i2 == 2) {
            ArrayList arrayListD = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge4.getValue()).d(dVar);
            int size = arrayListD.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayListD.get(i4);
                i4++;
                c((C0086c5) obj);
            }
            ArrayList arrayListD2 = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge3.getValue()).d(dVar);
            int size2 = arrayListD2.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayListD2.get(i5);
                i5++;
                c((C0086c5) obj2);
            }
            ArrayList arrayListD3 = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge2.getValue()).d(dVar);
            int size3 = arrayListD3.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj3 = arrayListD3.get(i6);
                i6++;
                c((C0086c5) obj3);
            }
            ArrayList arrayListD4 = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge.getValue()).d(dVar);
            int size4 = arrayListD4.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj4 = arrayListD4.get(i7);
                i7++;
                c((C0086c5) obj4);
            }
            com.oplus.systemui.plugins.shared.template.animator.immersive.a aVar = this.o;
            if (aVar != null) {
                ArrayList arrayListD5 = aVar.d(dVar);
                int size5 = arrayListD5.size();
                while (i3 < size5) {
                    Object obj5 = arrayListD5.get(i3);
                    i3++;
                    c((C0086c5) obj5);
                }
                return;
            }
            return;
        }
        if (i == 2 && i2 == 1) {
            ArrayList arrayListF = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge4.getValue()).f(dVar);
            int size6 = arrayListF.size();
            int i8 = 0;
            while (i8 < size6) {
                Object obj6 = arrayListF.get(i8);
                i8++;
                c((C0086c5) obj6);
            }
            ArrayList arrayListF2 = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge3.getValue()).f(dVar);
            int size7 = arrayListF2.size();
            int i9 = 0;
            while (i9 < size7) {
                Object obj7 = arrayListF2.get(i9);
                i9++;
                c((C0086c5) obj7);
            }
            ArrayList arrayListF3 = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge2.getValue()).f(dVar);
            int size8 = arrayListF3.size();
            int i10 = 0;
            while (i10 < size8) {
                Object obj8 = arrayListF3.get(i10);
                i10++;
                c((C0086c5) obj8);
            }
            ArrayList arrayListF4 = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge.getValue()).f(dVar);
            int size9 = arrayListF4.size();
            int i11 = 0;
            while (i11 < size9) {
                Object obj9 = arrayListF4.get(i11);
                i11++;
                c((C0086c5) obj9);
            }
            com.oplus.systemui.plugins.shared.template.animator.immersive.a aVar2 = this.o;
            if (aVar2 != null) {
                ArrayList arrayListF5 = aVar2.f(dVar);
                int size10 = arrayListF5.size();
                while (i3 < size10) {
                    Object obj10 = arrayListF5.get(i3);
                    i3++;
                    c((C0086c5) obj10);
                }
                return;
            }
            return;
        }
        if (i == 0 && i2 == 2) {
            ArrayList arrayListE = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge4.getValue()).e(dVar);
            int size11 = arrayListE.size();
            int i12 = 0;
            while (i12 < size11) {
                Object obj11 = arrayListE.get(i12);
                i12++;
                c((C0086c5) obj11);
            }
            ArrayList arrayListE2 = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge3.getValue()).e(dVar);
            int size12 = arrayListE2.size();
            int i13 = 0;
            while (i13 < size12) {
                Object obj12 = arrayListE2.get(i13);
                i13++;
                c((C0086c5) obj12);
            }
            ArrayList arrayListE3 = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge2.getValue()).e(dVar);
            int size13 = arrayListE3.size();
            int i14 = 0;
            while (i14 < size13) {
                Object obj13 = arrayListE3.get(i14);
                i14++;
                c((C0086c5) obj13);
            }
            ArrayList arrayListE4 = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge.getValue()).e(dVar);
            int size14 = arrayListE4.size();
            int i15 = 0;
            while (i15 < size14) {
                Object obj14 = arrayListE4.get(i15);
                i15++;
                c((C0086c5) obj14);
            }
            com.oplus.systemui.plugins.shared.template.animator.immersive.a aVar3 = this.o;
            if (aVar3 != null) {
                ArrayList arrayListE5 = aVar3.e(dVar);
                int size15 = arrayListE5.size();
                while (i3 < size15) {
                    Object obj15 = arrayListE5.get(i3);
                    i3++;
                    c((C0086c5) obj15);
                }
                return;
            }
            return;
        }
        if (i == 2 && i2 == 0) {
            ArrayList arrayListG = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge4.getValue()).g(dVar);
            int size16 = arrayListG.size();
            int i16 = 0;
            while (i16 < size16) {
                Object obj16 = arrayListG.get(i16);
                i16++;
                c((C0086c5) obj16);
            }
            ArrayList arrayListG2 = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge3.getValue()).g(dVar);
            int size17 = arrayListG2.size();
            int i17 = 0;
            while (i17 < size17) {
                Object obj17 = arrayListG2.get(i17);
                i17++;
                c((C0086c5) obj17);
            }
            ArrayList arrayListG3 = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge2.getValue()).g(dVar);
            int size18 = arrayListG3.size();
            int i18 = 0;
            while (i18 < size18) {
                Object obj18 = arrayListG3.get(i18);
                i18++;
                c((C0086c5) obj18);
            }
            ArrayList arrayListG4 = ((com.oplus.systemui.plugins.shared.template.animator.immersive.a) interfaceC0206ge.getValue()).g(dVar);
            int size19 = arrayListG4.size();
            int i19 = 0;
            while (i19 < size19) {
                Object obj19 = arrayListG4.get(i19);
                i19++;
                c((C0086c5) obj19);
            }
            com.oplus.systemui.plugins.shared.template.animator.immersive.a aVar4 = this.o;
            if (aVar4 != null) {
                ArrayList arrayListG5 = aVar4.g(dVar);
                int size20 = arrayListG5.size();
                while (i3 < size20) {
                    Object obj20 = arrayListG5.get(i3);
                    i3++;
                    c((C0086c5) obj20);
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.spring.a
    public final String b() {
        return this.t;
    }

    public final void onAnimationEnd(SpringAnimWrapper animation, boolean z, float f, float f2) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        o.t("Template", this.t, "[onAnimationEnd] isCanceled: " + z + ", toState: " + this.r + ", fromState: " + this.q);
        if (this.q < 0 || this.r < 0 || z) {
            return;
        }
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            ((com.oplus.systemui.plugins.shared.template.animator.immersive.e) it.next()).b(this.q, this.r);
        }
        this.q = -1;
        this.r = -1;
    }

    @Override // com.oplus.systemui.plugins.shared.template.animator.spring.a
    public final void start() {
        if (this.q >= 0 && this.r >= 0) {
            Iterator it = this.s.iterator();
            while (it.hasNext()) {
                ((com.oplus.systemui.plugins.shared.template.animator.immersive.e) it.next()).a(this.q, this.r);
            }
        }
        super.start();
    }
}
