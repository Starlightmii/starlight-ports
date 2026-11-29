package com.oplus.nearx.cloudconfig.datasource;

import android.content.Context;
import com.heytap.msp.v2.result.BaseAppError;
import com.oplus.nearx.cloudconfig.bean.CheckUpdateConfigResponse;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.n;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", BaseAppError.CODE_SUCCESS_INFO, "Lkotlin/n;", "invoke", "(Z)V", "com/oplus/nearx/cloudconfig/datasource/ConfigsUpdateLogic$doCheckUpdate$1$2", "<anonymous>"}, k = 3, mv = {1, 4, 0})
final class ConfigsUpdateLogic$doCheckUpdate$$inlined$also$lambda$1 extends Lambda implements sf.b {
    final /* synthetic */ Context $context$inlined;
    final /* synthetic */ CheckUpdateConfigResponse $response;
    final /* synthetic */ List $willCheckList$inlined;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigsUpdateLogic$doCheckUpdate$$inlined$also$lambda$1(CheckUpdateConfigResponse checkUpdateConfigResponse, a aVar, List list, Context context) {
        super(1);
        this.$response = checkUpdateConfigResponse;
        this.$willCheckList$inlined = list;
        this.$context$inlined = context;
    }

    @Override // sf.b
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return n.f10928a;
    }

    public final void invoke(boolean z10) {
        Lazy lazy = com.oplus.nearx.cloudconfig.b.f7887a;
        com.oplus.nearx.cloudconfig.b.f7888b.set(false);
        if (!z10 || this.$response.getProduct_max_version() != null) {
            throw null;
        }
        throw null;
    }
}
