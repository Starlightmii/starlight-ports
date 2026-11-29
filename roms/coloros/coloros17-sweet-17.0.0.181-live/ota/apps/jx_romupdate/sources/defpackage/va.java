package defpackage;

import java.util.function.Consumer;
import org.apache.commons.compress.harmony.pack200.MetadataBandGroup;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class va implements Consumer {
    public final /* synthetic */ int a;
    public /* synthetic */ MetadataBandGroup b;

    public /* synthetic */ va(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        MetadataBandGroup metadataBandGroup = this.b;
        String str = (String) obj;
        switch (i) {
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
