package com.oplus.seedling.sdk.callback;

import com.oplus.seedling.sdk.entity.UpkVersion;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IUpkVersionObserver {
    void onUpkVersionChanged(List<UpkVersion> list);
}
