package androidx.activity;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f231b;

    public /* synthetic */ e(ComponentActivity componentActivity, int i7) {
        this.f230a = i7;
        this.f231b = componentActivity;
    }

    @Override // a.b
    public final void a() {
        switch (this.f230a) {
            case 0:
                ComponentActivity componentActivity = this.f231b;
                Bundle bundleA = componentActivity.f206e.f10888b.a("android:support:activity-result");
                if (bundleA != null) {
                    g gVar = componentActivity.j;
                    gVar.getClass();
                    ArrayList<Integer> integerArrayList = bundleA.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList != null && integerArrayList != null) {
                        gVar.f273e = bundleA.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                        gVar.f270a = (Random) bundleA.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
                        Bundle bundle = bundleA.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                        Bundle bundle2 = gVar.f276h;
                        bundle2.putAll(bundle);
                        for (int i7 = 0; i7 < stringArrayList.size(); i7++) {
                            String str = stringArrayList.get(i7);
                            HashMap map = gVar.f272c;
                            boolean zContainsKey = map.containsKey(str);
                            HashMap map2 = gVar.f271b;
                            if (zContainsKey) {
                                Integer num = (Integer) map.remove(str);
                                if (!bundle2.containsKey(str)) {
                                    map2.remove(num);
                                }
                            }
                            Integer num2 = integerArrayList.get(i7);
                            num2.intValue();
                            String str2 = stringArrayList.get(i7);
                            map2.put(num2, str2);
                            map.put(str2, num2);
                        }
                        break;
                    }
                }
                break;
            default:
                a0 a0Var = (a0) ((FragmentActivity) this.f231b).f1446s.f1601b;
                a0Var.d.b(a0Var, a0Var, null);
                break;
        }
    }
}
