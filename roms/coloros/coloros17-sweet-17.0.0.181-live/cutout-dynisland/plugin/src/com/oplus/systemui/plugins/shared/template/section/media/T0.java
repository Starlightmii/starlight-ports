package com.oplus.systemui.plugins.shared.template.section.media;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.shared.template.component.media.view.OplusLottieAnimationView;
import com.oplus.systemui.plugins.shared.template.component.media.view.RotatableImageView;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class T0 {
    public final Context a;
    public final View b;
    public final K0 c;
    public final com.oplus.systemui.plugins.shared.template.animator.page.d d;
    public final RotatableImageView e;
    public final OplusLottieAnimationView f;
    public boolean g;
    public final C0894g h;
    public final com.oplus.systemui.plugins.shared.template.component.media.animator.e i;
    public View j;
    public final InterfaceC0206ge k;
    public String l;
    public final S0 m;

    public T0(Context context, View rootView, K0 vm, com.oplus.systemui.plugins.shared.template.animator.page.d dVar, com.oplus.systemui.plugins.shared.template.component.media.view.r titleTextSwitcher, com.oplus.systemui.plugins.shared.template.component.media.view.r contentTextSwitcher) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(titleTextSwitcher, "titleTextSwitcher");
        Intrinsics.checkNotNullParameter(contentTextSwitcher, "contentTextSwitcher");
        this.a = context;
        this.b = rootView;
        this.c = vm;
        this.d = dVar;
        View viewFindViewById = rootView.findViewById(R.id.img_album_art);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        RotatableImageView rotatableImageView = (RotatableImageView) viewFindViewById;
        this.e = rotatableImageView;
        View viewFindViewById2 = rootView.findViewById(R.id.img_top_right_Immersive_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.f = (OplusLottieAnimationView) viewFindViewById2;
        this.h = C0894g.d.c(context);
        this.i = new com.oplus.systemui.plugins.shared.template.component.media.animator.e(rootView, titleTextSwitcher, contentTextSwitcher);
        EmptyList emptyList = EmptyList.b;
        rotatableImageView.setOnClickListener(new O0(this, 0));
        this.k = kotlin.a.b(new com.oplus.systemui.plugins.shared.data.media.model.w(13, this));
        this.m = new S0(this);
    }

    public final com.oplus.systemui.plugins.shared.template.animator.media.card.b a() {
        return (com.oplus.systemui.plugins.shared.template.animator.media.card.b) this.k.getValue();
    }

    public final void b() {
        a().cancel();
        K0 k0 = this.c;
        boolean z = ((Boolean) ((kotlinx.coroutines.flow.p) k0.Z.b).getValue()).booleanValue() && !this.a.getResources().getBoolean(R.bool.config_qs_large_screen);
        boolean zBooleanValue = ((Boolean) ((kotlinx.coroutines.flow.p) k0.Y.b).getValue()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) ((kotlinx.coroutines.flow.p) k0.Q.b).getValue()).booleanValue();
        com.oplus.systemui.plugins.shared.template.component.media.animator.e eVar = this.i;
        eVar.getClass();
        com.oplus.systemui.plugins.common.util.o.d("Template", "MediaSectionAnimationBuild", "snapToEnd showLyricIcon=" + z + " lyricMode=" + zBooleanValue + " isImmersive=" + zBooleanValue2, null, 8);
        RotatableImageView rotatableImageView = eVar.g;
        if (zBooleanValue2) {
            rotatableImageView.setAlpha(0.0f);
            rotatableImageView.setScaleX(0.0f);
            rotatableImageView.setScaleY(0.0f);
            eVar.a(false, z, null, null);
            eVar.f(0.0f);
            View view = eVar.l;
            if (view != null) {
                view.setAlpha(0.0f);
            }
            if (!z) {
                eVar.j.setAlpha(0.0f);
            }
        } else {
            eVar.b(false, null, null);
            rotatableImageView.setAlpha(1.0f);
            rotatableImageView.setScaleX(1.0f);
            rotatableImageView.setScaleY(1.0f);
            eVar.f(1.0f);
            View view2 = eVar.l;
            if (view2 != null) {
                view2.setAlpha(1.0f);
            }
        }
        eVar.b.d(zBooleanValue2);
        eVar.c.d(zBooleanValue2);
    }
}
