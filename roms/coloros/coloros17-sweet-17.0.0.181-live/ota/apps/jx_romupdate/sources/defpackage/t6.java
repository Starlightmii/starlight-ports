package defpackage;

import com.heytap.msp.push.mode.ErrorCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.function.Supplier;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.zip.AsiExtraField;
import org.apache.commons.compress.archivers.zip.JarMarker;
import org.apache.commons.compress.archivers.zip.ResourceAlignmentExtraField;
import org.apache.commons.compress.archivers.zip.UnicodeCommentExtraField;
import org.apache.commons.compress.archivers.zip.UnicodePathExtraField;
import org.apache.commons.compress.archivers.zip.X000A_NTFS;
import org.apache.commons.compress.archivers.zip.X0014_X509Certificates;
import org.apache.commons.compress.archivers.zip.X0015_CertificateIdForFile;
import org.apache.commons.compress.archivers.zip.X0016_CertificateIdForCentralDirectory;
import org.apache.commons.compress.archivers.zip.X0017_StrongEncryptionHeader;
import org.apache.commons.compress.archivers.zip.X0019_EncryptionRecipientCertificateList;
import org.apache.commons.compress.archivers.zip.X5455_ExtendedTimestamp;
import org.apache.commons.compress.archivers.zip.X7875_NewUnix;
import org.apache.commons.compress.archivers.zip.Zip64ExtendedInformationExtraField;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t6 implements Supplier {
    public final /* synthetic */ int a;

    public /* synthetic */ t6(int i) {
        this.a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.a) {
            case 0:
                return new AsiExtraField();
            case 1:
                return new Zip64ExtendedInformationExtraField();
            case 2:
                return new X000A_NTFS();
            case 3:
                return new X0014_X509Certificates();
            case 4:
                return new X0015_CertificateIdForFile();
            case 5:
                return new X0016_CertificateIdForCentralDirectory();
            case 6:
                return new X0017_StrongEncryptionHeader();
            case 7:
                return new X0019_EncryptionRecipientCertificateList();
            case 8:
                return new ResourceAlignmentExtraField();
            case 9:
                return new X5455_ExtendedTimestamp();
            case 10:
                return new X7875_NewUnix();
            case 11:
                return new JarMarker();
            case 12:
                return new UnicodePathExtraField();
            case ErrorCode.APP_CALL_LIMITED /* 13 */:
                return new UnicodeCommentExtraField();
            case ErrorCode.INVALID_APP_KEY /* 14 */:
                byte[] bArr = c8.c;
                Arrays.fill(bArr, (byte) 0);
                return bArr;
            case ErrorCode.MISSING_APP_KEY /* 15 */:
                return new byte[CpioConstants.C_ISCHR];
            case 16:
                return new char[CpioConstants.C_ISCHR];
            default:
                return new ArrayList();
        }
    }
}
