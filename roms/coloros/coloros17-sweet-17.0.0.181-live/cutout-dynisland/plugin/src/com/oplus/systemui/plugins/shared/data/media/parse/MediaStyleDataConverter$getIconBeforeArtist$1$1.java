package com.oplus.systemui.plugins.shared.data.media.parse;

import android.graphics.drawable.Icon;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class MediaStyleDataConverter$getIconBeforeArtist$1$1 extends FunctionReferenceImpl implements Function2<Icon, Icon, Boolean> {
    @Override // kotlin.jvm.functions.Function2
    public final Boolean invoke(Icon icon, Icon icon2) {
        return Boolean.valueOf(com.oplus.systemui.plugins.shared.utils.b.a(icon, icon2));
    }
}
