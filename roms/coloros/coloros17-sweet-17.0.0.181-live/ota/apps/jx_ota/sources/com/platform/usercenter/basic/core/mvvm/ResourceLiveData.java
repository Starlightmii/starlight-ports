package com.platform.usercenter.basic.core.mvvm;

import androidx.lifecycle.f;
import androidx.lifecycle.g0;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class ResourceLiveData<ReturnType> extends g0 {
    private final g0 mCall;
    private final ProtocolHelper mHelper;
    private boolean mIsCancel;
    private final String mKey;
    private final AtomicBoolean started = new AtomicBoolean(false);

    public ResourceLiveData(ProtocolHelper protocolHelper, String str, g0 g0Var) {
        this.mHelper = protocolHelper;
        this.mKey = str;
        this.mCall = g0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActive$0(Resource resource) {
        if (this.mIsCancel) {
            setValue(Resource.cancel(null));
            this.mHelper.remove(this.mKey);
        } else {
            if (Resource.isSuccessed(resource.status) || Resource.isError(resource.status)) {
                this.mHelper.remove(this.mKey);
            }
            setValue(resource);
        }
    }

    public void cancel() {
        this.mIsCancel = true;
    }

    @Override // androidx.lifecycle.g0
    public void onActive() {
        super.onActive();
        if (this.started.compareAndSet(false, true)) {
            this.mCall.observeForever(new f(this, 5));
        }
    }

    @Override // androidx.lifecycle.g0
    public Resource<ReturnType> getValue() {
        return (Resource) super.getValue();
    }
}
