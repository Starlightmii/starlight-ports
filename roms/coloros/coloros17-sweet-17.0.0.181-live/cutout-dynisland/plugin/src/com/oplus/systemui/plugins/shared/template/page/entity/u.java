package com.oplus.systemui.plugins.shared.template.page.entity;

import android.view.ViewGroup;
import com.oplus.systemui.plugins.r8.Nf;
import com.oplus.systemui.plugins.r8.R8;
import com.oplus.systemui.plugins.r8.V8;
import com.oplus.systemui.plugins.shared.template.section.entity.w;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class u extends c {
    public com.oplus.systemui.plugins.shared.template.common.a g;

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public V8 b() {
        ViewGroup viewGroupD = d();
        R8 r8 = R8.a;
        this.a = com.oplus.systemui.plugins.shared.template.common.b.a(viewGroupD, Nf.a.e, new BasePage$bind$1(this, null));
        Iterator it = k().entrySet().iterator();
        while (it.hasNext()) {
            w wVar = (w) ((Map.Entry) it.next()).getValue();
            if (wVar != null) {
                wVar.b();
            }
        }
        com.oplus.systemui.plugins.shared.template.common.a aVarA = com.oplus.systemui.plugins.shared.template.common.b.a(d(), Nf.a.e, new SinglePage$bind$2(this, null));
        this.g = aVarA;
        return aVarA;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public void dispose() {
        com.oplus.systemui.plugins.shared.template.common.a aVar = this.a;
        if (aVar != null) {
            aVar.dispose();
        }
        d().setLayoutTransition(null);
        ((com.oplus.systemui.plugins.shared.template.animator.transition.c) this.c.getValue()).d();
        Iterator it = k().entrySet().iterator();
        while (it.hasNext()) {
            w wVar = (w) ((Map.Entry) it.next()).getValue();
            if (wVar != null) {
                wVar.dispose();
            }
        }
        com.oplus.systemui.plugins.shared.template.common.a aVar2 = this.g;
        if (aVar2 != null) {
            aVar2.dispose();
        }
        this.g = null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final void f() {
        for (Map.Entry entry : ((Map) c().g().getValue()).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            w wVar = (w) k().get(str);
            com.oplus.systemui.plugins.common.util.o.t("Template", "SinglePage", "inflate-sectionName: " + str + ", style:" + value + ", " + (wVar != null ? wVar.a() : null));
            if (value != null) {
                w wVar2 = (w) k().get(str);
                if (!Intrinsics.areEqual(wVar2 != null ? wVar2.a() : null, value)) {
                    m(str, value, c().h(str));
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.shared.template.page.entity.g
    public final Map g() {
        return k();
    }

    public abstract LinkedHashMap k();

    public abstract void l(String str);

    public abstract void m(String str, Object obj, com.oplus.systemui.plugins.shared.template.section.viewmodel.a aVar);
}
