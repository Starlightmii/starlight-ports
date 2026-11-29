package com.heytap.usercenter.accountsdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.platform.usercenter.basic.provider.MspOpenIdProvider;
import com.platform.usercenter.basic.provider.OpenIdBean;
import com.platform.usercenter.basic.provider.OpenIdFactory;
import com.platform.usercenter.tools.log.UCLogUtil;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"StaticFieldLeak"})
class b implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7173a = "com.heytap.usercenter.accountsdk.b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AccountSDKConfig f7174b;
    private final OpenIdFactory c;
    private final SparseArray<String> d = new SparseArray<>();

    public b(AccountSDKConfig accountSDKConfig) {
        this.f7174b = accountSDKConfig;
        this.c = OpenIdFactory.getInstance(accountSDKConfig.mContext);
    }

    private boolean c() {
        return (TextUtils.isEmpty(this.f7174b.guid) && TextUtils.isEmpty(this.f7174b.ouid) && TextUtils.isEmpty(this.f7174b.duid) && TextUtils.isEmpty(this.f7174b.auid) && TextUtils.isEmpty(this.f7174b.apid)) ? false : true;
    }

    public void a() {
        if (c()) {
            OpenIdFactory openIdFactory = this.c;
            AccountSDKConfig accountSDKConfig = this.f7174b;
            openIdFactory.addProvider(MspOpenIdProvider.inject(new OpenIdBean(accountSDKConfig.guid, accountSDKConfig.ouid, accountSDKConfig.duid, accountSDKConfig.auid, accountSDKConfig.apid)));
        }
        Context context = this.f7174b.mContext;
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(this);
        }
    }

    public boolean b() {
        return this.d.size() > 0;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.d.append(activity.hashCode(), activity.getComponentName().getClassName());
        UCLogUtil.e("add activity = " + this.d.size());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        this.d.remove(activity.hashCode());
        UCLogUtil.e("remove activity = " + this.d.size());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        UCLogUtil.i(f7173a, "onActivitySaveInstanceState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
