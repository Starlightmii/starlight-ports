package com.oplus.systemui.plugins.shared.template.component.light;

import com.oplus.systemui.plugins.shared.template.component.model.PositionEnum;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[PositionEnum.values().length];
        try {
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = PositionEnum.b;
            iArr[1] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar2 = PositionEnum.b;
            iArr[3] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar3 = PositionEnum.b;
            iArr[2] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar4 = PositionEnum.b;
            iArr[4] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar5 = PositionEnum.b;
            iArr[6] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        a = iArr;
    }
}
