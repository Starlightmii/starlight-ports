package com.google.android.setupcompat.internal;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import com.google.android.setupcompat.logging.MetricKey;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class LifecycleFragment extends Fragment {
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MetricKey f5928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f5929b;
    public long c = 0;

    public LifecycleFragment() {
        setRetainInstance(true);
    }

    @Override // android.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        this.f5928a = MetricKey.a("ScreenDuration", getActivity().getClass().getSimpleName());
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        Activity activity = getActivity();
        MetricKey metricKey = this.f5928a;
        long millis = TimeUnit.NANOSECONDS.toMillis(this.c);
        re.c.h(activity, "Context cannot be null.");
        re.c.h(metricKey, "Timer name cannot be null.");
        re.c.g("Duration cannot be negative.", millis >= 0);
        Bundle bundle = new Bundle();
        bundle.putParcelable("MetricKey", metricKey);
        bundle.putLong("timeMillis", millis);
        c.a(activity).b(2, bundle);
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        this.c = (System.nanoTime() - this.f5929b) + this.c;
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f5929b = System.nanoTime();
    }
}
