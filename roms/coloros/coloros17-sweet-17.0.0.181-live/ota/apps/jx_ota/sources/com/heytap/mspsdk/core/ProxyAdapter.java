package com.heytap.mspsdk.core;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.heytap.msp.ipc.annotation.IPCModule;
import com.heytap.msp.ipc.annotation.IPCType;
import com.heytap.msp.ipc.client.CompatActivityClient;
import com.heytap.msp.ipc.client.CompatProviderClient;
import com.heytap.msp.ipc.client.CompatServiceClient;
import com.heytap.msp.ipc.client.IPCClient;
import com.heytap.mspsdk.constants.MspSdkCode;
import com.heytap.mspsdk.exception.MspSdkException;
import com.heytap.mspsdk.log.MspLog;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes.dex */
public class ProxyAdapter {
    private static final String TAG = "ProxyCompat";

    /* JADX INFO: renamed from: com.heytap.mspsdk.core.ProxyAdapter$1, reason: invalid class name */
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
            try {
                $SwitchMap$com$heytap$msp$ipc$annotation$IPCType[IPCType.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static <T> IPCClient adapt(Context context, Class<T> cls, Parcelable parcelable, Bundle bundle) {
        IPCModule iPCModule;
        Annotation[] annotations = cls.getAnnotations();
        int length = annotations.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                iPCModule = null;
                break;
            }
            Annotation annotation = annotations[i9];
            MspLog.iIgnore(TAG, "annotation name is ".concat(annotation.annotationType().getSimpleName()));
            if (annotation instanceof IPCModule) {
                iPCModule = (IPCModule) annotation;
                MspLog.iIgnore(TAG, "ipcModule is " + iPCModule);
                break;
            }
            i9++;
        }
        if (iPCModule == null) {
            throw new MspSdkException(MspSdkCode.EXCEPTION_CODE_2007_NO_VALID_ANNOTATION, MspSdkCode.EXCEPTION_MSG_2007_NO_VALID_ANNOTATION);
        }
        int i10 = AnonymousClass1.$SwitchMap$com$heytap$msp$ipc$annotation$IPCType[iPCModule.ipcType().ordinal()];
        if (i10 == 1) {
            return new CompatActivityClient(context, iPCModule, bundle);
        }
        if (i10 == 2) {
            return new CompatServiceClient(context, iPCModule, parcelable, bundle);
        }
        if (i10 == 3) {
            return new CompatProviderClient(context, iPCModule, parcelable, bundle);
        }
        throw new MspSdkException(MspSdkCode.EXCEPTION_CODE_2007_NO_VALID_ANNOTATION, MspSdkCode.EXCEPTION_MSG_2007_ANNOTATION_ERROR);
    }
}
