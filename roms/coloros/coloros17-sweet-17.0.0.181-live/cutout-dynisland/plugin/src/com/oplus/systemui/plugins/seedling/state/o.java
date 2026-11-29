package com.oplus.systemui.plugins.seedling.state;

import android.content.Context;
import android.graphics.Color;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.baseservice.keyguard.LockNtfMode;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o implements com.oplus.systemui.plugins.baseservice.keyguard.a {
    public final /* synthetic */ q a;

    public o(q qVar) {
        this.a = qVar;
    }

    @Override // com.oplus.systemui.plugins.baseservice.keyguard.a
    public final void b(LockNtfMode lockNtfMode, String reason, List curItem) {
        Intrinsics.checkNotNullParameter(lockNtfMode, "lockNtfMode");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(curItem, "curItem");
        com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", "onLockNtfModeChanged lockNtfMode: " + lockNtfMode, null, 8);
    }

    @Override // com.oplus.systemui.plugins.baseservice.keyguard.a
    public final void c(boolean z) {
        Object objA;
        com.oplus.systemui.plugins.common.util.o.d("Base", "SysUiStateHelper", AbstractC0517rj.j("onLockCapsuleColorChanged isDark: ", z), null, 8);
        Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
        if (pluginCtx != null) {
            q qVar = this.a;
            try {
                String string = z ? pluginCtx.getResources().getString(R.string.lock_capsule_text_color_dark) : pluginCtx.getResources().getString(R.string.lock_capsule_text_color_light);
                Intrinsics.checkNotNull(string);
                qVar.c.i = Color.parseColor(string);
                qVar.c.h = z;
                objA = Unit.a;
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                com.oplus.systemui.plugins.common.util.o.j("Base", "SysUiStateHelper", "onLockCapsuleColorChanged e: " + thA, 8);
            }
        }
    }
}
