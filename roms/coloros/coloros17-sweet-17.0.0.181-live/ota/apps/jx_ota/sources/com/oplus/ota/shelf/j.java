package com.oplus.ota.shelf;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import android.util.IconDrawableFactory;
import com.oplus.thirdkit.sdk.util.AppListUtils;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8149b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j(int i9, Object obj, Object obj2) {
        this.f8148a = i9;
        this.f8149b = obj;
        this.c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i9;
        switch (this.f8148a) {
            case 0:
                ShelfInfo shelfInfo = (ShelfInfo) obj;
                int i10 = 0;
                while (true) {
                    ArrayList arrayList = (ArrayList) this.f8149b;
                    if (i10 < arrayList.size()) {
                        if (shelfInfo.c.equals(((RUSShelfInfo) arrayList.get(i10)).f8118a)) {
                            if (TextUtils.isEmpty(((RUSShelfInfo) arrayList.get(i10)).f8120e)) {
                                i9 = 0;
                            } else {
                                try {
                                    i9 = Integer.parseInt(((RUSShelfInfo) arrayList.get(i10)).f8120e);
                                } catch (NumberFormatException unused) {
                                    n8.l.d("SotaRusUpdateManager", "parseInt error" + ((RUSShelfInfo) arrayList.get(i10)).f8120e);
                                    i9 = 0;
                                }
                            }
                            if (shelfInfo.f8132b > i9) {
                                shelfInfo.f8132b = i9;
                                ((ArrayList) this.c).add(shelfInfo);
                                break;
                            }
                            break;
                        }
                        i10++;
                    }
                    break;
                }
                break;
            default:
                AppListUtils.lambda$loadAppsInfo$1((Context) this.f8149b, (IconDrawableFactory) this.c, (ApplicationInfo) obj);
                break;
        }
    }
}
