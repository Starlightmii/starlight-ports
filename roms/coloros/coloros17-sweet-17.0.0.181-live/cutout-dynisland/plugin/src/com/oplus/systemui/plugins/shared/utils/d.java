package com.oplus.systemui.plugins.shared.utils;

import com.oplus.systemui.plugins.r8.fr;
import com.oplus.systemui.plugins.shared.data.media.model.r;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return fr.j(Long.valueOf(((r) obj).a), Long.valueOf(((r) obj2).a));
    }
}
