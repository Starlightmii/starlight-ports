package org.apache.commons.compress.archivers.zip;

import java.util.ArrayList;
import java.util.TimeZone;
import java.util.function.Supplier;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.charset.CharsetEncoders;
import org.apache.commons.io.file.PathUtils;
import org.apache.commons.io.input.BrokenInputStream;
import org.apache.commons.io.input.BrokenReader;
import org.apache.commons.io.input.ReadAheadInputStream;
import org.apache.commons.io.output.BrokenOutputStream;
import org.apache.commons.io.output.BrokenWriter;
import org.apache.commons.lang3.function.Suppliers;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7625a;

    public /* synthetic */ a(int i7) {
        this.f7625a = i7;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f7625a) {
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
            case 13:
                return new UnicodeCommentExtraField();
            case 14:
                return new ArrayList();
            case 15:
                return IOUtils.getScratchByteArrayWriteOnly();
            case 16:
                return IOUtils.byteArray();
            case 17:
                return IOUtils.charArray();
            case 18:
                return CharsetEncoders.lambda$toCharsetEncoder$0();
            case 19:
                return BrokenInputStream.lambda$new$0();
            case 20:
                return BrokenReader.lambda$new$0();
            case 21:
                return ReadAheadInputStream.lambda$static$0();
            case 22:
                return BrokenOutputStream.lambda$new$0();
            case 23:
                return BrokenWriter.lambda$new$0();
            case 24:
                return PathUtils.getTempDirectory();
            case 25:
                return Suppliers.lambda$static$0();
            case 26:
                return new StringBuilder();
            default:
                return TimeZone.getDefault();
        }
    }
}
