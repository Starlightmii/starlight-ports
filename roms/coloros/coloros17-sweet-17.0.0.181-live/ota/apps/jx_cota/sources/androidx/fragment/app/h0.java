package androidx.fragment.app;

import android.util.Log;
import androidx.activity.result.ActivityResult;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h0 implements androidx.activity.result.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p0 f1526b;

    public /* synthetic */ h0(p0 p0Var, int i7) {
        this.f1525a = i7;
        this.f1526b = p0Var;
    }

    @Override // androidx.activity.result.a
    public final void a(Object obj) {
        switch (this.f1525a) {
            case 0:
                Map map = (Map) obj;
                String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    iArr[i7] = ((Boolean) arrayList.get(i7)).booleanValue() ? 0 : -1;
                }
                p0 p0Var = this.f1526b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) p0Var.C.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                } else {
                    v0 v0Var = p0Var.f1568c;
                    String str = fragmentManager$LaunchedFragmentInfo.f1454a;
                    Fragment fragmentC = v0Var.c(str);
                    if (fragmentC == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
                    } else {
                        fragmentC.onRequestPermissionsResult(fragmentManager$LaunchedFragmentInfo.f1455b, strArr, iArr);
                    }
                }
                break;
            case 1:
                ActivityResult activityResult = (ActivityResult) obj;
                p0 p0Var2 = this.f1526b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) p0Var2.C.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo2 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                } else {
                    v0 v0Var2 = p0Var2.f1568c;
                    String str2 = fragmentManager$LaunchedFragmentInfo2.f1454a;
                    Fragment fragmentC2 = v0Var2.c(str2);
                    if (fragmentC2 == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str2);
                    } else {
                        fragmentC2.onActivityResult(fragmentManager$LaunchedFragmentInfo2.f1455b, activityResult.f255a, activityResult.f256b);
                    }
                }
                break;
            default:
                ActivityResult activityResult2 = (ActivityResult) obj;
                p0 p0Var3 = this.f1526b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) p0Var3.C.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                } else {
                    v0 v0Var3 = p0Var3.f1568c;
                    String str3 = fragmentManager$LaunchedFragmentInfo3.f1454a;
                    Fragment fragmentC3 = v0Var3.c(str3);
                    if (fragmentC3 == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str3);
                    } else {
                        fragmentC3.onActivityResult(fragmentManager$LaunchedFragmentInfo3.f1455b, activityResult2.f255a, activityResult2.f256b);
                    }
                }
                break;
        }
    }
}
