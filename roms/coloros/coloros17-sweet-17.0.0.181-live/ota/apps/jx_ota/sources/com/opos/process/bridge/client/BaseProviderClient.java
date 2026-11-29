package com.opos.process.bridge.client;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.view.e;
import com.heytap.msp.ipc.Constants;
import com.opos.process.bridge.annotation.IBridgeTargetIdentify;
import com.opos.process.bridge.provider.BridgeDispatchException;
import com.opos.process.bridge.provider.BridgeExecuteException;
import com.opos.process.bridge.provider.BundleUtil;
import com.opos.process.bridge.provider.ProcessBridgeLog;
import com.opos.process.bridge.provider.StringUtil;
import com.opos.process.bridge.provider.ThreadLocalUtil;
import fe.a;
import ge.b;
import ge.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class BaseProviderClient extends BaseClient {
    private static final String TAG = "BaseProviderClient";
    protected String[] defaultAuthorities;
    private final List<String> mAuthorities;
    private String mAuthority;
    private final AtomicInteger mMultiProcess;
    private String mPackage;

    public BaseProviderClient(Context context, IBridgeTargetIdentify iBridgeTargetIdentify) {
        this(context, iBridgeTargetIdentify, null);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008c  */
    /* JADX WARN: Multi-variable type inference failed */
    private Bundle callFromRemote(b bVar, Object[] objArr) throws Throwable {
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        ProcessBridgeLog.d(TAG, "multi process --- call remote");
        String str = bVar.c;
        Context context = bVar.f9228a;
        Bundle bundleEncodeParams = BundleUtil.encodeParams(str, bVar.d, bVar.f9230e, objArr);
        Bundle bundle = this.mData;
        if (bundle != null) {
            bundleEncodeParams.putBundle("extras", bundle);
        }
        Uri uri = Uri.parse("content://" + this.mAuthority);
        ProcessBridgeLog.d(TAG, "uri:" + uri.toString() + ",bundle:" + bundleEncodeParams);
        ContentProviderClient contentProviderClient = 0;
        bundleMakeBundle = null;
        Bundle bundleMakeBundle = null;
        try {
            try {
                contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(this.mAuthority);
                try {
                    bundleMakeBundle = contentProviderClientAcquireUnstableContentProviderClient == null ? BundleUtil.makeBundle(101010, "acquireUnstableContentProviderClient error") : context.getContentResolver().call(uri, "dispatch", "", bundleEncodeParams);
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                    }
                } catch (Exception e3) {
                    e = e3;
                    ProcessBridgeLog.e(TAG, "resolve error", e);
                    if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                    }
                    return bundleMakeBundle;
                }
            } catch (Throwable th) {
                th = th;
                contentProviderClient = this;
                if (contentProviderClient != 0) {
                    contentProviderClient.release();
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            contentProviderClientAcquireUnstableContentProviderClient = null;
        } catch (Throwable th2) {
            th = th2;
            if (contentProviderClient != 0) {
                contentProviderClient.release();
            }
            throw th;
        }
        return bundleMakeBundle;
    }

    private Bundle callInSameProcess(b bVar, Object[] objArr) {
        ProcessBridgeLog.d(TAG, "same process --- call direct dispatch");
        HashMap map = new HashMap();
        Context context = bVar.f9228a;
        ProcessBridgeLog.v(TAG, "call serverInterceptors");
        he.b bVar2 = he.b.f9711g;
        bVar2.getClass();
        ProcessBridgeLog.d("ProcessBridgeServer", "getServerInterceptors:");
        Iterator it = bVar2.f9713b.iterator();
        if (it.hasNext()) {
            throw e.e(it);
        }
        ProcessBridgeLog.v(TAG, "ServerInterceptor savedMap:" + map);
        ProcessBridgeLog.v(TAG, "call serverMethodInterceptors");
        ProcessBridgeLog.d("ProcessBridgeServer", "getServerMethodInterceptors:");
        Iterator it2 = bVar2.c.iterator();
        if (it2.hasNext()) {
            throw e.e(it2);
        }
        ProcessBridgeLog.d(TAG, "save map and call Dispatch");
        ThreadLocalUtil.put(map);
        Bundle bundleD = a.f8937a.d(bVar.f9228a, bVar.f9229b, bVar.c, bVar.d, bVar.f9230e, objArr);
        ThreadLocalUtil.remove((Set<String>) map.keySet());
        return bundleD;
    }

    private void getPackageAndAuthority(Context context) throws BridgeExecuteException {
        if (this.mAuthority == null || this.mPackage == null) {
            PackageManager packageManager = this.mContext.getPackageManager();
            this.mAuthorities.clear();
            this.mTargets.clear();
            String[] strArr = this.defaultAuthorities;
            if (strArr != null) {
                this.mAuthorities.addAll(Arrays.asList(strArr));
            }
            ProcessBridgeLog.v(TAG, "query Authorities:" + StringUtil.listToString(this.mAuthorities));
            for (String strReplace : this.mAuthorities) {
                if (!TextUtils.isEmpty(strReplace)) {
                    if (strReplace.contains(Constants.APPLICATION_ID)) {
                        strReplace = strReplace.replace(Constants.APPLICATION_ID, context.getPackageName());
                    }
                    ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(strReplace, 128);
                    if (providerInfoResolveContentProvider != null && !TextUtils.isEmpty(providerInfoResolveContentProvider.packageName) && (TextUtils.isEmpty(getTargetClass()) || providerInfoResolveContentProvider.name.equals(getTargetClass()))) {
                        this.mTargets.add(TargetInfo.targetInfoAuthorities(providerInfoResolveContentProvider.packageName, strReplace, providerInfoResolveContentProvider.name));
                    }
                }
            }
            ProcessBridgeLog.v(TAG, "get targets:" + StringUtil.listToString(this.mTargets));
            if (this.mTargets.size() < 1) {
                ProcessBridgeLog.e(TAG, "No target found for all authorities");
                throw new BridgeExecuteException("No target found for all authorities", 101001);
            }
            this.mPackage = this.mTargets.get(0).packageName;
            this.mAuthority = this.mTargets.get(0).authorities;
            ProcessBridgeLog.v(TAG, "select first package:" + this.mPackage + ", authority:" + this.mAuthority);
        }
        ProcessBridgeLog.d(TAG, "use package:" + this.mPackage + ", authority:" + this.mAuthority);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void addClientMethodInterceptor(ge.a aVar) {
        super.addClientMethodInterceptor(aVar);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public void call(Context context, String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i9, Object... objArr) throws BridgeExecuteException, BridgeDispatchException {
        ProcessBridgeLog.d(TAG, "call method call");
        super.call(context, str, iBridgeTargetIdentify, i9, objArr);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public Object callForResult(Context context, String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i9, Object... objArr) throws BridgeExecuteException, BridgeDispatchException {
        ProcessBridgeLog.d(TAG, "callForResult method call");
        return super.callForResult(context, str, iBridgeTargetIdentify, i9, objArr);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public Bundle callRemote(Context context, String str, IBridgeTargetIdentify iBridgeTargetIdentify, int i9, Object... objArr) throws BridgeExecuteException {
        ProcessBridgeLog.d(TAG, "callRemote");
        if (!BundleUtil.checkParams(objArr)) {
            return BundleUtil.makeBundle(101006, "Invalid params");
        }
        String packageName = context.getPackageName();
        b bVar = new b();
        bVar.f9228a = context;
        bVar.f9229b = packageName;
        bVar.c = str;
        bVar.d = iBridgeTargetIdentify;
        bVar.f9230e = i9;
        ProcessBridgeLog.v(TAG, "call clientMethodInterceptors");
        Iterator<ge.a> it = this.clientMethodInterceptors.iterator();
        if (it.hasNext()) {
            e.y(it.next());
            throw null;
        }
        if (this.mAuthority == null || this.mPackage == null) {
            try {
                if (this.lock.tryLock() || this.lock.tryLock(this.defaultTimeOut, TimeUnit.MILLISECONDS)) {
                    if (this.mMultiProcess.get() < 0) {
                        getPackageAndAuthority(context);
                    }
                    this.lock.unlock();
                } else {
                    ProcessBridgeLog.d(TAG, "lock fail");
                }
            } catch (InterruptedException e3) {
                ProcessBridgeLog.e(TAG, "lock", e3);
                try {
                    this.lock.unlock();
                } catch (Exception e10) {
                    ProcessBridgeLog.e(TAG, "unlock", e10);
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("content://");
        sb2.append(this.mAuthority);
        return checkMultiProcess(context, Uri.parse(sb2.toString())) ? callFromRemote(bVar, objArr) : callInSameProcess(bVar, objArr);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public void checkMainThread() throws BridgeExecuteException {
        ProcessBridgeLog.d(TAG, "ProviderClient checkMainThread");
    }

    public boolean checkMultiProcess(Context context, Uri uri) {
        ProcessBridgeLog.d(TAG, "checkMultiProcess");
        int i9 = this.mMultiProcess.get();
        if (i9 >= 0) {
            return i9 == 1;
        }
        try {
            String myProcessName = ProcessUtil.getMyProcessName(context.getApplicationContext());
            ProviderInfo providerInfoResolveContentProvider = context.getApplicationContext().getPackageManager().resolveContentProvider(uri.getAuthority(), 128);
            if (providerInfoResolveContentProvider != null && !TextUtils.isEmpty(providerInfoResolveContentProvider.processName) && providerInfoResolveContentProvider.processName.equals(myProcessName)) {
                this.mMultiProcess.compareAndSet(-1, 0);
                return false;
            }
        } catch (Exception unused) {
        }
        this.mMultiProcess.compareAndSet(-1, 1);
        return true;
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void checkNullResultType(Object obj, Class cls) throws BridgeExecuteException {
        super.checkNullResultType(obj, cls);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void clearClientMethodInterceptor() {
        super.clearClientMethodInterceptor();
    }

    public String getAuthority() throws BridgeExecuteException {
        if (TextUtils.isEmpty(this.mAuthority)) {
            getPackageAndAuthority(this.mContext);
        }
        return this.mAuthority;
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ Bundle getData() {
        return super.getData();
    }

    public String getTargetClass() {
        return null;
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ boolean removeClientMethodInterceptor(ge.a aVar) {
        return super.removeClientMethodInterceptor(aVar);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void setDefaultTimeOut(int i9) {
        super.setDefaultTimeOut(i9);
    }

    @Override // com.opos.process.bridge.client.BaseClient
    public /* bridge */ /* synthetic */ void setServerFilter(c cVar) {
        super.setServerFilter(cVar);
    }

    public BaseProviderClient(Context context, IBridgeTargetIdentify iBridgeTargetIdentify, Bundle bundle) {
        this.mPackage = null;
        this.mAuthority = null;
        this.mAuthorities = new ArrayList();
        this.defaultAuthorities = null;
        this.mMultiProcess = new AtomicInteger(-1);
        this.mContext = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.mTargetIdentify = iBridgeTargetIdentify;
        this.mData = bundle;
    }
}
