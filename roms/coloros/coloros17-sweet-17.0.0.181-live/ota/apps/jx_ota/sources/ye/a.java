package ye;

import androidx.lifecycle.m0;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandle;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseProtocolTokenHandle f13681b;

    public /* synthetic */ a(BaseProtocolTokenHandle baseProtocolTokenHandle, int i9) {
        this.f13680a = i9;
        this.f13681b = baseProtocolTokenHandle;
    }

    @Override // androidx.lifecycle.m0
    public final void onChanged(Object obj) {
        int i9 = this.f13680a;
        BaseProtocolTokenHandle baseProtocolTokenHandle = this.f13681b;
        switch (i9) {
            case 0:
                baseProtocolTokenHandle.lambda$handle$2((String) obj);
                break;
            default:
                baseProtocolTokenHandle.lambda$handle$1((CoreResponse) obj);
                break;
        }
    }
}
