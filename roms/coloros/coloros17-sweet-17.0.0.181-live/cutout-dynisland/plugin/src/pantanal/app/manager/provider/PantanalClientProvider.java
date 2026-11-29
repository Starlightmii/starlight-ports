package pantanal.app.manager.provider;

import android.os.Bundle;
import com.oplus.channel.server.provider.ChannelServerProvider;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.Oh;
import com.oplus.systemui.plugins.r8.Uh;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class PantanalClientProvider extends ChannelServerProvider {
    public static final Uh Companion = new Uh();
    public static final String TAG = "CardServerProvider";

    @Override // android.content.ContentProvider
    public Bundle call(String authority, String method, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(method, "method");
        Oh oh = Oh.b;
        StringBuilder sbM = AbstractC0517rj.m("call provider:", authority, ", method = ", method, ", args = ");
        sbM.append(str);
        sbM.append(",extraBundle = ");
        sbM.append(bundle);
        ILog.DefaultImpls.i$default(oh, "CardServerProvider", sbM.toString(), false, null, false, 0, false, null, 252, null);
        return super.call(authority, method, str, bundle);
    }

    @Override // com.oplus.channel.server.provider.ChannelServerProvider
    public String getAuthority() {
        return providerAuthority();
    }

    public abstract String providerAuthority();
}
