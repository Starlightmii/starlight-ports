package y;

import android.app.usage.UsageStats;
import com.oplus.thirdkit.sdk.diagnosis.switches.DiagnosisUtil;
import com.oplus.thirdkit.sdk.util.Utils;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13621a;

    public /* synthetic */ a(int i9) {
        this.f13621a = i9;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f13621a) {
            case 0:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i9 = 0; i9 < bArr.length; i9++) {
                    byte b4 = bArr[i9];
                    byte b6 = bArr2[i9];
                    if (b4 != b6) {
                        return b4 - b6;
                    }
                }
                return 0;
            case 1:
                return DiagnosisUtil.lambda$getAppsSortByUsage$0((UsageStats) obj, (UsageStats) obj2);
            default:
                return Utils.lambda$getAppSortByUsage$0((UsageStats) obj, (UsageStats) obj2);
        }
    }
}
