package com.heytap.msp.ipc.client;

import com.heytap.msp.ipc.annotation.IPCModule;
import com.heytap.msp.ipc.annotation.IPCType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class IPCModuleUtil {

    /* JADX INFO: renamed from: com.heytap.msp.ipc.client.IPCModuleUtil$1, reason: invalid class name */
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

    public static List<TargetInfo> of(IPCModule iPCModule) {
        ArrayList arrayList = new ArrayList();
        if (iPCModule != null) {
            int i9 = AnonymousClass1.$SwitchMap$com$heytap$msp$ipc$annotation$IPCType[iPCModule.ipcType().ordinal()];
            int i10 = 0;
            if (i9 == 1 || i9 == 2) {
                String[] strArrAuthsOrActions = iPCModule.authsOrActions();
                int length = strArrAuthsOrActions.length;
                while (i10 < length) {
                    TargetInfo targetInfoFromAction = TargetInfo.fromAction(iPCModule.targetPackage(), null, strArrAuthsOrActions[i10], iPCModule.targetComponentClass());
                    if (targetInfoFromAction != null) {
                        arrayList.add(targetInfoFromAction);
                    }
                    i10++;
                }
            } else if (i9 == 3) {
                String[] strArrAuthsOrActions2 = iPCModule.authsOrActions();
                int length2 = strArrAuthsOrActions2.length;
                while (i10 < length2) {
                    TargetInfo targetInfoFromAuth = TargetInfo.fromAuth(iPCModule.targetPackage(), null, strArrAuthsOrActions2[i10], iPCModule.targetComponentClass());
                    if (targetInfoFromAuth != null) {
                        arrayList.add(targetInfoFromAuth);
                    }
                    i10++;
                }
            }
        }
        return arrayList;
    }
}
