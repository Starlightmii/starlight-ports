package be;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import com.oplus.otaui.activity.EntryActivity;
import hd.q;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f2653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.oplus.drs.core.rt.c f2654b;
    public String c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f2655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f2656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2658h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2659i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2660j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2661k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public EntryActivity f2662l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public w1.f f2663m;

    public static Intent a(d dVar, EntryActivity entryActivity, Intent intent) {
        List<ResolveInfo> listQueryIntentServices = entryActivity.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.size() != 1) {
            return null;
        }
        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
        Intent intent2 = new Intent(intent);
        intent2.setComponent(componentName);
        return intent2;
    }
}
