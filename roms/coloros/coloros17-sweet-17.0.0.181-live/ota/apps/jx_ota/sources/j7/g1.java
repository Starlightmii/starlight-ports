package j7;

import com.google.crypto.tink.proto.EcPointFormat;
import com.google.crypto.tink.proto.EcdsaSignatureEncoding;
import com.google.crypto.tink.proto.EllipticCurveType;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.proto.KeyData$KeyMaterialType;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.OutputPrefixType;

/* JADX INFO: loaded from: classes.dex */
public final class g1 implements com.google.crypto.tink.shaded.protobuf.j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g1 f10364b = new g1(0);
    public static final g1 c = new g1(1);
    public static final g1 d = new g1(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g1 f10365e = new g1(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g1 f10366f = new g1(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g1 f10367g = new g1(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g1 f10368h = new g1(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10369a;

    public /* synthetic */ g1(int i9) {
        this.f10369a = i9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.j0
    public final boolean a(int i9) {
        switch (this.f10369a) {
            case 0:
                return EcPointFormat.forNumber(i9) != null;
            case 1:
                return EcdsaSignatureEncoding.forNumber(i9) != null;
            case 2:
                return EllipticCurveType.forNumber(i9) != null;
            case 3:
                return HashType.forNumber(i9) != null;
            case 4:
                return KeyData$KeyMaterialType.forNumber(i9) != null;
            case 5:
                return KeyStatusType.forNumber(i9) != null;
            default:
                return OutputPrefixType.forNumber(i9) != null;
        }
    }
}
