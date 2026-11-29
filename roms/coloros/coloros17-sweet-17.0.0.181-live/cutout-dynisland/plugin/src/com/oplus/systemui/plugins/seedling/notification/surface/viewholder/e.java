package com.oplus.systemui.plugins.seedling.notification.surface.viewholder;

import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.C0253i5;
import com.oplus.systemui.plugins.r8.D4;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.r8.Z3;
import com.oplus.systemui.plugins.shared.template.section.media.e1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ e(int i, i iVar, int i2) {
        this.b = i2;
        this.c = i;
        this.d = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                C0086c5 c0086c5 = new C0086c5(new Pa());
                C0253i5 c0253i5 = new C0253i5();
                if (this.c == 1) {
                    c0253i5.a(0.0f);
                    c0253i5.b(0.45f);
                } else {
                    c0253i5.a(0.2f);
                    c0253i5.b(0.45f);
                }
                c0086c5.h(0.00390625f);
                c0086c5.z = c0253i5;
                c0086c5.c = 0.0f;
                c0086c5.j(1.1f);
                final i iVar = (i) this.d;
                final int i = 1;
                c0086c5.b(new Z3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.f
                    @Override // com.oplus.systemui.plugins.r8.Z3
                    public final void a(float f) {
                        switch (i) {
                            case 0:
                                i.p(iVar, f);
                                break;
                            default:
                                iVar.q(f);
                                break;
                        }
                    }
                });
                return c0086c5;
            case 1:
                C0086c5 c0086c6 = new C0086c5(new Pa());
                C0253i5 c0253i6 = new C0253i5();
                if (this.c == 1) {
                    c0253i6.a(0.0f);
                    c0253i6.b(0.4f);
                } else {
                    c0253i6.a(0.0f);
                    c0253i6.b(0.45f);
                }
                c0086c6.h(0.00390625f);
                c0086c6.z = c0253i6;
                c0086c6.c = 0.0f;
                c0086c6.j(0.0f);
                final i iVar2 = (i) this.d;
                final int i2 = 0;
                c0086c6.b(new Z3() { // from class: com.oplus.systemui.plugins.seedling.notification.surface.viewholder.f
                    @Override // com.oplus.systemui.plugins.r8.Z3
                    public final void a(float f) {
                        switch (i2) {
                            case 0:
                                i.p(iVar2, f);
                                break;
                            default:
                                iVar2.q(f);
                                break;
                        }
                    }
                });
                c0086c6.a(new D4(5, iVar2));
                return c0086c6;
            default:
                e1.r((e1) this.d, this.c);
                return Unit.a;
        }
    }

    public /* synthetic */ e(e1 e1Var, int i) {
        this.b = 2;
        this.d = e1Var;
        this.c = i;
    }
}
