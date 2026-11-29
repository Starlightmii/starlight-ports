package com.heytap.msp.ipc.client;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.msp.ipc.annotation.IPCType;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import com.heytap.msp.ipc.interceptor.ClientMethodInterceptor;
import com.heytap.msp.ipc.server.ServerFilter;
import dc.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class IPCClient {
    private static final String NO_ACTION = "NoAction";
    private static final String TAG = "BaseActivityClient";
    protected List<ClientMethodInterceptor> clientMethodInterceptors = new ArrayList();
    protected Context mContext;
    protected Bundle mData;
    private final List<TargetInfo> mTargets;
    protected ServerFilter serverFilter;
    private TargetModifier targetModifier;

    /* JADX INFO: renamed from: com.heytap.msp.ipc.client.IPCClient$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$heytap$msp$ipc$annotation$IPCType;

        static {
            int[] iArr = new int[IPCType.values().length];
            $SwitchMap$com$heytap$msp$ipc$annotation$IPCType = iArr;
            try {
                iArr[IPCType.ACTIVITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$heytap$msp$ipc$annotation$IPCType[IPCType.SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$heytap$msp$ipc$annotation$IPCType[IPCType.PROVIDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public IPCClient(List<TargetInfo> list) {
        this.mTargets = list;
    }

    private List<TargetInfo> queryComponents(Context context, PackageManager packageManager) {
        ProviderInfo providerInfoResolveContentProvider;
        ArrayList arrayList = new ArrayList();
        TargetModifier targetModifier = this.targetModifier;
        for (TargetInfo targetInfoModify : targetModifier != null ? targetModifier.modify(context, this.mTargets) : this.mTargets) {
            TargetModifier targetModifier2 = this.targetModifier;
            if (targetModifier2 != null) {
                targetInfoModify = targetModifier2.modify(context, targetInfoModify);
            }
            if (targetInfoModify == null || !targetInfoModify.isValid()) {
                MspIPCLog.v(TAG, "originTarget is not valid" + targetInfoModify);
            } else {
                int i9 = AnonymousClass1.$SwitchMap$com$heytap$msp$ipc$annotation$IPCType[getIPCType().ordinal()];
                if (i9 == 1) {
                    for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(getActivityIntent(targetInfoModify.packageName, getTargetComponentClass(), targetInfoModify.action, null), 128)) {
                        ActivityInfo activityInfo = resolveInfo.activityInfo;
                        if (activityInfo != null && !TextUtils.isEmpty(activityInfo.packageName)) {
                            ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                            TargetInfo targetInfoFromAction = TargetInfo.fromAction(activityInfo2.packageName, activityInfo2.processName, targetInfoModify.action, activityInfo2.name);
                            if (targetInfoFromAction != null) {
                                arrayList.add(targetInfoFromAction);
                            }
                        }
                    }
                } else if (i9 == 2) {
                    for (ResolveInfo resolveInfo2 : packageManager.queryIntentServices(getServiceIntent(targetInfoModify.packageName, getTargetComponentClass(), targetInfoModify.action, null), 128)) {
                        ServiceInfo serviceInfo = resolveInfo2.serviceInfo;
                        if (serviceInfo != null && !TextUtils.isEmpty(serviceInfo.packageName)) {
                            ServiceInfo serviceInfo2 = resolveInfo2.serviceInfo;
                            TargetInfo targetInfoFromAction2 = TargetInfo.fromAction(serviceInfo2.packageName, serviceInfo2.processName, targetInfoModify.action, serviceInfo2.name);
                            if (targetInfoFromAction2 != null) {
                                arrayList.add(targetInfoFromAction2);
                            }
                        }
                    }
                } else if (i9 == 3 && (providerInfoResolveContentProvider = packageManager.resolveContentProvider(targetInfoModify.authority, 128)) != null && !TextUtils.isEmpty(providerInfoResolveContentProvider.packageName) && (TextUtils.isEmpty(getTargetComponentClass()) || providerInfoResolveContentProvider.name.equals(getTargetComponentClass()))) {
                    TargetInfo targetInfoFromAuth = TargetInfo.fromAuth(providerInfoResolveContentProvider.packageName, providerInfoResolveContentProvider.processName, targetInfoModify.authority, providerInfoResolveContentProvider.name);
                    if (targetInfoFromAuth != null) {
                        arrayList.add(targetInfoFromAuth);
                    }
                }
            }
        }
        return arrayList;
    }

    public Intent getActivityIntent(String str, String str2, String str3, Bundle bundle) {
        StringBuilder sbL = a.l("getActivityIntent --- packageName:", str, ", targetComponentClass:", str2, ", action:");
        sbL.append(str3);
        sbL.append(", bundle:");
        sbL.append(bundle);
        MspIPCLog.d(TAG, sbL.toString());
        Intent intent = new Intent();
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                intent.setPackage(str);
            } else {
                intent.setComponent(new ComponentName(str, str2));
            }
        }
        if (!TextUtils.isEmpty(str3) && !NO_ACTION.equals(str3)) {
            intent.setAction(str3);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        return intent;
    }

    public abstract IPCType getIPCType();

    public abstract String getModuleClass();

    public Intent getServiceIntent(String str, String str2, String str3, Bundle bundle) {
        StringBuilder sbL = a.l("getServiceIntent --- packageName:", str, ", targetClass:", str2, ", action");
        sbL.append(str3);
        sbL.append(", bundle:");
        sbL.append(bundle);
        MspIPCLog.d(TAG, sbL.toString());
        Intent intent = new Intent();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            intent.setComponent(new ComponentName(str, str2));
        }
        intent.setPackage(str);
        intent.setAction(str3);
        intent.putExtra("callingPackage", this.mContext.getPackageName());
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        return intent;
    }

    public abstract String getTargetComponentClass();

    public List<TargetInfo> getTargetsClone(List<TargetInfo> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<TargetInfo> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TargetInfo(it.next()));
        }
        return arrayList;
    }

    public TargetInfo resolveAndroidComponent(Context context) throws IPCBridgeException {
        List<TargetInfo> listQueryComponents = queryComponents(context, this.mContext.getPackageManager());
        MspIPCLog.v(TAG, "get targets:" + StringUtil.listToString(listQueryComponents));
        if (listQueryComponents.isEmpty()) {
            MspIPCLog.e(TAG, "No target found for targets");
            throw new IPCBridgeException("No target found for all targets", 101001);
        }
        ServerFilter serverFilter = this.serverFilter;
        if (serverFilter == null) {
            TargetInfo targetInfo = listQueryComponents.get(0);
            MspIPCLog.v(TAG, "select first package:" + targetInfo);
            return targetInfo;
        }
        MspIPCLog.v(TAG, "serverFilter:".concat(serverFilter.getClass().getName()));
        TargetInfo targetInfoFilter = this.serverFilter.filter(context, getTargetsClone(listQueryComponents));
        if (targetInfoFilter == null || !listQueryComponents.contains(targetInfoFilter)) {
            throw new IPCBridgeException("serverFilter block all app package", 101003);
        }
        MspIPCLog.v(TAG, "filterr result" + targetInfoFilter);
        if (targetInfoFilter.isValid()) {
            return targetInfoFilter;
        }
        throw new IPCBridgeException("serverFilter return unknown package", 101003);
    }

    public void setTargetModifier(TargetModifier targetModifier) {
        this.targetModifier = targetModifier;
    }
}
