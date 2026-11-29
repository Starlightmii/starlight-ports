package com.allawn.cryptography.teesdk;

import com.allawn.cryptography.util.LogUtil;
import com.oplus.hardware.cryptoeng.CryptoEngManager;
import com.oplus.os.OplusBuild;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class SystemChannel {
    private static final String CRYPTOENG_HIDL_CLASS = "vendor.oplus.hardware.cryptoeng.V1_0.ICryptoeng";
    private static final String CRYPTOENG_HIDL_METHOD = "cryptoeng_invoke_command";
    private static final int MIN_SDK_SUB_VERSION = 31;
    private static final int MIN_SDK_VERSION = 29;
    private static final int OS_13_0 = 26;
    private static final String TAG = "SystemChannel";
    private static volatile SystemChannel sInstance;

    private SystemChannel() {
    }

    private static ArrayList<Byte> cryptoengInvokeCommand(ArrayList<Byte> arrayList) {
        try {
            Class<?> cls = Class.forName(CRYPTOENG_HIDL_CLASS);
            Object cryptoEngService = getCryptoEngService();
            if (cryptoEngService != null) {
                return (ArrayList) cls.getMethod(CRYPTOENG_HIDL_METHOD, ArrayList.class).invoke(cryptoEngService, arrayList);
            }
            return null;
        } catch (Exception e3) {
            LogUtil.w(TAG, "cryptoengInvokeCommand error. " + e3);
            return null;
        }
    }

    private static Object getCryptoEngService() {
        try {
            Class<?> cls = Class.forName(CRYPTOENG_HIDL_CLASS);
            return cls.getMethod("getService", null).invoke(cls, null);
        } catch (Exception e3) {
            LogUtil.d(TAG, "getCryptoEngService error. " + e3);
            return null;
        }
    }

    public static SystemChannel getInstance() {
        if (sInstance == null) {
            synchronized (SystemChannel.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new SystemChannel();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    private static boolean osdkCheck() {
        int i9 = OplusBuild.VERSION.SDK_VERSION;
        if (i9 > 29) {
            return true;
        }
        return i9 == 29 && OplusBuild.VERSION.SDK_SUB_VERSION >= 31;
    }

    private byte[] processCmdV2HIDL(byte[] bArr) {
        ArrayList<Byte> arrayListCryptoengInvokeCommand;
        int size;
        ArrayList arrayList = new ArrayList();
        for (byte b4 : bArr) {
            arrayList.add(Byte.valueOf(b4));
        }
        byte[] bArr2 = null;
        try {
            arrayListCryptoengInvokeCommand = cryptoengInvokeCommand(arrayList);
        } catch (Exception e3) {
            LogUtil.w(TAG, "processCmdV2HIDL failed, try again. " + e3);
            try {
                arrayListCryptoengInvokeCommand = cryptoengInvokeCommand(arrayList);
            } catch (Exception e10) {
                LogUtil.e(TAG, "processCmdV2HIDL failed again. " + e10);
                arrayListCryptoengInvokeCommand = null;
            }
        }
        if (arrayListCryptoengInvokeCommand != null && (size = arrayListCryptoengInvokeCommand.size()) > 0) {
            bArr2 = new byte[size];
            for (int i9 = 0; i9 < size; i9++) {
                bArr2[i9] = arrayListCryptoengInvokeCommand.get(i9).byteValue();
            }
        }
        return bArr2;
    }

    public byte[] processCmdV2(byte[] bArr) {
        try {
            return (OplusBuild.getOplusOSVERSION() < 26 || !osdkCheck()) ? processCmdV2HIDL(bArr) : CryptoEngManager.getInstance().cryptoEngCommand(bArr);
        } catch (Exception e3) {
            LogUtil.e(TAG, "processCmdV2 error. " + e3);
            return processCmdV2HIDL(bArr);
        } catch (NoClassDefFoundError unused) {
            LogUtil.w(TAG, "processCmdV2 error, NoClassDefFound.");
            return processCmdV2HIDL(bArr);
        }
    }
}
