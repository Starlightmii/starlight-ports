package com.heytap.nearx.tangramconfig.datasource;

import com.heytap.nearx.tangramconfig.datasource.task.PluginFileHandlerCloudTask;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements FileFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7125a;

    public /* synthetic */ c(int i9) {
        this.f7125a = i9;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.f7125a) {
            case 0:
                return DirConfig.validateLocalConfigs$lambda$14(file);
            case 1:
                return DirConfig.validateLocalConfigs$lambda$9(file);
            default:
                return PluginFileHandlerCloudTask.convertTapManifest$lambda$2(file);
        }
    }
}
