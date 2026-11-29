package com.oplus.nearx.cloudconfig.datasource;

import android.content.Context;
import com.heytap.msp.v2.result.BaseAppError;
import com.oplus.nearx.cloudconfig.bean.UpdateConfigItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", BaseAppError.CODE_SUCCESS_INFO, "Lkotlin/n;", "invoke", "(Z)V", "com/oplus/nearx/cloudconfig/datasource/ConfigsUpdateLogic$configDownloadAndDelete$1$1", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class ConfigsUpdateLogic$configDownloadAndDelete$$inlined$forEach$lambda$1 extends Lambda implements sf.b {
    final /* synthetic */ sf.b $callback$inlined;
    final /* synthetic */ Context $context$inlined;
    final /* synthetic */ UpdateConfigItem $it;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigsUpdateLogic$configDownloadAndDelete$$inlined$forEach$lambda$1(UpdateConfigItem updateConfigItem, a aVar, sf.b bVar, Context context) {
        super(1);
        this.$it = updateConfigItem;
        this.$callback$inlined = bVar;
        this.$context$inlined = context;
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return n.f10928a;
    }

    public final void invoke(boolean z10) {
        if (z10) {
            throw null;
        }
        this.$callback$inlined.invoke(Boolean.valueOf(z10));
    }
}
