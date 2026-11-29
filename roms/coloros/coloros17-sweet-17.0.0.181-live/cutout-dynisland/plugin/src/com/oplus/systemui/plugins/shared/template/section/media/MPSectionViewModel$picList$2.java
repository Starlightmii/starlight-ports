package com.oplus.systemui.plugins.shared.template.section.media;

import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class MPSectionViewModel$picList$2 extends FunctionReferenceImpl implements Function2<List<? extends com.oplus.systemui.plugins.shared.data.media.model.o>, List<? extends com.oplus.systemui.plugins.shared.data.media.model.o>, Boolean> {
    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(List<? extends com.oplus.systemui.plugins.shared.data.media.model.o> list, List<? extends com.oplus.systemui.plugins.shared.data.media.model.o> list2) {
        List<? extends com.oplus.systemui.plugins.shared.data.media.model.o> list3 = list;
        List<? extends com.oplus.systemui.plugins.shared.data.media.model.o> list4 = list2;
        ((com.oplus.systemui.plugins.shared.data.media.model.n) this.receiver).getClass();
        boolean z = true;
        if (list3 != list4) {
            if (list3 == null || list4 == null || list3.size() != list4.size()) {
                z = false;
                break;
            }
            int size = list3.size();
            for (int i = 0; i < size; i++) {
                if (list3.get(i).hashCode() != list4.get(i).hashCode()) {
                    z = false;
                    break;
                }
            }
        }
        return Boolean.valueOf(z);
    }
}
