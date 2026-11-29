package com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel;

import android.view.View;
import com.oplus.systemui.plugins.seedling.capsule.data.model.ContentState;
import java.util.ArrayList;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0809b implements Consumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ u b;

    public /* synthetic */ C0809b(u uVar, int i) {
        this.a = i;
        this.b = uVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        com.oplus.systemui.plugins.seedling.engine.statemachineengine.B it = (com.oplus.systemui.plugins.seedling.engine.statemachineengine.B) obj;
        switch (this.a) {
            case 0:
                u uVar = this.b;
                uVar.x("onStabled:" + uVar.h);
                if (uVar.i) {
                    com.oplus.systemui.plugins.seedling.statemachine.i.c(new C0810c(uVar, 0));
                }
                break;
            case 1:
                Intrinsics.checkNotNullParameter(it, "it");
                this.b.o(ContentState.c);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(it, "it");
                this.b.o(ContentState.b);
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                u uVar2 = this.b;
                ArrayList arrayList = uVar2.m;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    com.oplus.systemui.plugins.seedling.capsule.data.model.a aVar = (com.oplus.systemui.plugins.seedling.capsule.data.model.a) obj2;
                    View viewI = uVar2.i(aVar);
                    if (viewI != null) {
                        ((com.oplus.systemui.plugins.seedling.capsule.data.repo.e) aVar.n).b(viewI, true);
                    }
                }
                break;
        }
    }
}
