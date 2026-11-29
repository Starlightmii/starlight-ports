package androidx.lifecycle;

import com.platform.usercenter.basic.core.mvvm.ApiResponse;
import com.platform.usercenter.basic.core.mvvm.BaseApiResponse;
import com.platform.usercenter.basic.core.mvvm.BaseApiResponseAndErrorData;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.NetworkResource;
import com.platform.usercenter.basic.core.mvvm.Resource;
import com.platform.usercenter.basic.core.mvvm.ResourceLiveData;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolNoTokenHandle;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolNoTokenHandleParse;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1830b;

    public /* synthetic */ f(Object obj, int i9) {
        this.f1829a = i9;
        this.f1830b = obj;
    }

    @Override // androidx.lifecycle.m0
    public final void onChanged(Object obj) {
        switch (this.f1829a) {
            case 0:
                ((k0) this.f1830b).setValue(obj);
                break;
            case 1:
                ((kotlinx.coroutines.channels.e) this.f1830b).u(obj);
                break;
            case 2:
                ((BaseApiResponse) this.f1830b).lambda$new$0((ApiResponse) obj);
                break;
            case 3:
                ((BaseApiResponseAndErrorData) this.f1830b).lambda$new$0((ApiResponse) obj);
                break;
            case 4:
                ((NetworkResource) this.f1830b).lambda$fetchFromNetwork$0(obj);
                break;
            case 5:
                ((ResourceLiveData) this.f1830b).lambda$onActive$0((Resource) obj);
                break;
            case 6:
                ((BaseProtocolNoTokenHandle) this.f1830b).lambda$handle$1((CoreResponse) obj);
                break;
            default:
                ((BaseProtocolNoTokenHandleParse) this.f1830b).lambda$handle$1((CoreResponse) obj);
                break;
        }
    }
}
