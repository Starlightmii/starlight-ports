package com.oplus.systemui.plugins.r8;

import com.oplus.pantanal.plugin.PluginFileUtils;
import com.oplus.utrace.hlog.upload.HLogFileHelper;
import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.li, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0349li implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ C0349li(Function2 function2, int i) {
        this.a = i;
        this.b = function2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return PluginFileUtils.choiceMaxVersion$lambda$0(this.b, obj, obj2);
            case 1:
                return HLogFileHelper.getLogFiles$lambda$14(this.b, obj, obj2);
            default:
                return ((Number) ((R6) this.b).invoke(obj, obj2)).intValue();
        }
    }
}
