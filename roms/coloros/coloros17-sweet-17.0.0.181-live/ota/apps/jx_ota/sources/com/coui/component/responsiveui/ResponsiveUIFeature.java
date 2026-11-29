package com.coui.component.responsiveui;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.lifecycle.g;
import androidx.lifecycle.l0;
import androidx.lifecycle.y;
import androidx.view.ComponentActivity;
import com.coui.component.responsiveui.status.FoldingState;
import com.coui.component.responsiveui.status.FoldingStateUtil;
import com.coui.component.responsiveui.status.WindowFeatureUtil;
import com.oplus.ota.opex.b;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/coui/component/responsiveui/ResponsiveUIFeature;", "Lcom/coui/component/responsiveui/IResponsiveUIFeature;", "Landroidx/lifecycle/l0;", "Lcom/coui/component/responsiveui/status/WindowFeature;", "getWindowFeatureLiveData", "()Landroidx/lifecycle/l0;", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ResponsiveUIFeature implements IResponsiveUIFeature {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final boolean c;
    public static final ConcurrentHashMap d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f4853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l0 f4854b = new l0();

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\f0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/coui/component/responsiveui/ResponsiveUIFeature$Companion;", "", "Landroid/content/Context;", "context", "Lcom/coui/component/responsiveui/status/FoldingState;", "getFoldingState", "(Landroid/content/Context;)Lcom/coui/component/responsiveui/status/FoldingState;", "", "isSupportWindowFeature", "()Z", "Landroidx/activity/ComponentActivity;", "activity", "Lcom/coui/component/responsiveui/IResponsiveUIFeature;", "getOrCreate", "(Landroidx/activity/ComponentActivity;)Lcom/coui/component/responsiveui/IResponsiveUIFeature;", "DEBUG", "Z", "", "TAG", "Ljava/lang/String;", "Ljava/util/concurrent/ConcurrentHashMap;", "", "featureMap", "Ljava/util/concurrent/ConcurrentHashMap;", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(f fVar) {
        }

        public final FoldingState getFoldingState(Context context) {
            j.g(context, "context");
            return FoldingStateUtil.getFoldingState(context);
        }

        public final IResponsiveUIFeature getOrCreate(ComponentActivity activity) {
            j.g(activity, "activity");
            int iHashCode = activity.hashCode();
            IResponsiveUIFeature iResponsiveUIFeature = (IResponsiveUIFeature) ResponsiveUIFeature.d.get(Integer.valueOf(iHashCode));
            if (iResponsiveUIFeature != null) {
                return iResponsiveUIFeature;
            }
            ResponsiveUIFeature responsiveUIFeature = new ResponsiveUIFeature(activity, null);
            ResponsiveUIFeature.d.put(Integer.valueOf(iHashCode), responsiveUIFeature);
            return responsiveUIFeature;
        }

        public final boolean isSupportWindowFeature() {
            return WindowFeatureUtil.isSupportWindowFeature();
        }
    }

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        c = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("ResponsiveUIFeature", 3);
        d = new ConcurrentHashMap();
    }

    public ResponsiveUIFeature(ComponentActivity componentActivity, f fVar) {
        this.f4853a = new WeakReference(componentActivity);
        if (WindowFeatureUtil.isSupportWindowFeature()) {
            WindowFeatureUtil.INSTANCE.trackWindowFeature(componentActivity, new b(this, 1));
        } else if (c) {
            Log.w("ResponsiveUIFeature", "[init.isSupportWindowFeature] false");
        }
        componentActivity.d.a(new g() { // from class: com.coui.component.responsiveui.ResponsiveUIFeature.2
            @Override // androidx.lifecycle.g
            public /* bridge */ /* synthetic */ void onCreate(y yVar) {
            }

            @Override // androidx.lifecycle.g
            public void onDestroy(y owner) {
                j.g(owner, "owner");
                Activity activity = (Activity) ResponsiveUIFeature.this.f4853a.get();
                if (activity != null) {
                    ResponsiveUIFeature.d.remove(Integer.valueOf(activity.hashCode()));
                }
            }

            @Override // androidx.lifecycle.g
            public /* bridge */ /* synthetic */ void onPause(y yVar) {
            }

            @Override // androidx.lifecycle.g
            public /* bridge */ /* synthetic */ void onResume(y yVar) {
            }

            @Override // androidx.lifecycle.g
            public /* bridge */ /* synthetic */ void onStart(y yVar) {
            }

            @Override // androidx.lifecycle.g
            public /* bridge */ /* synthetic */ void onStop(y yVar) {
            }
        });
    }

    public static final FoldingState getFoldingState(Context context) {
        return INSTANCE.getFoldingState(context);
    }

    public static final IResponsiveUIFeature getOrCreate(ComponentActivity componentActivity) {
        return INSTANCE.getOrCreate(componentActivity);
    }

    public static final boolean isSupportWindowFeature() {
        return INSTANCE.isSupportWindowFeature();
    }

    @Override // com.coui.component.responsiveui.IResponsiveUIFeature
    /* JADX INFO: renamed from: getWindowFeatureLiveData, reason: from getter */
    public l0 getF4854b() {
        return this.f4854b;
    }
}
