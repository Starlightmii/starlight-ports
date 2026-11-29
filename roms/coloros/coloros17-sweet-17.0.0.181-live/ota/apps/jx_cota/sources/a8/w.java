package a8;

import android.operator.OplusOperatorManager;
import android.os.Bundle;
import com.oplus.cota.main.activity.GuideActivity;
import java.util.ArrayList;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class w extends OplusOperatorManager.CotaObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GuideActivity f177b;

    public w(GuideActivity guideActivity, String str) {
        this.f177b = guideActivity;
        this.f176a = str;
    }

    public final void onCotaExeFinish(int i7, int i10, Bundle bundle) {
        StringBuilder sbR = a0.c.r("silent pac: type=", i7, i10, ", state=", ", bundle=");
        sbR.append(bundle);
        g0.a("GuideActivity", sbR.toString());
        ArrayList<String> stringArrayList = bundle.getStringArrayList("modules_mount_result_info");
        if (stringArrayList == null || stringArrayList.size() > 1) {
            g0.a("GuideActivity", "multi images callback, do not deal with.");
            return;
        }
        String str = stringArrayList.get(0).split(",")[0];
        if (i7 != 1 && i7 == 2 && i10 == 5) {
            String str2 = this.f176a;
            if (str.equals(str2)) {
                g0.a("GuideActivity", "get last installed: " + str2);
                int i11 = GuideActivity.f5255g0;
                this.f177b.A();
                OplusOperatorManager.getInstance().unregisterCotaObserver(this);
            }
        }
    }
}
