package com.pantanal.server.content.domail;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface ISeedlingService {
    boolean disableSubDomain(String str);

    FluidCloudInfo queryFluidCloud(Context context, String str);

    List<FluidCloudInfo> queryFluidClouds(Context context, List<String> list);

    SeedlingServiceInfo queryServiceInfo(String str);

    long updateFluidCloud(String str, Integer num, Integer num2);
}
