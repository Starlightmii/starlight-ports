package com.airbnb.lottie;

import android.content.Context;
import com.oplus.anim.EffectiveAnimationView;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.function.Function;
import org.apache.commons.compress.archivers.zip.ParallelScatterZipCreator;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntryRequest;
import org.apache.commons.compress.archivers.zip.ZipArchiveEntryRequestSupplier;
import org.apache.commons.lang3.concurrent.Computable;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2792c;

    public /* synthetic */ d(int i7, Object obj, Object obj2) {
        this.f2790a = i7;
        this.f2792c = obj;
        this.f2791b = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object obj = this.f2791b;
        Object obj2 = this.f2792c;
        switch (this.f2790a) {
            case 0:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj2;
                String str = (String) obj;
                if (!lottieAnimationView.f2748m) {
                    return o.b(lottieAnimationView.getContext(), str, null);
                }
                Context context = lottieAnimationView.getContext();
                HashMap map = o.f2839a;
                return o.b(context, str, "asset_" + str);
            case 1:
                EffectiveAnimationView effectiveAnimationView = (EffectiveAnimationView) obj2;
                String str2 = (String) obj;
                if (!effectiveAnimationView.f5121o) {
                    return com.oplus.anim.t.b(effectiveAnimationView.getContext(), str2, null);
                }
                Context context2 = effectiveAnimationView.getContext();
                HashMap map2 = com.oplus.anim.t.f5229a;
                return com.oplus.anim.t.b(context2, str2, "asset_" + str2);
            case 2:
                return ((ParallelScatterZipCreator) obj2).lambda$createCallable$1((ZipArchiveEntryRequestSupplier) obj);
            case 3:
                return ((ParallelScatterZipCreator) obj2).lambda$submit$2((Callable) obj);
            case 4:
                return ((ParallelScatterZipCreator) obj2).lambda$createCallable$0((ZipArchiveEntryRequest) obj);
            case 5:
                return ((Computable) obj2).compute(obj);
            default:
                return ((Function) obj2).apply(obj);
        }
    }
}
