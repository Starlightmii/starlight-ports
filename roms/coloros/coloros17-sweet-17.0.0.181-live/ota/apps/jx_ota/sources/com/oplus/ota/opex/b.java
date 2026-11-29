package com.oplus.ota.opex;

import android.content.pm.PackageManager;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.l0;
import com.coui.component.responsiveui.ResponsiveUIFeature;
import com.coui.component.responsiveui.status.WindowFeature;
import com.oplus.settingstilelib.application.SwitchesProvider;
import com.oplus.thirdkit.sdk.util.AppListUtils;
import hd.r;
import java.util.LinkedHashMap;
import java.util.function.Consumer;
import kotlin.jvm.internal.j;
import org.apache.commons.io.filefilter.AndFileFilter;
import org.apache.commons.io.filefilter.OrFileFilter;
import org.apache.commons.lang3.CharSet;
import org.apache.commons.lang3.text.StrBuilder;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8048b;

    public /* synthetic */ b(Object obj, int i9) {
        this.f8047a = i9;
        this.f8048b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.f8048b;
        switch (this.f8047a) {
            case 0:
                sf.b tmp0 = (sf.b) obj2;
                j.g(tmp0, "$tmp0");
                tmp0.invoke(obj);
                return;
            case 1:
                WindowFeature windowFeature = (WindowFeature) obj;
                ResponsiveUIFeature.Companion companion = ResponsiveUIFeature.Companion;
                ResponsiveUIFeature this$0 = (ResponsiveUIFeature) obj2;
                j.g(this$0, "this$0");
                j.g(windowFeature, "windowFeature");
                l0 l0Var = this$0.f4854b;
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    l0Var.setValue(windowFeature);
                    return;
                } else {
                    l0Var.postValue(windowFeature);
                    return;
                }
            case 2:
                ((CharSet) obj2).add((String) obj);
                return;
            case 3:
                ((StrBuilder) obj2).append(obj);
                return;
            case 4:
                ((AndFileFilter) obj2).addFileFilter((sg.e) obj);
                return;
            case 5:
                ((OrFileFilter) obj2).addFileFilter((sg.e) obj);
                return;
            case 6:
                r rVar = (r) obj;
                int i9 = SwitchesProvider.d;
                SwitchesProvider switchesProvider = (SwitchesProvider) obj2;
                switchesProvider.getClass();
                rVar.getClass();
                if (TextUtils.isEmpty("key_enhanced_service")) {
                    throw new NullPointerException("Switch key cannot be null: ".concat(rVar.getClass().getSimpleName()));
                }
                LinkedHashMap linkedHashMap = switchesProvider.f8352b;
                if (linkedHashMap.containsKey("key_enhanced_service")) {
                    throw new IllegalArgumentException("Switch key key_enhanced_service is duplicated by: ".concat(rVar.getClass().getSimpleName()));
                }
                rVar.f9691a = switchesProvider.f8351a;
                linkedHashMap.put("key_enhanced_service", rVar);
                switchesProvider.c.add(rVar.a());
                return;
            default:
                AppListUtils.lambda$loadAppsInfo$0((PackageManager) obj2, (String) obj);
                return;
        }
    }
}
