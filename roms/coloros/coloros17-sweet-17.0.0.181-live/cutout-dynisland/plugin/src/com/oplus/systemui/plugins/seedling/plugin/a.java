package com.oplus.systemui.plugins.seedling.plugin;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int b;
    public final /* synthetic */ SeedlingPluginService c;

    public /* synthetic */ a(SeedlingPluginService seedlingPluginService, int i) {
        this.b = i;
        this.c = seedlingPluginService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        SeedlingPluginService seedlingPluginService = this.c;
        switch (i) {
            case 0:
                SeedlingPluginService.onDestroy$lambda$8$lambda$7(seedlingPluginService);
                break;
            case 1:
                SeedlingPluginService.onDestroy$lambda$6(seedlingPluginService);
                break;
            default:
                seedlingPluginService.initServiceConfig();
                break;
        }
    }
}
