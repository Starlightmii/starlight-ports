package com.oplus.systemui.plugins.seedling.capsule;

import android.content.Context;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainerRoot;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.C;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o extends h {
    public final CapsuleContainerRoot K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Context pluginContext, Context sysUiContext, CapsuleContainerRoot capsuleContainerRoot) {
        super(pluginContext, sysUiContext, capsuleContainerRoot);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(sysUiContext, "sysUiContext");
        Intrinsics.checkNotNullParameter(capsuleContainerRoot, "capsuleContainerRoot");
        this.K = capsuleContainerRoot;
    }

    @Override // com.oplus.systemui.plugins.seedling.base.k
    public final void e() {
        ViewGroup mView = this.a;
        this.s = (CapsuleContainer) mView.requireViewById(R.id.seeding_capsule_container);
        l().setController(this);
        com.heytap.log.core.bean.c cVar = new com.heytap.log.core.bean.c(21);
        CapsuleContainer capsuleContainerL = l();
        capsuleContainerL.setVisibility(8);
        com.heytap.log.core.bean.c cVar2 = C.H;
        Context context = this.d;
        C viewModel = cVar2.x(context);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        capsuleContainerL.n = viewModel;
        com.oplus.systemui.plugins.baseservice.common.d dVar = new com.oplus.systemui.plugins.baseservice.common.d(11, capsuleContainerL);
        if (!Intrinsics.areEqual(dVar, viewModel.d)) {
            viewModel.d = dVar;
            dVar.I(viewModel.g);
        }
        Intrinsics.checkNotNullExpressionValue(mView, "mView");
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        Intrinsics.checkNotNullExpressionValue(viewConfiguration, "get(...)");
        this.K.setTouchEventHandler(new com.oplus.systemui.plugins.seedling.capsule.ui.view.b(mView, viewConfiguration, capsuleContainerL, cVar));
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.h
    public final void k(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        super.k(pw);
        this.K.a(pw);
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.h
    public final int n() {
        return ChangeListenerManager.Companion.getInstance().getPlaceHolderRawWidth(1);
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.h
    public final void o(int i, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "LockScreenCCViewController", "notifyPlaceHolderWidth: width=" + i + " reason=keyguard_" + reason);
        ChangeListenerManager.Companion.getInstance().notifyPlaceHolderWidth(1, i, "keyguard_".concat(reason));
    }
}
