package androidx.fragment.app;

import android.util.Log;
import androidx.view.result.ActivityResult;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements androidx.view.result.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f1657b;

    public /* synthetic */ c0(k0 k0Var, int i9) {
        this.f1656a = i9;
        this.f1657b = k0Var;
    }

    @Override // androidx.view.result.a
    public final void onActivityResult(Object obj) {
        switch (this.f1656a) {
            case 0:
                ActivityResult activityResult = (ActivityResult) obj;
                k0 k0Var = this.f1657b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) k0Var.f1703w.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                } else {
                    i iVar = k0Var.c;
                    String str = fragmentManager$LaunchedFragmentInfo.f1610a;
                    u uVarD = iVar.d(str);
                    if (uVarD == null) {
                        Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
                    } else {
                        uVarD.u(fragmentManager$LaunchedFragmentInfo.f1611b, activityResult.f349a, activityResult.f350b);
                    }
                }
                break;
            case 1:
                Map map = (Map) obj;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i9 = 0; i9 < arrayList.size(); i9++) {
                    iArr[i9] = ((Boolean) arrayList.get(i9)).booleanValue() ? 0 : -1;
                }
                k0 k0Var2 = this.f1657b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) k0Var2.f1703w.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo2 == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                } else {
                    i iVar2 = k0Var2.c;
                    String str2 = fragmentManager$LaunchedFragmentInfo2.f1610a;
                    if (iVar2.d(str2) == null) {
                        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str2);
                    }
                }
                break;
            default:
                ActivityResult activityResult2 = (ActivityResult) obj;
                k0 k0Var3 = this.f1657b;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) k0Var3.f1703w.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo3 == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                } else {
                    i iVar3 = k0Var3.c;
                    String str3 = fragmentManager$LaunchedFragmentInfo3.f1610a;
                    u uVarD2 = iVar3.d(str3);
                    if (uVarD2 == null) {
                        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str3);
                    } else {
                        uVarD2.u(fragmentManager$LaunchedFragmentInfo3.f1611b, activityResult2.f349a, activityResult2.f350b);
                    }
                }
                break;
        }
    }
}
