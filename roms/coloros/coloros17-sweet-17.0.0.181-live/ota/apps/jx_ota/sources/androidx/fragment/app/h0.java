package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import androidx.view.result.ActivityResult;
import androidx.view.result.IntentSenderRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends re.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1675e;

    public /* synthetic */ h0(int i9) {
        this.f1675e = i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // re.c
    public w9.a C(Context context, Intent intent) {
        switch (this.f1675e) {
            case 1:
                String[] input = (String[]) intent;
                kotlin.jvm.internal.j.g(context, "context");
                kotlin.jvm.internal.j.g(input, "input");
                if (input.length == 0) {
                    return new w9.a(kotlin.collections.x.n0());
                }
                for (String str : input) {
                    if (str == null) {
                        throw new NullPointerException("permission must be non-null");
                    }
                    if (context.checkPermission(str, Process.myPid(), Process.myUid()) != 0) {
                        return null;
                    }
                }
                int iO0 = kotlin.collections.x.o0(input.length);
                if (iO0 < 16) {
                    iO0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iO0);
                for (String str2 : input) {
                    Pair pair = new Pair(str2, Boolean.TRUE);
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                return new w9.a(linkedHashMap);
            default:
                return super.C(context, intent);
        }
    }

    @Override // re.c
    public final Object N(Intent intent, int i9) {
        switch (this.f1675e) {
            case 0:
                return new ActivityResult(intent, i9);
            case 1:
                if (i9 == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra == null || stringArrayExtra == null) {
                        return kotlin.collections.x.n0();
                    }
                    ArrayList arrayList = new ArrayList(intArrayExtra.length);
                    for (int i10 : intArrayExtra) {
                        arrayList.add(Boolean.valueOf(i10 == 0));
                    }
                    ArrayList arrayListR = kotlin.collections.k.R(stringArrayExtra);
                    Iterator it = arrayListR.iterator();
                    Iterator it2 = arrayList.iterator();
                    ArrayList arrayList2 = new ArrayList(Math.min(kotlin.collections.p.u0(arrayListR), kotlin.collections.p.u0(arrayList)));
                    while (it.hasNext() && it2.hasNext()) {
                        arrayList2.add(new Pair(it.next(), it2.next()));
                    }
                    return kotlin.collections.x.t0(arrayList2);
                }
                return kotlin.collections.x.n0();
            default:
                return new ActivityResult(intent, i9);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // re.c
    public final Intent r(Context context, Intent input) {
        Bundle bundleExtra;
        switch (this.f1675e) {
            case 0:
                IntentSenderRequest intentSenderRequest = (IntentSenderRequest) input;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = intentSenderRequest.f354b;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        intentSenderRequest = new IntentSenderRequest(intentSenderRequest.f353a, intentSenderRequest.c, intentSenderRequest.d);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", intentSenderRequest);
                if (Log.isLoggable("FragmentManager", 2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
            case 1:
                String[] input2 = (String[]) input;
                kotlin.jvm.internal.j.g(context, "context");
                kotlin.jvm.internal.j.g(input2, "input");
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input2);
                kotlin.jvm.internal.j.f(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return intentPutExtra;
            default:
                kotlin.jvm.internal.j.g(context, "context");
                kotlin.jvm.internal.j.g(input, "input");
                return input;
        }
    }
}
