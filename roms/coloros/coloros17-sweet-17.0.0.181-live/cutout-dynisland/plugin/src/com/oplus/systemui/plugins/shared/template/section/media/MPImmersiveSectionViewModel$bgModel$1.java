package com.oplus.systemui.plugins.shared.template.section.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.oplus.systemui.plugins.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(c = "com.oplus.systemui.plugins.shared.template.section.media.MPImmersiveSectionViewModel$bgModel$1", f = "MPImmersiveSectionViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class MPImmersiveSectionViewModel$bgModel$1 extends SuspendLambda implements Function3<com.oplus.systemui.plugins.shared.data.media.model.t, com.oplus.systemui.plugins.shared.data.model.h, Continuation<? super com.oplus.systemui.plugins.shared.template.section.model.media.a>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ C0914q this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPImmersiveSectionViewModel$bgModel$1(C0914q c0914q, Continuation continuation) {
        super(3, continuation);
        this.this$0 = c0914q;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(com.oplus.systemui.plugins.shared.data.media.model.t tVar, com.oplus.systemui.plugins.shared.data.model.h hVar, Continuation<? super com.oplus.systemui.plugins.shared.template.section.model.media.a> continuation) {
        MPImmersiveSectionViewModel$bgModel$1 mPImmersiveSectionViewModel$bgModel$1 = new MPImmersiveSectionViewModel$bgModel$1(this.this$0, continuation);
        mPImmersiveSectionViewModel$bgModel$1.L$0 = tVar;
        mPImmersiveSectionViewModel$bgModel$1.L$1 = hVar;
        return mPImmersiveSectionViewModel$bgModel$1.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x009c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Drawable drawable;
        com.oplus.systemui.plugins.shared.data.media.model.y yVar;
        com.oplus.systemui.plugins.shared.data.media.model.A a;
        com.oplus.systemui.plugins.shared.data.media.model.b bVar;
        com.oplus.systemui.plugins.shared.data.media.model.y yVar2;
        com.oplus.systemui.plugins.shared.data.media.model.A a2;
        com.oplus.systemui.plugins.shared.data.media.model.b bVar2;
        com.oplus.systemui.plugins.shared.data.media.model.y yVar3;
        com.oplus.systemui.plugins.shared.data.media.model.A a3;
        Drawable drawable2;
        com.oplus.systemui.plugins.shared.data.media.model.A a4;
        com.oplus.systemui.plugins.shared.data.media.model.b bVar3;
        com.oplus.systemui.plugins.shared.data.media.model.A a5;
        com.oplus.systemui.plugins.shared.data.media.model.b bVar4;
        com.oplus.systemui.plugins.shared.data.media.model.A a6;
        com.oplus.systemui.plugins.shared.data.media.model.b bVar5;
        com.oplus.systemui.plugins.shared.data.media.model.A a7;
        com.oplus.systemui.plugins.shared.data.media.model.b bVar6;
        com.oplus.systemui.plugins.shared.data.media.model.A a8;
        com.oplus.systemui.plugins.shared.data.media.model.b bVar7;
        com.oplus.systemui.plugins.shared.data.media.model.A a9;
        com.oplus.systemui.plugins.shared.data.media.model.y yVar4;
        com.oplus.systemui.plugins.shared.data.media.model.A a10;
        com.oplus.systemui.plugins.shared.data.media.model.b bVar8;
        com.oplus.systemui.plugins.shared.data.media.model.y yVar5;
        com.oplus.systemui.plugins.shared.data.media.model.A a11;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.b.b(obj);
        com.oplus.systemui.plugins.shared.data.media.model.t tVar = (com.oplus.systemui.plugins.shared.data.media.model.t) this.L$0;
        com.oplus.systemui.plugins.shared.data.model.h config = (com.oplus.systemui.plugins.shared.data.model.h) this.L$1;
        int i = 0;
        boolean z2 = tVar != null ? tVar.s : false;
        Bitmap bitmap = (tVar == null || (yVar5 = tVar.d) == null || (a11 = yVar5.a) == null) ? null : a11.b;
        if (z2 && bitmap != null) {
            Context context = this.this$0.a;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(config, "config");
            if (!bitmap.isRecycled()) {
                float fMax = Math.max(bitmap.getWidth(), bitmap.getHeight());
                float fMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
                if (fMin < 1.0f) {
                    fMin = 1.0f;
                }
                if (fMax / fMin <= 1.35f) {
                    int i2 = config.D;
                    z = (i2 == 1 || i2 == 0) && (((Boolean) com.oplus.systemui.plugins.common.config.a.i.getValue()).booleanValue() || (com.oplus.systemui.plugins.common.config.a.c() && !config.C)) && config.n;
                }
            }
        }
        Bitmap bitmap2 = (tVar == null || (yVar4 = tVar.d) == null || (a10 = yVar4.a) == null || (bVar8 = a10.e) == null) ? null : bVar8.a;
        if (!z && z2 && config.n) {
            com.oplus.systemui.plugins.shared.data.media.model.y yVar6 = tVar.d;
            if (yVar6 == null || (a9 = yVar6.a) == null || (drawable2 = a9.a) == null) {
                drawable2 = this.this$0.a.getResources().getDrawable(R.drawable.ic_default_album_art);
            }
            Drawable drawable3 = drawable2;
            Intrinsics.checkNotNull(drawable3);
            com.oplus.systemui.plugins.shared.data.media.model.y yVar7 = tVar.d;
            int i3 = (yVar7 == null || (a8 = yVar7.a) == null || (bVar7 = a8.e) == null) ? 0 : bVar7.b.a;
            int i4 = (yVar7 == null || (a7 = yVar7.a) == null || (bVar6 = a7.e) == null) ? 0 : bVar6.b.d;
            int i5 = (yVar7 == null || (a6 = yVar7.a) == null || (bVar5 = a6.e) == null) ? 0 : bVar5.b.g;
            int i6 = (yVar7 == null || (a5 = yVar7.a) == null || (bVar4 = a5.e) == null) ? 0 : bVar4.b.g;
            if (yVar7 != null && (a4 = yVar7.a) != null && (bVar3 = a4.e) != null) {
                i = bVar3.b.f;
            }
            return new com.oplus.systemui.plugins.shared.template.section.model.media.c(drawable3, i3, i4, i5, i6, i);
        }
        if (config.n && z2 && bitmap2 != null) {
            Drawable drawable4 = tVar.d.a.a;
            if (drawable4 == null) {
                drawable4 = this.this$0.a.getResources().getDrawable(R.drawable.ic_default_album_art);
            }
            Intrinsics.checkNotNull(drawable4);
            return new com.oplus.systemui.plugins.shared.template.section.model.media.b(drawable4, bitmap2, tVar.d.a.e.b.c);
        }
        if (tVar == null || (yVar3 = tVar.d) == null || (a3 = yVar3.a) == null || (drawable = a3.a) == null) {
            drawable = this.this$0.a.getResources().getDrawable(R.drawable.ic_default_album_art);
        }
        Intrinsics.checkNotNull(drawable);
        int i7 = (tVar == null || (yVar2 = tVar.d) == null || (a2 = yVar2.a) == null || (bVar2 = a2.e) == null) ? 0 : bVar2.b.b;
        if (tVar != null && (yVar = tVar.d) != null && (a = yVar.a) != null && (bVar = a.e) != null) {
            i = bVar.b.c;
        }
        return new com.oplus.systemui.plugins.shared.template.section.model.media.d(drawable, i7, i, this.this$0.a.getResources().getColor(R.color.media_style_gradient_bitmap_overlap_color, null));
    }
}
