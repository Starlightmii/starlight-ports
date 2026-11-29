package fc;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.managementapi.oemsystemupdate.model.SystemUpdate;
import ic.f;
import java.time.Instant;
import n8.h;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static SystemUpdate a(Context context) {
        long jMax;
        Instant instantOfEpochMilli;
        f fVar = f.f9938f;
        if (fVar == null) {
            return null;
        }
        String str = (String) fVar.l("", "new_otaVersion");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int i9 = -1;
        int iE = fVar.e(-1, "new_androidApiLevel");
        if (iE <= 0) {
            String str2 = (String) fVar.l("", "new_androidVersion");
            if (!TextUtils.isEmpty(str2)) {
                for (String str3 : str2.replaceAll("[^0-9]", " ").trim().split("\\s+")) {
                    if (!str3.isEmpty()) {
                        try {
                            int i10 = Integer.parseInt(str3);
                            if (i10 >= 21 && i10 < 100) {
                                i9 = i10;
                                break;
                            }
                        } catch (NumberFormatException unused) {
                            continue;
                        }
                    }
                }
            }
            iE = i9 > 0 ? i9 : Build.VERSION.SDK_INT;
        }
        try {
            jMax = Math.max(0L, ic.b.f9933g.n());
        } catch (Exception unused2) {
            jMax = 0;
        }
        String strN = (String) fVar.l("", "google_patch_version");
        if (TextUtils.isEmpty(strN)) {
            strN = h.n();
        }
        if (TextUtils.isEmpty(strN) || !strN.matches("\\d{4}-\\d{2}-\\d{2}")) {
            strN = "1970-01-01";
        }
        SystemUpdate.ApiLevelChange apiLevelChange = iE > Build.VERSION.SDK_INT ? SystemUpdate.ApiLevelChange.API_LEVEL_CHANGE_WITH_API_LEVEL_CHANGE : SystemUpdate.ApiLevelChange.API_LEVEL_CHANGE_WITHOUT_API_LEVEL_CHANGE;
        long jG = fVar.g("receiver_new_version_global_time_ms", 0L);
        if (jG > 0) {
            instantOfEpochMilli = Instant.ofEpochMilli(jG);
        } else {
            long jG2 = fVar.g("receiver_new_version_time", 0L);
            instantOfEpochMilli = jG2 > 0 ? Instant.ofEpochMilli(jG2) : Instant.ofEpochMilli(com.oplus.ota.downloader.util.b.p(context));
        }
        return SystemUpdate.builder().setName(str).setApiLevel(Integer.valueOf(iE)).setApiLevelChange(apiLevelChange).setReceivedTime(instantOfEpochMilli).setSecurityPatchLevel(strN).setSizeBytes(Long.valueOf(jMax)).build();
    }
}
