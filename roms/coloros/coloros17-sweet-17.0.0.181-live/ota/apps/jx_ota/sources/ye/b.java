package ye;

import androidx.lifecycle.m0;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleBound;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseProtocolTokenHandleBound f13683b;

    public /* synthetic */ b(BaseProtocolTokenHandleBound baseProtocolTokenHandleBound, int i9) {
        this.f13682a = i9;
        this.f13683b = baseProtocolTokenHandleBound;
    }

    @Override // androidx.lifecycle.m0
    public final void onChanged(Object obj) {
        int i9 = this.f13682a;
        BaseProtocolTokenHandleBound baseProtocolTokenHandleBound = this.f13683b;
        switch (i9) {
            case 0:
                baseProtocolTokenHandleBound.lambda$fetchFromNetwork$2(obj);
                break;
            case 1:
                baseProtocolTokenHandleBound.lambda$fetchFromNetwork$3(obj);
                break;
            default:
                baseProtocolTokenHandleBound.lambda$fetchData$0(obj);
                break;
        }
    }
}
