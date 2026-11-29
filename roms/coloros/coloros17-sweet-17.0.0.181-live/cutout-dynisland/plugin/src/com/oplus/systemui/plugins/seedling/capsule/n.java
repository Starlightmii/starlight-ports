package com.oplus.systemui.plugins.seedling.capsule;

import android.content.Context;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainer;
import com.oplus.systemui.plugins.seedling.capsule.ui.view.CapsuleContainerRoot;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.z;
import com.oplus.systemui.plugins.seedling.plugin.process.ChangeListenerManager;
import java.io.PrintWriter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n extends h {
    public final Context K;
    public final CapsuleContainerRoot L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context pluginContext, Context sysUiContext, CapsuleContainerRoot capsuleContainerRoot) {
        super(pluginContext, sysUiContext, capsuleContainerRoot);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(sysUiContext, "sysUiContext");
        Intrinsics.checkNotNullParameter(capsuleContainerRoot, "capsuleContainerRoot");
        this.K = pluginContext;
        this.L = capsuleContainerRoot;
    }

    @Override // com.oplus.systemui.plugins.seedling.base.k
    public final void e() {
        ViewGroup mView = this.a;
        this.s = (CapsuleContainer) mView.requireViewById(R.id.seeding_capsule_container);
        l().setController(this);
        com.oplus.systemui.plugins.baseservice.common.d dVar = new com.oplus.systemui.plugins.baseservice.common.d(9, this);
        CapsuleContainer capsuleContainerL = l();
        y(Intrinsics.areEqual(com.oplus.systemui.plugins.seedling.statemachine.i.b(), "CAPSULE_STATE"), false);
        capsuleContainerL.setAlpha(1.0f);
        com.heytap.log.core.bean.c cVar = z.O;
        Context context = this.K;
        z viewModel = cVar.w(context);
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        capsuleContainerL.n = viewModel;
        com.oplus.systemui.plugins.baseservice.common.d dVar2 = new com.oplus.systemui.plugins.baseservice.common.d(11, capsuleContainerL);
        if (!Intrinsics.areEqual(dVar2, viewModel.d)) {
            viewModel.d = dVar2;
            dVar2.I(viewModel.g);
        }
        Intrinsics.checkNotNullExpressionValue(mView, "mView");
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        Intrinsics.checkNotNullExpressionValue(viewConfiguration, "get(...)");
        this.L.setTouchEventHandler(new com.oplus.systemui.plugins.seedling.capsule.ui.view.b(mView, viewConfiguration, capsuleContainerL, dVar));
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.h
    public final void k(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        super.k(pw);
        this.L.a(pw);
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.h
    public final int n() {
        return ChangeListenerManager.Companion.getInstance().getPlaceHolderRawWidth(0);
    }

    @Override // com.oplus.systemui.plugins.seedling.capsule.h
    public final void o(int i, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        com.oplus.systemui.plugins.common.util.o.t("Capsule", "LauncherCCViewController", "notifyPlaceHolderWidth: width=" + i + " reason=" + reason);
        ChangeListenerManager.Companion.getInstance().notifyPlaceHolderWidth(0, i, reason);
    }
}
