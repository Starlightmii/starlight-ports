package com.oplus.systemui.plugins.r8;

import android.util.FloatProperty;

/* JADX INFO: loaded from: classes.dex */
public final class X3 extends Na {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X3(String str, FloatProperty floatProperty) {
        super(str);
        this.b = floatProperty;
    }

    @Override // com.oplus.systemui.plugins.r8.Na
    public final float getValue(Object obj) {
        switch (this.a) {
            case 0:
                return ((Pa) this.b).a;
            default:
                return ((Float) ((FloatProperty) this.b).get(obj)).floatValue();
        }
    }

    @Override // com.oplus.systemui.plugins.r8.Na
    public final void setValue(Object obj, float f) {
        switch (this.a) {
            case 0:
                ((Pa) this.b).a = f;
                break;
            default:
                ((FloatProperty) this.b).setValue(obj, f);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X3(Pa pa) {
        super("FloatValueHolder");
        this.b = pa;
    }
}
