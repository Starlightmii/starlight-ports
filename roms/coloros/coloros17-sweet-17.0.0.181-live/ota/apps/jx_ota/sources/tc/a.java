package tc;

import android.content.Context;
import android.os.IRecoverySystem;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.text.TextUtils;
import com.customer.feedback.sdk.model.RequestData;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import n8.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final File f13189a = new File(new File("/cache/recovery"), RequestData.TYPE_LOG);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final File f13190b = new File(new File("/cache/recovery"), RequestData.TYPE_LOG);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(Context context, ArrayList arrayList, String str, boolean z10) throws IOException {
        context.enforceCallingOrSelfPermission("android.permission.RECOVERY", null);
        if (arrayList == null) {
            l.d("InstallPackageUtil", "installPackageForRecovery failed before reboot, packageFileList is null!!!");
            return;
        }
        f13190b.delete();
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            String canonicalPath = ((File) it.next()).getCanonicalPath();
            if (canonicalPath == null || !canonicalPath.equals("/--wipe_data")) {
                if (canonicalPath != null && canonicalPath.startsWith("/mnt")) {
                    canonicalPath = canonicalPath.substring(4);
                }
                l.i("InstallPackageUtil", "!!! REBOOT TO INSTALL " + canonicalPath + " !!!");
                if (canonicalPath != null) {
                    sb2.append("--update_package=".concat(canonicalPath));
                    sb2.append("\n");
                }
            } else {
                z11 = true;
            }
        }
        if (z11) {
            l.i("InstallPackageUtil", "!!!WIPE DATA FOR OTA!!!");
            sb2.append("--wipe_data\n");
        }
        if ("novib".equals(str)) {
            l.i("InstallPackageUtil", "!!!NO VIB UPGRADE!!!");
            sb2.append("novib\n");
        }
        String str2 = "--locale=" + Locale.getDefault().toString();
        if (!TextUtils.isEmpty(str2)) {
            sb2.append(str2);
            sb2.append("\n");
        }
        String[] strArr = {sb2.toString()};
        f13189a.delete();
        StringBuilder sb3 = new StringBuilder();
        String str3 = strArr[0];
        if (!TextUtils.isEmpty(str3)) {
            sb3.append(str3);
            sb3.append("\n");
        }
        try {
            IRecoverySystem.Stub.asInterface(ServiceManager.getService("recovery")).setupBcb(sb3.toString());
        } catch (RemoteException e3) {
            e3.printStackTrace();
        }
        ((PowerManager) context.getSystemService("power")).reboot(str);
        throw new IOException("Reboot failed (no permissions?)");
    }
}
