package ye;

import androidx.lifecycle.m0;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleParse;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseProtocolTokenHandleParse f13687b;

    public /* synthetic */ d(BaseProtocolTokenHandleParse baseProtocolTokenHandleParse, int i9) {
        this.f13686a = i9;
        this.f13687b = baseProtocolTokenHandleParse;
    }

    @Override // androidx.lifecycle.m0
    public final void onChanged(Object obj) {
        int i9 = this.f13686a;
        BaseProtocolTokenHandleParse baseProtocolTokenHandleParse = this.f13687b;
        switch (i9) {
            case 0:
                baseProtocolTokenHandleParse.lambda$handle$2((String) obj);
                break;
            default:
                baseProtocolTokenHandleParse.lambda$handle$1((CoreResponse) obj);
                break;
        }
    }
}
