package com.oplus.systemui.plugins.shared.data.parse;

import com.oplus.systemui.plugins.shared.template.component.model.DividerType;
import com.oplus.systemui.plugins.shared.template.component.model.LabelType;
import com.oplus.systemui.plugins.shared.template.component.model.SizeType;
import com.oplus.systemui.plugins.shared.template.component.model.SpanTypes;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class e {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[DividerType.values().length];
        try {
            iArr[5] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            DividerType dividerType = DividerType.b;
            iArr[4] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[SpanTypes.values().length];
        try {
            iArr2[0] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            SpanTypes spanTypes = SpanTypes.b;
            iArr2[1] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr3 = new int[SizeType.values().length];
        try {
            iArr3[0] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            SizeType sizeType = SizeType.b;
            iArr3[1] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            SizeType sizeType2 = SizeType.b;
            iArr3[2] = 3;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            SizeType sizeType3 = SizeType.b;
            iArr3[3] = 4;
        } catch (NoSuchFieldError unused8) {
        }
        int[] iArr4 = new int[LiveAreaType.values().length];
        try {
            iArr4[0] = 1;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            LiveAreaType liveAreaType = LiveAreaType.b;
            iArr4[1] = 2;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            LiveAreaType liveAreaType2 = LiveAreaType.b;
            iArr4[5] = 3;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            LiveAreaType liveAreaType3 = LiveAreaType.b;
            iArr4[3] = 4;
        } catch (NoSuchFieldError unused12) {
        }
        int[] iArr5 = new int[LabelType.values().length];
        try {
            iArr5[1] = 1;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            LabelType labelType = LabelType.b;
            iArr5[5] = 2;
        } catch (NoSuchFieldError unused14) {
        }
        a = iArr5;
    }
}
