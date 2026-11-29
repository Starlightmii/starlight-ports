package com.oplus.systemui.plugins.shared.template.page.entity;

import android.content.Context;
import android.view.ViewGroup;
import androidx.viewpager2.widget.ViewPager2;
import com.oplus.systemui.plugins.r8.AbstractC0249i1;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.V8;
import com.oplus.systemui.plugins.shared.template.page.viewmodel.B;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends q {
    public final Context n;
    public final Context o;
    public final B p;
    public final ViewGroup q;
    public com.oplus.systemui.plugins.shared.template.common.a r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Context context, Context hostContext, B vm, ViewGroup rootView) {
        super(context, vm);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = context;
        this.o = hostContext;
        this.p = vm;
        this.q = rootView;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final V8 b() {
        ViewGroup viewGroupD = d();
        R8 r8 = R8.a;
        kotlinx.coroutines.android.a aVar = Nf.a;
        this.a = com.oplus.systemui.plugins.shared.template.common.b.a(viewGroupD, aVar.e, new BasePage$bind$1(this, null));
        if (!this.l) {
            this.k = new m(this);
            ViewPager2 viewPager2K = k();
            m mVar = this.k;
            if (mVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                mVar = null;
            }
            viewPager2K.setAdapter(mVar);
            k().setOrientation(0);
            k().setOffscreenPageLimit(1);
            ((ArrayList) k().d.b).add(new p());
            this.l = true;
        }
        MultiPage$bind$1 multiPage$bind$1 = new MultiPage$bind$1(this, null);
        ViewGroup viewGroup = this.q;
        this.i = com.oplus.systemui.plugins.shared.template.common.b.a(viewGroup, aVar.e, multiPage$bind$1);
        com.oplus.systemui.plugins.shared.template.common.a aVarA = com.oplus.systemui.plugins.shared.template.common.b.a(viewGroup, aVar.e, new MultiCardPage$bind$1(3, null));
        this.r = aVarA;
        return aVarA;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final AbstractC0249i1 c() {
        return this.p;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final ViewGroup d() {
        return this.q;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final void dispose() {
        com.oplus.systemui.plugins.shared.template.common.a aVar = this.a;
        if (aVar != null) {
            aVar.dispose();
        }
        d().setLayoutTransition(null);
        ((com.oplus.systemui.plugins.shared.template.animator.transition.c) this.c.getValue()).d();
        com.oplus.systemui.plugins.shared.template.common.a aVar2 = this.i;
        if (aVar2 != null) {
            aVar2.dispose();
        }
        this.i = null;
        com.oplus.systemui.plugins.shared.template.common.a aVar3 = this.r;
        if (aVar3 != null) {
            aVar3.dispose();
        }
    }
}
