package com.heytap.nearx.visulization_assist;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public interface TrackListViewRadar {
    boolean canDiscern(View view);

    TrackItemInfo getItemInfoOf(View view);
}
