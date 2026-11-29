package androidx.activity;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a0;
import androidx.fragment.app.p0;
import androidx.lifecycle.o0;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements z0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f229b;

    public /* synthetic */ d(int i7, Object obj) {
        this.f228a = i7;
        this.f229b = obj;
    }

    @Override // z0.c
    public final Bundle a() {
        Object obj = this.f229b;
        switch (this.f228a) {
            case 0:
                int i7 = ComponentActivity.f203r;
                Bundle bundle = new Bundle();
                g gVar = ((ComponentActivity) obj).j;
                gVar.getClass();
                HashMap map = gVar.f272c;
                bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(map.values()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(map.keySet()));
                bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(gVar.f273e));
                bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) gVar.f276h.clone());
                bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", gVar.f270a);
                return bundle;
            case 1:
                int i10 = FragmentActivity.f1445x;
                FragmentActivity fragmentActivity = (FragmentActivity) obj;
                while (FragmentActivity.r(((a0) fragmentActivity.f1446s.f1601b).d)) {
                }
                fragmentActivity.f1447t.e(androidx.lifecycle.m.ON_STOP);
                return new Bundle();
            case 2:
                return ((p0) obj).S();
            default:
                return o0.a((o0) obj);
        }
    }
}
