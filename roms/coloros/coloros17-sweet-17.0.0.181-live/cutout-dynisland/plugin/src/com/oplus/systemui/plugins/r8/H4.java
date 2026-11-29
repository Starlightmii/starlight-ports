package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.shared.template.component.view.IconLabelView;
import com.oplus.systemui.plugins.shared.template.section.media.C0892f;
import com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class H4 implements InterfaceC0884b {
    public final Context a;
    public final boolean b;
    public final Object c;
    public Object d;
    public final Object e;
    public Object f;

    public H4(Context context, com.oplus.systemui.plugins.baseservice.common.d dVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.c = dVar;
        this.e = kotlin.a.b(new com.oplus.systemui.plugins.shared.data.media.model.w(18, this));
        this.f = H6.S(new com.oplus.systemui.plugins.shared.template.animator.media.immersive.b(k(), new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(24)), new com.oplus.systemui.plugins.shared.template.animator.media.immersive.b(k().getContainer(), new C0892f(1)), new com.oplus.systemui.plugins.shared.template.animator.media.immersive.b(k().getContentMaskView(), new C0892f(2)));
        this.b = true;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public boolean a() {
        return this.b;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void b() {
        com.oplus.systemui.plugins.common.util.o.d("Template", "ModelFullscreenRenderer", "[onExit]", null, 8);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void c(ViewGroup host) {
        Intrinsics.checkNotNullParameter(host, "host");
        com.oplus.systemui.plugins.common.util.o.d("Template", "ModelFullscreenRenderer", "[attachHost] " + host, null, 8);
        this.d = host;
        if (Intrinsics.areEqual(k().getParent(), host)) {
            return;
        }
        host.addView(k());
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public View d() {
        return k();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void dispose() {
        ViewGroup viewGroup = (ViewGroup) this.d;
        if (viewGroup != null) {
            viewGroup.removeView(k());
        }
        this.d = null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public List e() {
        return (List) this.f;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void f(boolean z) {
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void g() {
        com.oplus.systemui.plugins.common.util.o.d("Template", "ModelFullscreenRenderer", "[onEnter]", null, 8);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void h(com.oplus.systemui.plugins.shared.template.section.model.media.a aVar, boolean z) {
        com.oplus.systemui.plugins.shared.template.section.model.media.b model = (com.oplus.systemui.plugins.shared.template.section.model.media.b) aVar;
        Intrinsics.checkNotNullParameter(model, "model");
        com.oplus.systemui.plugins.common.util.o.d("Template", "ModelFullscreenRenderer", "[renderModel] " + model + ", animate: " + z + ", view: " + k(), null, 8);
        k().a(model.b, z, new X(18, this));
        k().setMaskColor(model.c);
    }

    public void i(boolean z) {
        com.oplus.systemui.plugins.common.util.o.d("Template", "ModelFullscreenRenderer", AbstractC0517rj.j("[enterFullBlurMode] ", z), null, 8);
        com.oplus.systemui.plugins.shared.template.component.media.view.q qVarK = k();
        qVarK.getClass();
        float f = z ? 50.0f : 0.0f;
        qVarK.e.setAlpha(z ? 1.0f : 0.0f);
        qVarK.d.setRenderEffect(f > 0.0f ? RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP) : null);
    }

    public void j(boolean z) {
        I4 i4;
        IconLabelView iconLabelView;
        if (this.b) {
            if (((F4) this.f) == null) {
                if (this.a != null) {
                    F4 f4 = new F4(this.a);
                    this.f = f4;
                    ArrayList arrayList = f4.a;
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            i4 = null;
                            break;
                        }
                        Object obj = arrayList.get(i);
                        i++;
                        InterfaceC0224h4 interfaceC0224h4 = (InterfaceC0224h4) obj;
                        if (interfaceC0224h4 instanceof I4) {
                            i4 = (I4) interfaceC0224h4;
                            break;
                        }
                    }
                    if (i4 == null) {
                        f4.a(new I4(f4.i));
                    }
                    f4.j(false);
                    f4.k(false);
                    G4 g4 = new G4(0, this);
                    ArrayList arrayList2 = f4.b;
                    if (!arrayList2.contains(g4)) {
                        arrayList2.add(g4);
                    }
                    F4 f5 = (F4) this.f;
                    if (f5 != null && (iconLabelView = (IconLabelView) this.e) != null) {
                        f5.i(iconLabelView.getWidth(), ((IconLabelView) this.e).getHeight());
                    }
                } else if (AbstractC0586u4.e <= 5 || Log.isLoggable("COUIPressFeedbackHelper", 5) || AbstractC0586u4.c) {
                    Log.w("COUIPressFeedbackHelper", "ensureSpringAnimation: Context is null, skip press feedback animator");
                }
            }
            F4 f6 = (F4) this.f;
            if (f6 == null) {
                return;
            }
            if (z) {
                f6.g((MotionEvent) this.c);
            } else {
                f6.g((MotionEvent) this.d);
            }
        }
    }

    public com.oplus.systemui.plugins.shared.template.component.media.view.q k() {
        return (com.oplus.systemui.plugins.shared.template.component.media.view.q) ((InterfaceC0206ge) this.e).getValue();
    }

    public H4(IconLabelView iconLabelView) {
        this.c = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
        this.d = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 0);
        this.b = true;
        this.e = iconLabelView;
        this.a = iconLabelView.getContext();
        Context context = iconLabelView.getContext();
        this.a = context;
        context.getResources().getDimensionPixelOffset(R.dimen.coui_min_end_value_size);
        context.getResources().getDimensionPixelOffset(R.dimen.coui_max_end_value_width);
        context.getResources().getDimensionPixelOffset(R.dimen.coui_max_end_value_height);
    }
}
