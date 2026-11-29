package com.oplus.systemui.plugins.seedling.notification.surface.viewholder;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.n;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.AbstractC0029a4;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.C0253i5;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.r8.Y3;
import com.oplus.systemui.plugins.r8.Z3;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d extends FrameLayout {
    public static final /* synthetic */ int l = 0;
    public final View b;
    public final View c;
    public final View d;
    public final View e;
    public final GradientDrawable f;
    public boolean g;
    public final InterfaceC0206ge h;
    public final InterfaceC0206ge i;
    public final InterfaceC0206ge j;
    public final com.oplus.systemui.plugins.seedling.data.interactor.a k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = true;
        final int i = 0;
        this.h = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.a
            public final /* synthetic */ d c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        C0086c5 c0086c5 = new C0086c5(new Pa());
                        C0253i5 c0253i5 = new C0253i5();
                        c0253i5.a(0.0f);
                        c0253i5.b(0.3f);
                        c0086c5.h(0.00390625f);
                        c0086c5.z = c0253i5;
                        c0086c5.c = 0.0f;
                        c0086c5.j(0.0f);
                        final d dVar = this.c;
                        final int i2 = 1;
                        c0086c5.b(new Z3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.b
                            @Override // com.oplus.systemui.plugins.r8.Z3
                            public final void a(float f) {
                                switch (i2) {
                                    case 0:
                                        dVar.h(f);
                                        break;
                                    case 1:
                                        View view = dVar.d;
                                        if (view == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                            view = null;
                                        }
                                        view.setAlpha(f);
                                        break;
                                    default:
                                        View view2 = dVar.e;
                                        if (view2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                                            view2 = null;
                                        }
                                        view2.setAlpha(f);
                                        break;
                                }
                            }
                        });
                        c0086c5.a(new Y3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.c
                            @Override // com.oplus.systemui.plugins.r8.Y3
                            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
                                switch (i2) {
                                    case 0:
                                        d.a(dVar, z, f);
                                        break;
                                    case 1:
                                        if (!z && f == 0.0f) {
                                            View view = dVar.d;
                                            if (view == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                                view = null;
                                            }
                                            view.setVisibility(8);
                                            break;
                                        }
                                        break;
                                    default:
                                        d.b(dVar, z);
                                        break;
                                }
                            }
                        });
                        return c0086c5;
                    case 1:
                        C0086c5 c0086c6 = new C0086c5(new Pa());
                        C0253i5 c0253i6 = new C0253i5();
                        c0253i6.a(0.0f);
                        c0253i6.b(0.3f);
                        c0086c6.h(0.00390625f);
                        c0086c6.z = c0253i6;
                        c0086c6.c = 0.0f;
                        c0086c6.j(0.0f);
                        final d dVar2 = this.c;
                        final int i3 = 2;
                        c0086c6.b(new Z3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.b
                            @Override // com.oplus.systemui.plugins.r8.Z3
                            public final void a(float f) {
                                switch (i3) {
                                    case 0:
                                        dVar2.h(f);
                                        break;
                                    case 1:
                                        View view = dVar2.d;
                                        if (view == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                            view = null;
                                        }
                                        view.setAlpha(f);
                                        break;
                                    default:
                                        View view2 = dVar2.e;
                                        if (view2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                                            view2 = null;
                                        }
                                        view2.setAlpha(f);
                                        break;
                                }
                            }
                        });
                        c0086c6.a(new Y3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.c
                            @Override // com.oplus.systemui.plugins.r8.Y3
                            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
                                switch (i3) {
                                    case 0:
                                        d.a(dVar2, z, f);
                                        break;
                                    case 1:
                                        if (!z && f == 0.0f) {
                                            View view = dVar2.d;
                                            if (view == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                                view = null;
                                            }
                                            view.setVisibility(8);
                                            break;
                                        }
                                        break;
                                    default:
                                        d.b(dVar2, z);
                                        break;
                                }
                            }
                        });
                        return c0086c6;
                    default:
                        C0086c5 c0086c7 = new C0086c5(new Pa());
                        C0253i5 c0253i7 = new C0253i5();
                        c0253i7.a(0.0f);
                        c0253i7.b(0.9f);
                        c0086c7.h(0.00390625f);
                        c0086c7.z = c0253i7;
                        c0086c7.c = 0.0f;
                        c0086c7.j(0.0f);
                        final d dVar3 = this.c;
                        final int i4 = 0;
                        c0086c7.b(new Z3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.b
                            @Override // com.oplus.systemui.plugins.r8.Z3
                            public final void a(float f) {
                                switch (i4) {
                                    case 0:
                                        dVar3.h(f);
                                        break;
                                    case 1:
                                        View view = dVar3.d;
                                        if (view == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                            view = null;
                                        }
                                        view.setAlpha(f);
                                        break;
                                    default:
                                        View view2 = dVar3.e;
                                        if (view2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                                            view2 = null;
                                        }
                                        view2.setAlpha(f);
                                        break;
                                }
                            }
                        });
                        c0086c7.a(new Y3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.c
                            @Override // com.oplus.systemui.plugins.r8.Y3
                            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
                                switch (i4) {
                                    case 0:
                                        d.a(dVar3, z, f);
                                        break;
                                    case 1:
                                        if (!z && f == 0.0f) {
                                            View view = dVar3.d;
                                            if (view == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                                view = null;
                                            }
                                            view.setVisibility(8);
                                            break;
                                        }
                                        break;
                                    default:
                                        d.b(dVar3, z);
                                        break;
                                }
                            }
                        });
                        return c0086c7;
                }
            }
        });
        final int i2 = 1;
        this.i = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.a
            public final /* synthetic */ d c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        C0086c5 c0086c5 = new C0086c5(new Pa());
                        C0253i5 c0253i5 = new C0253i5();
                        c0253i5.a(0.0f);
                        c0253i5.b(0.3f);
                        c0086c5.h(0.00390625f);
                        c0086c5.z = c0253i5;
                        c0086c5.c = 0.0f;
                        c0086c5.j(0.0f);
                        final d dVar = this.c;
                        final int i3 = 1;
                        c0086c5.b(new Z3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.b
                            @Override // com.oplus.systemui.plugins.r8.Z3
                            public final void a(float f) {
                                switch (i3) {
                                    case 0:
                                        dVar.h(f);
                                        break;
                                    case 1:
                                        View view = dVar.d;
                                        if (view == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                            view = null;
                                        }
                                        view.setAlpha(f);
                                        break;
                                    default:
                                        View view2 = dVar.e;
                                        if (view2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                                            view2 = null;
                                        }
                                        view2.setAlpha(f);
                                        break;
                                }
                            }
                        });
                        c0086c5.a(new Y3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.c
                            @Override // com.oplus.systemui.plugins.r8.Y3
                            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
                                switch (i3) {
                                    case 0:
                                        d.a(dVar, z, f);
                                        break;
                                    case 1:
                                        if (!z && f == 0.0f) {
                                            View view = dVar.d;
                                            if (view == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                                view = null;
                                            }
                                            view.setVisibility(8);
                                            break;
                                        }
                                        break;
                                    default:
                                        d.b(dVar, z);
                                        break;
                                }
                            }
                        });
                        return c0086c5;
                    case 1:
                        C0086c5 c0086c6 = new C0086c5(new Pa());
                        C0253i5 c0253i6 = new C0253i5();
                        c0253i6.a(0.0f);
                        c0253i6.b(0.3f);
                        c0086c6.h(0.00390625f);
                        c0086c6.z = c0253i6;
                        c0086c6.c = 0.0f;
                        c0086c6.j(0.0f);
                        final d dVar2 = this.c;
                        final int i4 = 2;
                        c0086c6.b(new Z3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.b
                            @Override // com.oplus.systemui.plugins.r8.Z3
                            public final void a(float f) {
                                switch (i4) {
                                    case 0:
                                        dVar2.h(f);
                                        break;
                                    case 1:
                                        View view = dVar2.d;
                                        if (view == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                            view = null;
                                        }
                                        view.setAlpha(f);
                                        break;
                                    default:
                                        View view2 = dVar2.e;
                                        if (view2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                                            view2 = null;
                                        }
                                        view2.setAlpha(f);
                                        break;
                                }
                            }
                        });
                        c0086c6.a(new Y3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.c
                            @Override // com.oplus.systemui.plugins.r8.Y3
                            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
                                switch (i4) {
                                    case 0:
                                        d.a(dVar2, z, f);
                                        break;
                                    case 1:
                                        if (!z && f == 0.0f) {
                                            View view = dVar2.d;
                                            if (view == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                                view = null;
                                            }
                                            view.setVisibility(8);
                                            break;
                                        }
                                        break;
                                    default:
                                        d.b(dVar2, z);
                                        break;
                                }
                            }
                        });
                        return c0086c6;
                    default:
                        C0086c5 c0086c7 = new C0086c5(new Pa());
                        C0253i5 c0253i7 = new C0253i5();
                        c0253i7.a(0.0f);
                        c0253i7.b(0.9f);
                        c0086c7.h(0.00390625f);
                        c0086c7.z = c0253i7;
                        c0086c7.c = 0.0f;
                        c0086c7.j(0.0f);
                        final d dVar3 = this.c;
                        final int i5 = 0;
                        c0086c7.b(new Z3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.b
                            @Override // com.oplus.systemui.plugins.r8.Z3
                            public final void a(float f) {
                                switch (i5) {
                                    case 0:
                                        dVar3.h(f);
                                        break;
                                    case 1:
                                        View view = dVar3.d;
                                        if (view == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                            view = null;
                                        }
                                        view.setAlpha(f);
                                        break;
                                    default:
                                        View view2 = dVar3.e;
                                        if (view2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                                            view2 = null;
                                        }
                                        view2.setAlpha(f);
                                        break;
                                }
                            }
                        });
                        c0086c7.a(new Y3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.c
                            @Override // com.oplus.systemui.plugins.r8.Y3
                            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
                                switch (i5) {
                                    case 0:
                                        d.a(dVar3, z, f);
                                        break;
                                    case 1:
                                        if (!z && f == 0.0f) {
                                            View view = dVar3.d;
                                            if (view == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                                view = null;
                                            }
                                            view.setVisibility(8);
                                            break;
                                        }
                                        break;
                                    default:
                                        d.b(dVar3, z);
                                        break;
                                }
                            }
                        });
                        return c0086c7;
                }
            }
        });
        final int i3 = 2;
        this.j = kotlin.a.b(new Function0(this) { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.a
            public final /* synthetic */ d c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        C0086c5 c0086c5 = new C0086c5(new Pa());
                        C0253i5 c0253i5 = new C0253i5();
                        c0253i5.a(0.0f);
                        c0253i5.b(0.3f);
                        c0086c5.h(0.00390625f);
                        c0086c5.z = c0253i5;
                        c0086c5.c = 0.0f;
                        c0086c5.j(0.0f);
                        final d dVar = this.c;
                        final int i4 = 1;
                        c0086c5.b(new Z3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.b
                            @Override // com.oplus.systemui.plugins.r8.Z3
                            public final void a(float f) {
                                switch (i4) {
                                    case 0:
                                        dVar.h(f);
                                        break;
                                    case 1:
                                        View view = dVar.d;
                                        if (view == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                            view = null;
                                        }
                                        view.setAlpha(f);
                                        break;
                                    default:
                                        View view2 = dVar.e;
                                        if (view2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                                            view2 = null;
                                        }
                                        view2.setAlpha(f);
                                        break;
                                }
                            }
                        });
                        c0086c5.a(new Y3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.c
                            @Override // com.oplus.systemui.plugins.r8.Y3
                            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
                                switch (i4) {
                                    case 0:
                                        d.a(dVar, z, f);
                                        break;
                                    case 1:
                                        if (!z && f == 0.0f) {
                                            View view = dVar.d;
                                            if (view == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                                view = null;
                                            }
                                            view.setVisibility(8);
                                            break;
                                        }
                                        break;
                                    default:
                                        d.b(dVar, z);
                                        break;
                                }
                            }
                        });
                        return c0086c5;
                    case 1:
                        C0086c5 c0086c6 = new C0086c5(new Pa());
                        C0253i5 c0253i6 = new C0253i5();
                        c0253i6.a(0.0f);
                        c0253i6.b(0.3f);
                        c0086c6.h(0.00390625f);
                        c0086c6.z = c0253i6;
                        c0086c6.c = 0.0f;
                        c0086c6.j(0.0f);
                        final d dVar2 = this.c;
                        final int i5 = 2;
                        c0086c6.b(new Z3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.b
                            @Override // com.oplus.systemui.plugins.r8.Z3
                            public final void a(float f) {
                                switch (i5) {
                                    case 0:
                                        dVar2.h(f);
                                        break;
                                    case 1:
                                        View view = dVar2.d;
                                        if (view == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                            view = null;
                                        }
                                        view.setAlpha(f);
                                        break;
                                    default:
                                        View view2 = dVar2.e;
                                        if (view2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                                            view2 = null;
                                        }
                                        view2.setAlpha(f);
                                        break;
                                }
                            }
                        });
                        c0086c6.a(new Y3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.c
                            @Override // com.oplus.systemui.plugins.r8.Y3
                            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
                                switch (i5) {
                                    case 0:
                                        d.a(dVar2, z, f);
                                        break;
                                    case 1:
                                        if (!z && f == 0.0f) {
                                            View view = dVar2.d;
                                            if (view == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                                view = null;
                                            }
                                            view.setVisibility(8);
                                            break;
                                        }
                                        break;
                                    default:
                                        d.b(dVar2, z);
                                        break;
                                }
                            }
                        });
                        return c0086c6;
                    default:
                        C0086c5 c0086c7 = new C0086c5(new Pa());
                        C0253i5 c0253i7 = new C0253i5();
                        c0253i7.a(0.0f);
                        c0253i7.b(0.9f);
                        c0086c7.h(0.00390625f);
                        c0086c7.z = c0253i7;
                        c0086c7.c = 0.0f;
                        c0086c7.j(0.0f);
                        final d dVar3 = this.c;
                        final int i6 = 0;
                        c0086c7.b(new Z3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.b
                            @Override // com.oplus.systemui.plugins.r8.Z3
                            public final void a(float f) {
                                switch (i6) {
                                    case 0:
                                        dVar3.h(f);
                                        break;
                                    case 1:
                                        View view = dVar3.d;
                                        if (view == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                            view = null;
                                        }
                                        view.setAlpha(f);
                                        break;
                                    default:
                                        View view2 = dVar3.e;
                                        if (view2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                                            view2 = null;
                                        }
                                        view2.setAlpha(f);
                                        break;
                                }
                            }
                        });
                        c0086c7.a(new Y3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.c
                            @Override // com.oplus.systemui.plugins.r8.Y3
                            public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f, float f2) {
                                switch (i6) {
                                    case 0:
                                        d.a(dVar3, z, f);
                                        break;
                                    case 1:
                                        if (!z && f == 0.0f) {
                                            View view = dVar3.d;
                                            if (view == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                                                view = null;
                                            }
                                            view.setVisibility(8);
                                            break;
                                        }
                                        break;
                                    default:
                                        d.b(dVar3, z);
                                        break;
                                }
                            }
                        });
                        return c0086c7;
                }
            }
        });
        this.k = new com.oplus.systemui.plugins.seedling.data.interactor.a(5, this);
        LayoutInflater.from(context).inflate(R.layout.seedling_immersive_overlay, this);
        setBackgroundColor(0);
        View viewFindViewById = findViewById(R.id.top_mask_view);
        Intrinsics.checkNotNull(viewFindViewById);
        viewFindViewById.setVisibility(8);
        this.b = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bottom_mask_view);
        Intrinsics.checkNotNull(viewFindViewById2);
        viewFindViewById2.setVisibility(8);
        this.c = viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.loading_view);
        Intrinsics.checkNotNull(viewFindViewById3);
        viewFindViewById3.setVisibility(8);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setShape(0);
        this.f = gradientDrawable;
        viewFindViewById3.setBackground(gradientDrawable);
        this.e = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.full_screen_mask_view);
        Intrinsics.checkNotNull(viewFindViewById4);
        viewFindViewById4.setVisibility(8);
        viewFindViewById4.setAlpha(0.0f);
        this.d = viewFindViewById4;
    }

    public static void a(d dVar, boolean z, float f) {
        if (z || dVar.g) {
            return;
        }
        if (f == 1.0f) {
            o.d("Notification", "OverlayView", "[switchToColorA]", null, 8);
            dVar.getMixAnimation().j(1.0f);
            dVar.getMixAnimation().k(0.0f);
        } else {
            o.d("Notification", "OverlayView", "[switchToColorB]", null, 8);
            dVar.getMixAnimation().j(0.0f);
            dVar.getMixAnimation().k(1.0f);
        }
    }

    public static void b(d dVar, boolean z) {
        if (z) {
            return;
        }
        boolean z2 = dVar.g;
        View view = dVar.e;
        if (z2) {
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                view = null;
            }
            view.setVisibility(8);
            return;
        }
        o.d("Notification", "OverlayView", "[enterLoading] completed, start mix animation", null, 8);
        o.d("Notification", "OverlayView", "[startColorMixLoop]", null, 8);
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view = null;
        }
        view.setAlpha(1.0f);
        dVar.getMixAnimation().z.b(0.9f);
        dVar.getMixAnimation().j(0.0f);
        dVar.h(0.0f);
        dVar.getMixAnimation().k(1.0f);
    }

    public static void c(d dVar) {
        View view;
        View view2;
        if (dVar.g) {
            View view3 = dVar.e;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                view = null;
            } else {
                view = view3;
            }
            o.d("Notification", "OverlayView", "[enterLoading] currentAlpha=" + view.getAlpha() + ", alphaAnimation.isRunning=" + dVar.getAlphaAnimation().i, null, 8);
            dVar.g = false;
            dVar.getMixAnimation().c();
            dVar.h(0.0f);
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                view2 = null;
            } else {
                view2 = view3;
            }
            view2.setVisibility(0);
            if (!dVar.getAlphaAnimation().i) {
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                    view3 = null;
                }
                view3.setAlpha(0.0f);
                dVar.getAlphaAnimation().j(0.0f);
            }
            dVar.getAlphaAnimation().z.b(0.3f);
            dVar.getAlphaAnimation().k(1.0f);
        }
    }

    private final C0086c5 getAlphaAnimation() {
        return (C0086c5) this.i.getValue();
    }

    private final C0086c5 getFullScreenFadeAnimation() {
        return (C0086c5) this.h.getValue();
    }

    private final C0086c5 getMixAnimation() {
        return (C0086c5) this.j.getValue();
    }

    public final void d(boolean z) {
        View view;
        n.a.removeCallbacks(this.k);
        if (this.g) {
            return;
        }
        View view2 = this.e;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view = null;
        } else {
            view = view2;
        }
        o.d("Notification", "OverlayView", "[exitLoading] currentAlpha=" + view.getAlpha() + ", alphaAnimation.isRunning=" + getAlphaAnimation().i, null, 8);
        this.g = true;
        getMixAnimation().c();
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view2 = null;
        }
        float alpha = view2.getAlpha();
        getAlphaAnimation().z.b(0.2f);
        if (getAlphaAnimation().i || alpha > 0.0f) {
            getAlphaAnimation().j(alpha);
            getAlphaAnimation().k(0.0f);
            if (z) {
                return;
            }
            getAlphaAnimation().o();
        }
    }

    public final void e() {
        View view;
        boolean z = getFullScreenFadeAnimation().i;
        View view2 = this.d;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
            view = null;
        } else {
            view = view2;
        }
        o.t("Notification", "OverlayView", "[hideFullScreenMask] withAnimation=true,fullScreenFadeAnimation.isRunning=" + z + ",fullScreenMask.alpha=" + view.getAlpha());
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
            view2 = null;
        }
        if (view2.getAlpha() != 0.0f || getFullScreenFadeAnimation().i) {
            getFullScreenFadeAnimation().k(0.0f);
        }
    }

    public final void f() {
        getAlphaAnimation().c();
        getMixAnimation().c();
        getFullScreenFadeAnimation().c();
        View view = null;
        View view2 = this.e;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view2 = null;
        }
        view2.setVisibility(8);
        View view3 = this.d;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
        } else {
            view = view3;
        }
        view.setVisibility(8);
        this.b.setVisibility(8);
        this.c.setVisibility(8);
    }

    public final void g() {
        View view;
        View view2;
        boolean z = getFullScreenFadeAnimation().i;
        View view3 = this.d;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
            view = null;
        } else {
            view = view3;
        }
        o.t("Notification", "OverlayView", "[showFullScreenMask] withAnimation=true,fullScreenFadeAnimation.isRunning=" + z + ",fullScreenMask.alpha=" + view.getAlpha());
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
            view2 = null;
        } else {
            view2 = view3;
        }
        view2.setVisibility(0);
        if (!getFullScreenFadeAnimation().i) {
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fullScreenMask");
                view3 = null;
            }
            view3.setAlpha(0.0f);
            getFullScreenFadeAnimation().j(0.0f);
        }
        getFullScreenFadeAnimation().k(0.5f);
    }

    public final void h(float f) {
        float f2 = (-51) * f;
        float f3 = 0;
        this.f.setColors(new int[]{Color.argb((int) (128 + f2), 255, 255, 255), Color.argb((int) (77 + f2), 255, 255, 255), Color.argb((int) ((f * f3) + f3), 255, 255, 255)});
        View view = this.e;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            view = null;
        }
        view.invalidate();
    }

    public final void setTopAndBottomMaskAlpha(float f) {
        int i = !((0.0f > f ? 1 : (0.0f == f ? 0 : -1)) == 0) ? 0 : 8;
        View view = this.b;
        view.setVisibility(i);
        int i2 = 0.0f == f ? 8 : 0;
        View view2 = this.c;
        view2.setVisibility(i2);
        view.setAlpha(f);
        view2.setAlpha(f);
    }
}
