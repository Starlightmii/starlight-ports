package org.apache.commons.compress.harmony.pack200;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MetadataBandGroup f7674b;

    public /* synthetic */ l(MetadataBandGroup metadataBandGroup, int i7) {
        this.f7673a = i7;
        this.f7674b = metadataBandGroup;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i7 = this.f7673a;
        MetadataBandGroup metadataBandGroup = this.f7674b;
        String str = (String) obj;
        switch (i7) {
            case 0:
                metadataBandGroup.lambda$addAnnotation$0(str);
                break;
            case 1:
                metadataBandGroup.lambda$addAnnotation$1(str);
                break;
            case 2:
                metadataBandGroup.lambda$addAnnotation$2(str);
                break;
            case 3:
                metadataBandGroup.lambda$addParameterAnnotation$3(str);
                break;
            case 4:
                metadataBandGroup.lambda$addParameterAnnotation$4(str);
                break;
            case 5:
                metadataBandGroup.lambda$addParameterAnnotation$5(str);
                break;
            default:
                metadataBandGroup.lambda$addParameterAnnotation$6(str);
                break;
        }
    }
}
