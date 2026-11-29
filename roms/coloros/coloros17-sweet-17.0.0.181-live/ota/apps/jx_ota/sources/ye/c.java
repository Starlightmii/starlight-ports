package ye;

import androidx.lifecycle.g0;
import androidx.lifecycle.m0;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandleBound;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseProtocolTokenHandleBound f13685b;
    public final /* synthetic */ g0 c;

    public /* synthetic */ c(BaseProtocolTokenHandleBound baseProtocolTokenHandleBound, g0 g0Var, int i9) {
        this.f13684a = i9;
        this.f13685b = baseProtocolTokenHandleBound;
        this.c = g0Var;
    }

    @Override // androidx.lifecycle.m0
    public final void onChanged(Object obj) {
        switch (this.f13684a) {
            case 0:
                this.f13685b.lambda$fetchData$1(this.c, obj);
                break;
            default:
                this.f13685b.lambda$fetchFromNetwork$8(this.c, (String) obj);
                break;
        }
    }
}
