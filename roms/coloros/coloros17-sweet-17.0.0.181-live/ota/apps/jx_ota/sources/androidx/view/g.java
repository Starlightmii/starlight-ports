package androidx.view;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.view.result.IntentSenderRequest;
import androidx.view.result.f;
import java.util.Arrays;
import java.util.HashSet;
import q.b;
import re.c;
import w9.a;

/* JADX INFO: loaded from: classes.dex */
public final class g extends f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f337i;

    public g(ComponentActivity componentActivity) {
        this.f337i = componentActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.view.result.f
    public final void b(int i9, c cVar, Intent intent) {
        Bundle bundle;
        ComponentActivity componentActivity = this.f337i;
        a aVarC = cVar.C(componentActivity, intent);
        if (aVarC != null) {
            new Handler(Looper.getMainLooper()).post(new f(this, i9, aVarC, 0));
            return;
        }
        Intent intentR = cVar.r(componentActivity, intent);
        if (intentR.getExtras() != null && intentR.getExtras().getClassLoader() == null) {
            intentR.setExtrasClassLoader(componentActivity.getClassLoader());
        }
        if (intentR.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
            Bundle bundleExtra = intentR.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            intentR.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            bundle = bundleExtra;
        } else {
            bundle = null;
        }
        if (!"androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentR.getAction())) {
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentR.getAction())) {
                q.a.b(componentActivity, intentR, i9, bundle);
                return;
            }
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentR.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                q.a.c(componentActivity, intentSenderRequest.f353a, i9, intentSenderRequest.f354b, intentSenderRequest.c, intentSenderRequest.d, 0, bundle);
                return;
            } catch (IntentSender.SendIntentException e3) {
                new Handler(Looper.getMainLooper()).post(new f(this, i9, e3, 1));
                return;
            }
        }
        String[] stringArrayExtra = intentR.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        if (stringArrayExtra == null) {
            stringArrayExtra = new String[0];
        }
        HashSet hashSet = new HashSet();
        for (String str : stringArrayExtra) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException(e.p(new StringBuilder("Permission request for permissions "), Arrays.toString(stringArrayExtra), " must not contain null or empty values"));
            }
        }
        int size = hashSet.size();
        String[] strArr = size > 0 ? new String[stringArrayExtra.length - size] : stringArrayExtra;
        if (size > 0) {
            if (size == stringArrayExtra.length) {
                return;
            }
            int i10 = 0;
            for (int i11 = 0; i11 < stringArrayExtra.length; i11++) {
                if (!hashSet.contains(Integer.valueOf(i11))) {
                    strArr[i10] = stringArrayExtra[i11];
                    i10++;
                }
            }
        }
        if (componentActivity instanceof q.c) {
        }
        b.b(componentActivity, stringArrayExtra, i9);
    }
}
