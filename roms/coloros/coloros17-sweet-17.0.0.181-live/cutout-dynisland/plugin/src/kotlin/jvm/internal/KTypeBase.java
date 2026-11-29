package kotlin.jvm.internal;

import com.oplus.systemui.plugins.r8.InterfaceC0707yd;
import com.oplus.systemui.plugins.r8.Qd;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface KTypeBase extends Qd {
    @Override // com.oplus.systemui.plugins.r8.InterfaceC0623vd
    /* synthetic */ List getAnnotations();

    @Override // com.oplus.systemui.plugins.r8.Qd
    /* synthetic */ List getArguments();

    @Override // com.oplus.systemui.plugins.r8.Qd
    /* synthetic */ InterfaceC0707yd getClassifier();

    Type getJavaType();

    /* synthetic */ boolean isMarkedNullable();
}
