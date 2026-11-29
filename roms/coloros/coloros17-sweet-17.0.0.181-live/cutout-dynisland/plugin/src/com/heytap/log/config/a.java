package com.heytap.log.config;

import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.heytap.log.Logger;
import com.heytap.log.Settings;
import com.heytap.log.dto.TraceConfigDto;
import com.heytap.log.util.f;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.m;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.engine.taskengine.ActionStatus;
import com.oplus.systemui.plugins.seedling.engine.taskengine.e;
import com.oplus.systemui.plugins.seedling.engine.taskengine.h;
import com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b;
import com.oplus.systemui.plugins.shared.template.section.model.media.d;
import com.oplus.utrace.lib.SdkConfigData;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements InterfaceC0884b {
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public static String m(Settings settings, TraceConfigDto traceConfigDto) {
        if (TextUtils.isEmpty(traceConfigDto.i())) {
            return settings.b;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(settings.b);
        return com.heytap.log.a.j(sb, File.separator, "kws");
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void b() {
        o.d("Template", "ModeArtColorRenderer", "[onExit]", null, 8);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void c(ViewGroup host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.b = host;
        if (Intrinsics.areEqual(o().getParent(), host)) {
            return;
        }
        host.addView(o());
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public View d() {
        return o();
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void dispose() {
        ViewGroup viewGroup = (ViewGroup) this.b;
        if (viewGroup != null) {
            viewGroup.removeView(o());
        }
        this.b = null;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public List e() {
        return (List) this.d;
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void f(boolean z) {
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void g() {
        o.d("Template", "ModeArtColorRenderer", "[onEnter]", null, 8);
    }

    @Override // com.oplus.systemui.plugins.shared.template.section.media.InterfaceC0884b
    public void h(com.oplus.systemui.plugins.shared.template.section.model.media.a aVar, boolean z) {
        d model = (d) aVar;
        Intrinsics.checkNotNullParameter(model, "model");
        o().setBackground(new ColorDrawable(model.b));
        o().setForeground(new ColorDrawable(model.d));
        o.d("Template", "ModeArtColorRenderer", "render " + model, null, 8);
    }

    public void i() {
        long j;
        Logger logger = (Logger) this.d;
        try {
            Settings settings = logger.k;
            if (settings == null) {
                return;
            }
            String str = settings.b;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    int length = fileArrListFiles.length;
                    int i = 0;
                    while (i < length) {
                        File file2 = fileArrListFiles[i];
                        try {
                            if (file2.exists() && !file2.isDirectory() && file2.getName().contains(".zip")) {
                                long jLastModified = file2.lastModified();
                                long j2 = jCurrentTimeMillis - jLastModified;
                                if (j2 < SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND) {
                                    StringBuilder sb = new StringBuilder();
                                    j = jCurrentTimeMillis;
                                    try {
                                        sb.append("clearKitHistoryZipFiles skip recent file: ");
                                        sb.append(file2.getName());
                                        sb.append(", lastModified: ");
                                        sb.append(jLastModified);
                                        sb.append(", timeSinceModified: ");
                                        sb.append(j2);
                                        sb.append("ms");
                                        logger.c("DynMgr", sb.toString());
                                    } catch (Exception e) {
                                        e = e;
                                        logger.c("DynMgr", "clearKitHistoryZipFiles error: " + e.getMessage());
                                    }
                                } else {
                                    j = jCurrentTimeMillis;
                                    logger.c("DynMgr", "clearKitHistoryZipFiles com : " + file2.getName());
                                    logger.c("DynMgr", "clearKitHistoryZipFiles com : " + file2.getPath());
                                    if (!file2.delete()) {
                                        logger.c("DynMgr", "clearKitHistoryZipFiles delete failed: " + file2.getName());
                                    }
                                }
                            } else {
                                j = jCurrentTimeMillis;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            j = jCurrentTimeMillis;
                        }
                        i++;
                        jCurrentTimeMillis = j;
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                String str2 = File.separator;
                sb2.append(str2);
                sb2.append("kws");
                l(sb2.toString());
                l(str + str2 + ".zip");
            }
        } catch (Exception e3) {
            logger.c("DynMgr", "clearKitHistoryZipFiles exception: " + e3.getMessage());
        }
    }

    public void j(int i) {
        TraceConfigDto traceConfigDto = new TraceConfigDto();
        traceConfigDto.E(3);
        traceConfigDto.x(i);
        this.b = traceConfigDto;
        Logger logger = (Logger) this.d;
        b bVar = logger.m;
        if (bVar != null) {
            if (((TraceConfigDto) this.c) != null) {
                bVar.e();
            } else {
                new TraceConfigDto().L(-1L);
                logger.m.e();
            }
        }
        if (((TraceConfigDto) this.c) == null) {
            this.c = (TraceConfigDto) this.b;
        }
    }

    public com.oplus.systemui.plugins.seedling.engine.taskengine.o k(final EntryType entryType, n nVar, int i) {
        m mVar = nVar.a;
        com.oplus.systemui.plugins.seedling.engine.taskengine.o oVar = new com.oplus.systemui.plugins.seedling.engine.taskengine.o("Task " + mVar.getSourceType() + " -> " + entryType + ": " + mVar.getKey());
        oVar.t(new com.oplus.systemui.plugins.seedling.data.schedule.d(oVar, this, nVar, com.heytap.log.a.B("ViewBuildAction ", mVar.getKey())));
        oVar.h(new e() { // from class: com.oplus.systemui.plugins.seedling.data.schedule.b
            @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.e
            public final void b(h action, ActionStatus source, ActionStatus target) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(target, "target");
                com.oplus.systemui.plugins.common.util.n.a(new c(action, source, target, this.b, entryType, 0));
            }
        });
        oVar.u = i;
        oVar.t = (com.heytap.log.collect.auto.d) this.c;
        n(entryType).put(nVar, oVar);
        o.d("Origin", "ViewBuildTaskScheduler", "create task: " + oVar.i + " P" + oVar.u, null, 8);
        return oVar;
    }

    public void l(String str) {
        File[] fileArrListFiles;
        Logger logger = (Logger) this.d;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (File file2 : fileArrListFiles) {
                try {
                    if (file2.exists() && file2.isFile() && file2.getName().toLowerCase().endsWith(".zip")) {
                        long jLastModified = file2.lastModified();
                        long j = jCurrentTimeMillis - jLastModified;
                        if (j < SdkConfigData.TraceCacheMetrics.DEFAULT_DB_DELAY_SEND) {
                            logger.c("DynMgr", "deleteDirZips skip recent file: " + file2.getName() + ", lastModified: " + jLastModified + ", timeSinceModified: " + j + "ms");
                        } else if (!file2.delete()) {
                            logger.c("DynMgr", "deleteDirZips delete failed: " + file2.getName());
                        }
                    }
                } catch (Exception e) {
                    logger.c("DynMgr", "deleteDirZips error: " + e.getMessage());
                }
            }
        }
    }

    public Map n(EntryType entryType) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
        Object linkedHashMap2 = linkedHashMap.get(entryType);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            linkedHashMap.put(entryType, linkedHashMap2);
        }
        return (Map) linkedHashMap2;
    }

    public View o() {
        return (View) ((InterfaceC0206ge) this.c).getValue();
    }

    public void p(n nVar) {
        com.oplus.systemui.plugins.seedling.engine.taskengine.o oVar = (com.oplus.systemui.plugins.seedling.engine.taskengine.o) n(nVar.a.k()).get(nVar);
        if (oVar != null) {
            oVar.p(nVar);
        }
    }

    public void q(TraceConfigDto traceConfigDto) {
        if (traceConfigDto == null || !traceConfigDto.t()) {
            this.c = (TraceConfigDto) this.b;
            return;
        }
        Logger logger = (Logger) this.d;
        if (logger == null || logger.k.k.equalsIgnoreCase(traceConfigDto.b())) {
            TraceConfigDto traceConfigDto2 = (TraceConfigDto) this.c;
            String str = (String) this.a;
            if (traceConfigDto2 == null) {
                this.c = traceConfigDto;
                f.a().a.edit().putInt(str, ((TraceConfigDto) this.c).q()).apply();
                return;
            }
            if (traceConfigDto2.r() == traceConfigDto.r()) {
                return;
            }
            this.c = traceConfigDto;
            f.a().a.edit().putInt(str, ((TraceConfigDto) this.c).q()).apply();
            logger.c("DynMgr", "setConfigDto 新的 mConfigDto 开始生效 traceId : " + ((TraceConfigDto) this.c).r());
        }
    }
}
