package com.coui.component.responsiveui;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.b0;
import androidx.lifecycle.e;
import androidx.lifecycle.u;
import com.coui.component.responsiveui.status.FoldingState;
import com.coui.component.responsiveui.status.FoldingStateUtil;
import com.coui.component.responsiveui.status.WindowFeatureUtil;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import ka.f;
import ka.i;
import org.apache.commons.compress.archivers.d;

/* JADX INFO: loaded from: classes.dex */
public final class ResponsiveUIFeature implements IResponsiveUIFeature {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f4125c;
    public static final ConcurrentHashMap d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f4126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f4127b = new b0();

    public static final class Companion {
        public Companion(f fVar) {
        }

        public final FoldingState getFoldingState(Context context) {
            i.e(context, "context");
            return FoldingStateUtil.getFoldingState(context);
        }

        public final IResponsiveUIFeature getOrCreate(ComponentActivity componentActivity) {
            i.e(componentActivity, "activity");
            int iHashCode = componentActivity.hashCode();
            IResponsiveUIFeature iResponsiveUIFeature = (IResponsiveUIFeature) ResponsiveUIFeature.d.get(Integer.valueOf(iHashCode));
            if (iResponsiveUIFeature != null) {
                return iResponsiveUIFeature;
            }
            ResponsiveUIFeature responsiveUIFeature = new ResponsiveUIFeature(componentActivity, null);
            ResponsiveUIFeature.d.put(Integer.valueOf(iHashCode), responsiveUIFeature);
            return responsiveUIFeature;
        }

        public final boolean isSupportWindowFeature() {
            return WindowFeatureUtil.isSupportWindowFeature();
        }
    }

    static {
        ResponsiveUILog responsiveUILog = ResponsiveUILog.INSTANCE;
        f4125c = responsiveUILog.getLOG_DEBUG() || responsiveUILog.isLoggable("ResponsiveUIFeature", 3);
        d = new ConcurrentHashMap();
    }

    public ResponsiveUIFeature(ComponentActivity componentActivity, f fVar) {
        this.f4126a = new WeakReference(componentActivity);
        if (WindowFeatureUtil.isSupportWindowFeature()) {
            WindowFeatureUtil.INSTANCE.trackWindowFeature(componentActivity, new d(21, this));
        } else if (f4125c) {
            Log.w("ResponsiveUIFeature", "[init.isSupportWindowFeature] false");
        }
        componentActivity.d.a(new e() { // from class: com.coui.component.responsiveui.ResponsiveUIFeature.2
            @Override // androidx.lifecycle.e
            public /* bridge */ /* synthetic */ void onCreate(u uVar) {
                super.onCreate(uVar);
            }

            @Override // androidx.lifecycle.e
            public void onDestroy(u uVar) {
                i.e(uVar, "owner");
                Activity activity = (Activity) ResponsiveUIFeature.this.f4126a.get();
                if (activity != null) {
                    ResponsiveUIFeature.d.remove(Integer.valueOf(activity.hashCode()));
                }
            }

            @Override // androidx.lifecycle.e
            public /* bridge */ /* synthetic */ void onPause(u uVar) {
                super.onPause(uVar);
            }

            @Override // androidx.lifecycle.e
            public /* bridge */ /* synthetic */ void onResume(u uVar) {
                super.onResume(uVar);
            }

            @Override // androidx.lifecycle.e
            public /* bridge */ /* synthetic */ void onStart(u uVar) {
                super.onStart(uVar);
            }

            @Override // androidx.lifecycle.e
            public /* bridge */ /* synthetic */ void onStop(u uVar) {
                super.onStop(uVar);
            }
        });
    }

    public static final FoldingState getFoldingState(Context context) {
        return Companion.getFoldingState(context);
    }

    public static final IResponsiveUIFeature getOrCreate(ComponentActivity componentActivity) {
        return Companion.getOrCreate(componentActivity);
    }

    public static final boolean isSupportWindowFeature() {
        return Companion.isSupportWindowFeature();
    }

    @Override // com.coui.component.responsiveui.IResponsiveUIFeature
    public b0 getWindowFeatureLiveData() {
        return this.f4127b;
    }
}
