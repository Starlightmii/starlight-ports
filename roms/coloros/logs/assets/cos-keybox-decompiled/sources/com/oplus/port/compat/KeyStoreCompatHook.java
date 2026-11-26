package com.oplus.port.compat;

import android.util.Log;
import java.security.Provider;
import java.security.Security;
import k.d;

/* JADX INFO: loaded from: classes.dex */
public final class KeyStoreCompatHook {
    public static volatile boolean a;

    public static synchronized void install(boolean z) {
        try {
            if (a) {
                return;
            }
            try {
                String[] strArr = {"android.security.keystore2.AndroidKeyStoreProvider", "android.security.keystore.AndroidKeyStoreProvider"};
                for (int i = 0; i < 2; i++) {
                    try {
                        Class.forName(strArr[i]).getMethod("install", null).invoke(null, null);
                        break;
                    } catch (ClassNotFoundException unused) {
                    }
                }
                Provider provider = Security.getProvider("AndroidKeyStore");
                if (provider == null) {
                    Log.w("CosKeybox", "AndroidKeyStore provider unavailable; skipping compat hook");
                    return;
                }
                if (provider instanceof CompatProvider) {
                    a = true;
                    return;
                }
                Security.removeProvider("AndroidKeyStore");
                int iInsertProviderAt = Security.insertProviderAt(new CompatProvider(provider, z), 1);
                a = true;
                Log.i("CosKeybox", "Installed CompatProvider at pos=" + iInsertProviderAt + " hasKeybox=" + (d.p() != null) + " spoofProvider=" + z);
            } catch (Throwable th) {
                Log.e("CosKeybox", "Failed to install KeyStoreCompatHook", th);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
