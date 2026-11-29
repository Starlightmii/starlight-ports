package t0;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.system.OsConstants;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.compress.compressors.bzip2.BZip2Constants;
import org.apache.commons.lang3.BooleanUtils;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final byte[] A;
    public static final String[] B;
    public static final int[] C;
    public static final byte[] D;
    public static final d E;
    public static final d[][] F;
    public static final d[] G;
    public static final HashMap[] H;
    public static final HashMap[] I;
    public static final HashSet J;
    public static final HashMap K;
    public static final Charset L;
    public static final byte[] M;
    public static final byte[] N;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f9337l = Log.isLoggable("ExifInterface", 3);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int[] f9338m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f9339n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final byte[] f9340o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final byte[] f9341p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final byte[] f9342q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final byte[] f9343r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final byte[] f9344s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final byte[] f9345t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final byte[] f9346u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final byte[] f9347v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final byte[] f9348w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final byte[] f9349x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final byte[] f9350y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final byte[] f9351z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileDescriptor f9352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AssetManager.AssetInputStream f9353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9354c;
    public final HashMap[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashSet f9355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteOrder f9356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9359i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9360k;

    static {
        Arrays.asList(1, 6, 3, 8);
        Arrays.asList(2, 7, 4, 5);
        f9338m = new int[]{8, 8, 8};
        f9339n = new int[]{8};
        f9340o = new byte[]{-1, -40, -1};
        f9341p = new byte[]{102, 116, 121, 112};
        f9342q = new byte[]{109, 105, 102, TarConstants.LF_LINK};
        f9343r = new byte[]{104, 101, 105, 99};
        f9344s = new byte[]{79, TarConstants.LF_GNUTYPE_LONGNAME, 89, TarConstants.LF_MULTIVOLUME, 80, 0};
        f9345t = new byte[]{79, TarConstants.LF_GNUTYPE_LONGNAME, 89, TarConstants.LF_MULTIVOLUME, 80, 85, TarConstants.LF_GNUTYPE_SPARSE, 0, 73, 73};
        f9346u = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
        f9347v = new byte[]{101, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 73, 102};
        f9348w = new byte[]{73, 72, 68, 82};
        f9349x = new byte[]{73, 69, 78, 68};
        f9350y = new byte[]{82, 73, 70, 70};
        f9351z = new byte[]{87, 69, 66, 80};
        A = new byte[]{69, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 73, 70};
        "VP8X".getBytes(Charset.defaultCharset());
        "VP8L".getBytes(Charset.defaultCharset());
        "VP8 ".getBytes(Charset.defaultCharset());
        "ANIM".getBytes(Charset.defaultCharset());
        "ANMF".getBytes(Charset.defaultCharset());
        B = new String[]{"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
        C = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
        D = new byte[]{65, TarConstants.LF_GNUTYPE_SPARSE, 67, 73, 73, 0, 0, 0};
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ImageWidth", CpioConstants.C_IRUSR, 3, 4), new d("ImageLength", TarConstants.MAGIC_OFFSET, 3, 4), new d("BitsPerSample", BZip2Constants.MAX_ALPHA_SIZE, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("SensitivityType", 34864, 3), new d("StandardOutputSensitivity", 34865, 4), new d("RecommendedExposureIndex", 34866, 4), new d("ISOSpeed", 34867, 4), new d("ISOSpeedLatitudeyyy", 34868, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", CpioConstants.C_ISNWK, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5, 10), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5, 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ThumbnailImageWidth", CpioConstants.C_IRUSR, 3, 4), new d("ThumbnailImageLength", TarConstants.MAGIC_OFFSET, 3, 4), new d("BitsPerSample", BZip2Constants.MAX_ALPHA_SIZE, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        E = new d("StripOffsets", 273, 3);
        F = new d[][]{dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, new d[]{new d("ThumbnailImage", CpioConstants.C_IRUSR, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)}, new d[]{new d("PreviewImageStart", TarConstants.MAGIC_OFFSET, 4), new d("PreviewImageLength", BZip2Constants.MAX_ALPHA_SIZE, 4)}, new d[]{new d("AspectFrame", 4371, 3)}, new d[]{new d("ColorSpace", 55, 3)}};
        G = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        H = new HashMap[10];
        I = new HashMap[10];
        J = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        K = new HashMap();
        Charset charsetForName = Charset.forName("US-ASCII");
        L = charsetForName;
        M = "Exif\u0000\u0000".getBytes(charsetForName);
        N = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i7 = 0;
        while (true) {
            d[][] dVarArr6 = F;
            if (i7 >= dVarArr6.length) {
                HashMap map = K;
                d[] dVarArr7 = G;
                map.put(Integer.valueOf(dVarArr7[0].f9332a), 5);
                map.put(Integer.valueOf(dVarArr7[1].f9332a), 1);
                map.put(Integer.valueOf(dVarArr7[2].f9332a), 2);
                map.put(Integer.valueOf(dVarArr7[3].f9332a), 3);
                map.put(Integer.valueOf(dVarArr7[4].f9332a), 7);
                map.put(Integer.valueOf(dVarArr7[5].f9332a), 8);
                Pattern.compile(".*[1-9].*");
                Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            H[i7] = new HashMap();
            I[i7] = new HashMap();
            for (d dVar : dVarArr6[i7]) {
                H[i7].put(Integer.valueOf(dVar.f9332a), dVar);
                I[i7].put(dVar.f9333b, dVar);
            }
            i7++;
        }
    }

    public g(InputStream inputStream) throws IOException {
        d[][] dVarArr = F;
        this.d = new HashMap[dVarArr.length];
        this.f9355e = new HashSet(dVarArr.length);
        this.f9356f = ByteOrder.BIG_ENDIAN;
        boolean z10 = inputStream instanceof AssetManager.AssetInputStream;
        boolean z11 = f9337l;
        if (z10) {
            this.f9353b = (AssetManager.AssetInputStream) inputStream;
            this.f9352a = null;
        } else if (inputStream instanceof FileInputStream) {
            FileInputStream fileInputStream = (FileInputStream) inputStream;
            try {
                h.c(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                this.f9353b = null;
                this.f9352a = fileInputStream.getFD();
            } catch (Exception unused) {
                if (z11) {
                    Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
                }
                this.f9353b = null;
                this.f9352a = null;
            }
        } else {
            this.f9353b = null;
            this.f9352a = null;
        }
        for (int i7 = 0; i7 < dVarArr.length; i7++) {
            try {
                try {
                    this.d[i7] = new HashMap();
                } catch (IOException | UnsupportedOperationException e10) {
                    if (z11) {
                        Log.w("ExifInterface", "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e10);
                    }
                    a();
                    if (!z11) {
                        return;
                    }
                }
            } catch (Throwable th) {
                a();
                if (z11) {
                    p();
                }
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        int iF = f(bufferedInputStream);
        this.f9354c = iF;
        if (iF == 4 || iF == 9 || iF == 13 || iF == 14) {
            b bVar = new b(bufferedInputStream);
            int i10 = this.f9354c;
            if (i10 == 4) {
                e(bVar, 0, 0);
            } else if (i10 == 13) {
                h(bVar);
            } else if (i10 == 9) {
                i(bVar);
            } else if (i10 == 14) {
                l(bVar);
            }
        } else {
            f fVar = new f(bufferedInputStream);
            int i11 = this.f9354c;
            if (i11 == 12) {
                d(fVar);
            } else if (i11 == 7) {
                g(fVar);
            } else if (i11 == 10) {
                k(fVar);
            } else {
                j(fVar);
            }
            fVar.seek(this.f9358h);
            u(fVar);
        }
        a();
        if (!z11) {
            return;
        }
        p();
    }

    public static ByteOrder q(b bVar) throws IOException {
        short s9 = bVar.readShort();
        boolean z10 = f9337l;
        if (s9 == 18761) {
            if (z10) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s9 == 19789) {
            if (z10) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s9));
    }

    public final void a() {
        String strB = b("DateTimeOriginal");
        HashMap[] mapArr = this.d;
        if (strB != null && b("DateTime") == null) {
            HashMap map = mapArr[0];
            byte[] bytes = strB.concat("\u0000").getBytes(L);
            map.put("DateTime", new c(2, bytes.length, bytes));
        }
        if (b("ImageWidth") == null) {
            mapArr[0].put("ImageWidth", c.a(0L, this.f9356f));
        }
        if (b("ImageLength") == null) {
            mapArr[0].put("ImageLength", c.a(0L, this.f9356f));
        }
        if (b("Orientation") == null) {
            mapArr[0].put("Orientation", c.a(0L, this.f9356f));
        }
        if (b("LightSource") == null) {
            mapArr[1].put("LightSource", c.a(0L, this.f9356f));
        }
    }

    public final String b(String str) {
        c cVarC = c(str);
        if (cVarC != null) {
            if (!J.contains(str)) {
                return cVarC.f(this.f9356f);
            }
            if (str.equals("GPSTimeStamp")) {
                int i7 = cVarC.f9329a;
                if (i7 != 5 && i7 != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + i7);
                    return null;
                }
                e[] eVarArr = (e[]) cVarC.g(this.f9356f);
                if (eVarArr == null || eVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
                    return null;
                }
                e eVar = eVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (eVar.f9335a / eVar.f9336b));
                e eVar2 = eVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (eVar2.f9335a / eVar2.f9336b));
                e eVar3 = eVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (eVar3.f9335a / eVar3.f9336b)));
            }
            try {
                return Double.toString(cVarC.d(this.f9356f));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final c c(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            if (f9337l) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        for (int i7 = 0; i7 < F.length; i7++) {
            c cVar = (c) this.d[i7].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    public final void d(f fVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i7;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                i.a(mediaMetadataRetriever, new a(fVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if (BooleanUtils.YES.equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if (BooleanUtils.YES.equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                HashMap[] mapArr = this.d;
                if (strExtractMetadata != null) {
                    mapArr[0].put("ImageWidth", c.c(Integer.parseInt(strExtractMetadata), this.f9356f));
                }
                if (strExtractMetadata2 != null) {
                    mapArr[0].put("ImageLength", c.c(Integer.parseInt(strExtractMetadata2), this.f9356f));
                }
                if (strExtractMetadata3 != null) {
                    int i10 = Integer.parseInt(strExtractMetadata3);
                    if (i10 == 90) {
                        i7 = 6;
                    } else if (i10 != 180) {
                        i7 = i10 != 270 ? 1 : 8;
                    } else {
                        i7 = 3;
                    }
                    mapArr[0].put("Orientation", c.c(i7, this.f9356f));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i11 = Integer.parseInt(strExtractMetadata4);
                    int i12 = Integer.parseInt(strExtractMetadata5);
                    if (i12 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.seek(i11);
                    byte[] bArr = new byte[6];
                    if (fVar.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i13 = i11 + 6;
                    int i14 = i12 - 6;
                    if (!Arrays.equals(bArr, M)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i14];
                    if (fVar.read(bArr2) != i14) {
                        throw new IOException("Can't read exif");
                    }
                    this.f9358h = i13;
                    r(bArr2, 0);
                }
                if (f9337l) {
                    Log.d("ExifInterface", "Heif meta: " + strExtractMetadata + "x" + strExtractMetadata2 + ", rotation " + strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x018a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:71:0x013f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0146 A[LOOP:2: B:69:0x013c->B:74:0x0146, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0158  */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    public final void e(t0.b r23, int r24, int r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t0.g.e(t0.b, int, int):void");
    }

    /* JADX WARN: Code duplicated, block: B:108:0x013d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:110:0x0140  */
    /* JADX WARN: Code duplicated, block: B:113:0x0147  */
    /* JADX WARN: Code duplicated, block: B:116:0x0150 A[LOOP:2: B:111:0x0142->B:116:0x0150, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x0156 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:121:0x0159  */
    /* JADX WARN: Code duplicated, block: B:124:0x0160  */
    /* JADX WARN: Code duplicated, block: B:127:0x0169 A[LOOP:3: B:122:0x015b->B:127:0x0169, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:131:0x0173  */
    /* JADX WARN: Code duplicated, block: B:134:0x017d A[LOOP:4: B:129:0x016e->B:134:0x017d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:137:0x0183 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:139:0x0186 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:158:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x016c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x0166 A[EDGE_INSN: B:171:0x0166->B:126:0x0166 BREAK  A[LOOP:3: B:122:0x015b->B:127:0x0169], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x0166 A[EDGE_INSN: B:173:0x0166->B:126:0x0166 BREAK  A[LOOP:3: B:122:0x015b->B:127:0x0169], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:88:0x0109 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x0120  */
    /* JADX WARN: Code duplicated, block: B:95:0x0122  */
    public final int f(BufferedInputStream bufferedInputStream) throws Throwable {
        int i7;
        b bVar;
        b bVar2;
        int i10;
        int i11;
        int i12;
        byte[] bArr;
        int i13;
        int i14;
        byte[] bArr2;
        int i15;
        byte[] bArr3;
        int i16;
        b bVar3;
        short s9;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr4 = new byte[5000];
        bufferedInputStream.read(bArr4);
        bufferedInputStream.reset();
        int i17 = 0;
        while (true) {
            byte[] bArr5 = f9340o;
            if (i17 >= bArr5.length) {
                return 4;
            }
            if (bArr4[i17] != bArr5[i17]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i18 = 0; i18 < bytes.length; i18++) {
                    if (bArr4[i18] != bytes[i18]) {
                        b bVar4 = null;
                        try {
                            try {
                                try {
                                    bVar = new b(bArr4);
                                    try {
                                        try {
                                            long j3 = bVar.readInt();
                                            byte[] bArr6 = new byte[4];
                                            bVar.read(bArr6);
                                            if (Arrays.equals(bArr6, f9341p)) {
                                                if (j3 == 1) {
                                                    j3 = bVar.readLong();
                                                    j = 16;
                                                    if (j3 < 16) {
                                                    }
                                                    bVar2 = new b(bArr4);
                                                    ByteOrder byteOrderQ = q(bVar2);
                                                    this.f9356f = byteOrderQ;
                                                    bVar2.f9327b = byteOrderQ;
                                                    s9 = bVar2.readShort();
                                                    if (s9 != 20306 || s9 == 21330) {
                                                        i10 = 1;
                                                    } else {
                                                        i10 = i7;
                                                    }
                                                    bVar2.close();
                                                    if (i10 != 0) {
                                                        return 7;
                                                    }
                                                    try {
                                                        bVar3 = new b(bArr4);
                                                        try {
                                                            ByteOrder byteOrderQ2 = q(bVar3);
                                                            this.f9356f = byteOrderQ2;
                                                            bVar3.f9327b = byteOrderQ2;
                                                            if (bVar3.readShort() == 85) {
                                                                i11 = 1;
                                                            } else {
                                                                i11 = i7;
                                                            }
                                                            bVar3.close();
                                                        } catch (Exception unused) {
                                                            bVar4 = bVar3;
                                                            if (bVar4 != null) {
                                                                bVar4.close();
                                                            }
                                                            i11 = i7;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            bVar4 = bVar3;
                                                            if (bVar4 != null) {
                                                                bVar4.close();
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Exception unused2) {
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                    }
                                                    if (i11 != 0) {
                                                        return 10;
                                                    }
                                                    i12 = i7;
                                                    while (true) {
                                                        bArr = f9346u;
                                                        if (i12 < bArr.length) {
                                                            i13 = 1;
                                                            break;
                                                        }
                                                        if (bArr4[i12] != bArr[i12]) {
                                                            i13 = i7;
                                                            break;
                                                        }
                                                        i12++;
                                                    }
                                                    if (i13 != 0) {
                                                        return 13;
                                                    }
                                                    i14 = i7;
                                                    while (true) {
                                                        bArr2 = f9350y;
                                                        if (i14 < bArr2.length) {
                                                            i15 = i7;
                                                            while (true) {
                                                                bArr3 = f9351z;
                                                                if (i15 < bArr3.length) {
                                                                    i16 = 1;
                                                                    break;
                                                                }
                                                                if (bArr4[bArr2.length + i15 + 4] != bArr3[i15]) {
                                                                    break;
                                                                }
                                                                i15++;
                                                            }
                                                            if (i16 != 0) {
                                                                return 14;
                                                            }
                                                            return i7;
                                                        }
                                                        if (bArr4[i14] != bArr2[i14]) {
                                                            break;
                                                        }
                                                        i14++;
                                                    }
                                                    i16 = i7;
                                                    if (i16 != 0) {
                                                        return 14;
                                                    }
                                                    return i7;
                                                }
                                                j = 8;
                                                i7 = 0;
                                                long j4 = 5000;
                                                if (j3 > j4) {
                                                    j3 = j4;
                                                }
                                                long j6 = j3 - j;
                                                if (j6 >= 8) {
                                                    try {
                                                        byte[] bArr7 = new byte[4];
                                                        boolean z10 = false;
                                                        boolean z11 = false;
                                                        for (long j7 = 0; j7 < j6 / 4 && bVar.read(bArr7) == 4; j7++) {
                                                            if (j7 != 1) {
                                                                if (Arrays.equals(bArr7, f9342q)) {
                                                                    z10 = true;
                                                                } else if (Arrays.equals(bArr7, f9343r)) {
                                                                    z11 = true;
                                                                }
                                                                if (z10 && z11) {
                                                                    bVar.close();
                                                                    return 12;
                                                                }
                                                            }
                                                        }
                                                    } catch (Exception e10) {
                                                        e = e10;
                                                        if (f9337l) {
                                                            Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
                                                        }
                                                        if (bVar != null) {
                                                        }
                                                        bVar2 = new b(bArr4);
                                                        ByteOrder byteOrderQ3 = q(bVar2);
                                                        this.f9356f = byteOrderQ3;
                                                        bVar2.f9327b = byteOrderQ3;
                                                        s9 = bVar2.readShort();
                                                        if (s9 != 20306) {
                                                            i10 = 1;
                                                        } else {
                                                            i10 = 1;
                                                        }
                                                        bVar2.close();
                                                        if (i10 != 0) {
                                                            return 7;
                                                        }
                                                        bVar3 = new b(bArr4);
                                                        ByteOrder byteOrderQ4 = q(bVar3);
                                                        this.f9356f = byteOrderQ4;
                                                        bVar3.f9327b = byteOrderQ4;
                                                        if (bVar3.readShort() == 85) {
                                                            i11 = 1;
                                                        } else {
                                                            i11 = i7;
                                                        }
                                                        bVar3.close();
                                                        if (i11 != 0) {
                                                            return 10;
                                                        }
                                                        i12 = i7;
                                                        while (true) {
                                                            bArr = f9346u;
                                                            if (i12 < bArr.length) {
                                                                i13 = 1;
                                                                break;
                                                            }
                                                            if (bArr4[i12] != bArr[i12]) {
                                                                i13 = i7;
                                                                break;
                                                            }
                                                            i12++;
                                                        }
                                                        if (i13 != 0) {
                                                            return 13;
                                                        }
                                                        i14 = i7;
                                                        while (true) {
                                                            bArr2 = f9350y;
                                                            if (i14 < bArr2.length) {
                                                                i15 = i7;
                                                                while (true) {
                                                                    bArr3 = f9351z;
                                                                    if (i15 < bArr3.length) {
                                                                        i16 = 1;
                                                                        break;
                                                                    }
                                                                    if (bArr4[bArr2.length + i15 + 4] != bArr3[i15]) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i15++;
                                                                }
                                                                if (i16 != 0) {
                                                                    return 14;
                                                                }
                                                                return i7;
                                                            }
                                                            if (bArr4[i14] != bArr2[i14]) {
                                                                break;
                                                                break;
                                                            }
                                                            i14++;
                                                        }
                                                        i16 = i7;
                                                        if (i16 != 0) {
                                                            return 14;
                                                        }
                                                        return i7;
                                                    }
                                                }
                                                bVar.close();
                                                bVar2 = new b(bArr4);
                                                ByteOrder byteOrderQ5 = q(bVar2);
                                                this.f9356f = byteOrderQ5;
                                                bVar2.f9327b = byteOrderQ5;
                                                s9 = bVar2.readShort();
                                                if (s9 != 20306) {
                                                    i10 = 1;
                                                } else {
                                                    i10 = 1;
                                                }
                                                bVar2.close();
                                                if (i10 != 0) {
                                                    return 7;
                                                }
                                                bVar3 = new b(bArr4);
                                                ByteOrder byteOrderQ6 = q(bVar3);
                                                this.f9356f = byteOrderQ6;
                                                bVar3.f9327b = byteOrderQ6;
                                                if (bVar3.readShort() == 85) {
                                                    i11 = 1;
                                                } else {
                                                    i11 = i7;
                                                }
                                                bVar3.close();
                                                if (i11 != 0) {
                                                    return 10;
                                                }
                                                i12 = i7;
                                                while (true) {
                                                    bArr = f9346u;
                                                    if (i12 < bArr.length) {
                                                        i13 = 1;
                                                        break;
                                                    }
                                                    if (bArr4[i12] != bArr[i12]) {
                                                        i13 = i7;
                                                        break;
                                                    }
                                                    i12++;
                                                }
                                                if (i13 != 0) {
                                                    return 13;
                                                }
                                                i14 = i7;
                                                while (true) {
                                                    bArr2 = f9350y;
                                                    if (i14 < bArr2.length) {
                                                        i15 = i7;
                                                        while (true) {
                                                            bArr3 = f9351z;
                                                            if (i15 < bArr3.length) {
                                                                i16 = 1;
                                                                break;
                                                            }
                                                            if (bArr4[bArr2.length + i15 + 4] != bArr3[i15]) {
                                                                break;
                                                                break;
                                                            }
                                                            i15++;
                                                        }
                                                        if (i16 != 0) {
                                                            return 14;
                                                        }
                                                        return i7;
                                                    }
                                                    if (bArr4[i14] != bArr2[i14]) {
                                                        break;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                                i16 = i7;
                                                if (i16 != 0) {
                                                    return 14;
                                                }
                                                return i7;
                                            }
                                            bVar.close();
                                            i7 = 0;
                                        } catch (Exception e11) {
                                            e = e11;
                                            i7 = 0;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        bVar4 = bVar;
                                        if (bVar4 != null) {
                                            bVar4.close();
                                        }
                                        throw th;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    i7 = 0;
                                    bVar = null;
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                                ByteOrder byteOrderQ7 = q(bVar2);
                                this.f9356f = byteOrderQ7;
                                bVar2.f9327b = byteOrderQ7;
                                s9 = bVar2.readShort();
                                if (s9 != 20306) {
                                    i10 = 1;
                                } else {
                                    i10 = 1;
                                }
                                bVar2.close();
                            } catch (Exception unused3) {
                                if (bVar2 != null) {
                                    bVar2.close();
                                }
                                i10 = i7;
                            } catch (Throwable th5) {
                                th = th5;
                                bVar4 = bVar2;
                                if (bVar4 != null) {
                                    bVar4.close();
                                }
                                throw th;
                            }
                            bVar2 = new b(bArr4);
                        } catch (Exception unused4) {
                            bVar2 = null;
                        } catch (Throwable th6) {
                            th = th6;
                        }
                        if (i10 != 0) {
                            return 7;
                        }
                        bVar3 = new b(bArr4);
                        ByteOrder byteOrderQ8 = q(bVar3);
                        this.f9356f = byteOrderQ8;
                        bVar3.f9327b = byteOrderQ8;
                        if (bVar3.readShort() == 85) {
                            i11 = 1;
                        } else {
                            i11 = i7;
                        }
                        bVar3.close();
                        if (i11 != 0) {
                            return 10;
                        }
                        i12 = i7;
                        while (true) {
                            bArr = f9346u;
                            if (i12 < bArr.length) {
                                i13 = 1;
                                break;
                            }
                            if (bArr4[i12] != bArr[i12]) {
                                i13 = i7;
                                break;
                            }
                            i12++;
                        }
                        if (i13 != 0) {
                            return 13;
                        }
                        i14 = i7;
                        while (true) {
                            bArr2 = f9350y;
                            if (i14 < bArr2.length) {
                                i15 = i7;
                                while (true) {
                                    bArr3 = f9351z;
                                    if (i15 < bArr3.length) {
                                        i16 = 1;
                                        break;
                                    }
                                    if (bArr4[bArr2.length + i15 + 4] != bArr3[i15]) {
                                        break;
                                        break;
                                    }
                                    i15++;
                                }
                                if (i16 != 0) {
                                    return 14;
                                }
                                return i7;
                            }
                            if (bArr4[i14] != bArr2[i14]) {
                                break;
                                break;
                            }
                            i14++;
                        }
                        i16 = i7;
                        if (i16 != 0) {
                            return 14;
                        }
                        return i7;
                    }
                }
                return 9;
            }
            i17++;
        }
    }

    public final void g(f fVar) throws Throwable {
        int i7;
        int i10;
        j(fVar);
        HashMap[] mapArr = this.d;
        c cVar = (c) mapArr[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.d);
            fVar2.f9327b = this.f9356f;
            byte[] bArr = f9344s;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.seek(0L);
            byte[] bArr3 = f9345t;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.seek(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.seek(12L);
            }
            s(fVar2, 6);
            c cVar2 = (c) mapArr[7].get("PreviewImageStart");
            c cVar3 = (c) mapArr[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                mapArr[5].put("JPEGInterchangeFormat", cVar2);
                mapArr[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = (c) mapArr[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.g(this.f9356f);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i11 = iArr[2];
                int i12 = iArr[0];
                if (i11 <= i12 || (i7 = iArr[3]) <= (i10 = iArr[1])) {
                    return;
                }
                int i13 = (i11 - i12) + 1;
                int i14 = (i7 - i10) + 1;
                if (i13 < i14) {
                    int i15 = i13 + i14;
                    i14 = i15 - i14;
                    i13 = i15 - i14;
                }
                c cVarC = c.c(i13, this.f9356f);
                c cVarC2 = c.c(i14, this.f9356f);
                mapArr[0].put("ImageWidth", cVarC);
                mapArr[0].put("ImageLength", cVarC2);
            }
        }
    }

    public final void h(b bVar) throws Throwable {
        if (f9337l) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.f9327b = ByteOrder.BIG_ENDIAN;
        byte[] bArr = f9346u;
        bVar.b(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i7 = bVar.readInt();
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i10 = length + 8;
                if (i10 == 16 && !Arrays.equals(bArr2, f9348w)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, f9349x)) {
                    return;
                }
                if (Arrays.equals(bArr2, f9347v)) {
                    byte[] bArr3 = new byte[i7];
                    if (bVar.read(bArr3) != i7) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + pa.e.a(bArr2));
                    }
                    int i11 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i11) {
                        this.f9358h = i10;
                        r(bArr3, 0);
                        x();
                        u(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i11 + ", calculated CRC value: " + crc32.getValue());
                }
                int i12 = i7 + 4;
                bVar.b(i12);
                length = i10 + i12;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void i(b bVar) throws Throwable {
        boolean z10 = f9337l;
        if (z10) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.b(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i7 = ByteBuffer.wrap(bArr).getInt();
        int i10 = ByteBuffer.wrap(bArr2).getInt();
        int i11 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i10];
        bVar.b(i7 - bVar.f9328c);
        bVar.read(bArr4);
        e(new b(bArr4), i7, 5);
        bVar.b(i11 - bVar.f9328c);
        bVar.f9327b = ByteOrder.BIG_ENDIAN;
        int i12 = bVar.readInt();
        if (z10) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + i12);
        }
        for (int i13 = 0; i13 < i12; i13++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == E.f9332a) {
                short s9 = bVar.readShort();
                short s10 = bVar.readShort();
                c cVarC = c.c(s9, this.f9356f);
                c cVarC2 = c.c(s10, this.f9356f);
                HashMap[] mapArr = this.d;
                mapArr[0].put("ImageLength", cVarC);
                mapArr[0].put("ImageWidth", cVarC2);
                if (z10) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) s9) + ", width: " + ((int) s10));
                    return;
                }
                return;
            }
            bVar.b(unsignedShort2);
        }
    }

    public final void j(f fVar) throws Throwable {
        o(fVar);
        s(fVar, 0);
        w(fVar, 0);
        w(fVar, 5);
        w(fVar, 4);
        x();
        if (this.f9354c == 8) {
            HashMap[] mapArr = this.d;
            c cVar = (c) mapArr[1].get("MakerNote");
            if (cVar != null) {
                f fVar2 = new f(cVar.d);
                fVar2.f9327b = this.f9356f;
                fVar2.b(6);
                s(fVar2, 9);
                c cVar2 = (c) mapArr[9].get("ColorSpace");
                if (cVar2 != null) {
                    mapArr[1].put("ColorSpace", cVar2);
                }
            }
        }
    }

    public final void k(f fVar) throws Throwable {
        if (f9337l) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + fVar);
        }
        j(fVar);
        HashMap[] mapArr = this.d;
        c cVar = (c) mapArr[0].get("JpgFromRaw");
        if (cVar != null) {
            e(new b(cVar.d), (int) cVar.f9331c, 5);
        }
        c cVar2 = (c) mapArr[0].get("ISO");
        c cVar3 = (c) mapArr[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        mapArr[1].put("PhotographicSensitivity", cVar2);
    }

    public final void l(b bVar) throws Throwable {
        if (f9337l) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.f9327b = ByteOrder.LITTLE_ENDIAN;
        bVar.b(f9350y.length);
        int i7 = bVar.readInt() + 8;
        byte[] bArr = f9351z;
        bVar.b(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i10 = bVar.readInt();
                int i11 = length + 8;
                if (Arrays.equals(A, bArr2)) {
                    byte[] bArr3 = new byte[i10];
                    if (bVar.read(bArr3) == i10) {
                        this.f9358h = i11;
                        r(bArr3, 0);
                        u(new b(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + pa.e.a(bArr2));
                    }
                }
                if (i10 % 2 == 1) {
                    i10++;
                }
                length = i11 + i10;
                if (length == i7) {
                    return;
                }
                if (length > i7) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.b(i10);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void m(b bVar, HashMap map) throws Throwable {
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iE = cVar.e(this.f9356f);
        int iE2 = cVar2.e(this.f9356f);
        if (this.f9354c == 7) {
            iE += this.f9359i;
        }
        if (iE > 0 && iE2 > 0 && this.f9353b == null && this.f9352a == null) {
            bVar.skip(iE);
            bVar.read(new byte[iE2]);
        }
        if (f9337l) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + iE + ", length: " + iE2);
        }
    }

    public final boolean n(HashMap map) {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.e(this.f9356f) <= 512 && cVar2.e(this.f9356f) <= 512;
    }

    public final void o(f fVar) throws IOException {
        ByteOrder byteOrderQ = q(fVar);
        this.f9356f = byteOrderQ;
        fVar.f9327b = byteOrderQ;
        int unsignedShort = fVar.readUnsignedShort();
        int i7 = this.f9354c;
        if (i7 != 7 && i7 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i10 = fVar.readInt();
        if (i10 < 8) {
            throw new IOException(okio.a.f(i10, "Invalid first Ifd offset: "));
        }
        int i11 = i10 - 8;
        if (i11 > 0) {
            fVar.b(i11);
        }
    }

    public final void p() {
        int i7 = 0;
        while (true) {
            HashMap[] mapArr = this.d;
            if (i7 >= mapArr.length) {
                return;
            }
            StringBuilder sbS = a0.c.s("The size of tag group[", i7, "]: ");
            sbS.append(mapArr[i7].size());
            Log.d("ExifInterface", sbS.toString());
            for (Map.Entry entry : mapArr[i7].entrySet()) {
                c cVar = (c) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + cVar.toString() + ", tagValue: '" + cVar.f(this.f9356f) + "'");
            }
            i7++;
        }
    }

    public final void r(byte[] bArr, int i7) throws IOException {
        f fVar = new f(bArr);
        o(fVar);
        s(fVar, i7);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0206  */
    /* JADX WARN: Code duplicated, block: B:103:0x020a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0217  */
    /* JADX WARN: Code duplicated, block: B:109:0x021c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0228  */
    /* JADX WARN: Code duplicated, block: B:112:0x022f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0246  */
    /* JADX WARN: Code duplicated, block: B:117:0x0253  */
    /* JADX WARN: Code duplicated, block: B:118:0x025e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0260  */
    /* JADX WARN: Code duplicated, block: B:120:0x027f  */
    /* JADX WARN: Code duplicated, block: B:122:0x0283  */
    /* JADX WARN: Code duplicated, block: B:124:0x0298  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:129:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:131:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:140:0x0301  */
    /* JADX WARN: Code duplicated, block: B:167:0x0304 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0148  */
    /* JADX WARN: Code duplicated, block: B:72:0x014d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0153  */
    /* JADX WARN: Code duplicated, block: B:76:0x0159  */
    /* JADX WARN: Code duplicated, block: B:77:0x016d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0174  */
    /* JADX WARN: Code duplicated, block: B:82:0x017e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0180  */
    /* JADX WARN: Code duplicated, block: B:84:0x0185  */
    /* JADX WARN: Code duplicated, block: B:86:0x0188  */
    /* JADX WARN: Code duplicated, block: B:90:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:95:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:99:0x0202  */
    /* JADX WARN: Instruction removed from duplicated block: B:119:0x0260, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:122:0x0283, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0159, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x01e1, please report this as an issue */
    public final void s(f fVar, int i7) throws IOException {
        HashMap[] mapArr;
        HashSet hashSet;
        long j;
        boolean z10;
        int i10;
        Integer num;
        String str;
        int unsignedShort;
        long j3;
        int i11;
        Integer numValueOf = Integer.valueOf(fVar.f9328c);
        HashSet hashSet2 = this.f9355e;
        hashSet2.add(numValueOf);
        short s9 = fVar.readShort();
        boolean z11 = f9337l;
        if (z11) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + ((int) s9));
        }
        if (s9 <= 0) {
            return;
        }
        short s10 = 0;
        while (true) {
            mapArr = this.d;
            if (s10 >= s9) {
                break;
            }
            int unsignedShort2 = fVar.readUnsignedShort();
            int unsignedShort3 = fVar.readUnsignedShort();
            int i12 = fVar.readInt();
            long j4 = ((long) fVar.f9328c) + 4;
            d dVar = (d) H[i7].get(Integer.valueOf(unsignedShort2));
            if (z11) {
                Log.d("ExifInterface", String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i7), Integer.valueOf(unsignedShort2), dVar != null ? dVar.f9333b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i12)));
            }
            if (dVar != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = C;
                    if (unsignedShort3 < iArr.length) {
                        int i13 = dVar.f9334c;
                        if (i13 == 7 || unsignedShort3 == 7 || i13 == unsignedShort3 || (i10 = dVar.d) == unsignedShort3 || (((i13 == 4 || i10 == 4) && unsignedShort3 == 3) || (((i13 == 9 || i10 == 9) && unsignedShort3 == 8) || ((i13 == 12 || i10 == 12) && unsignedShort3 == 11)))) {
                            if (unsignedShort3 == 7) {
                                unsignedShort3 = i13;
                            }
                            hashSet = hashSet2;
                            j = ((long) i12) * ((long) iArr[unsignedShort3]);
                            if (j < 0 || j > 2147483647L) {
                                if (z11 != 0) {
                                    Log.d("ExifInterface", "Skip the tag entry since the number of components is invalid: " + i12);
                                }
                                z10 = false;
                            } else {
                                z10 = true;
                            }
                        } else if (z11 != 0) {
                            Log.d("ExifInterface", "Skip the tag entry since data format (" + B[unsignedShort3] + ") is unexpected for tag: " + dVar.f9333b);
                        }
                    }
                    if (z10) {
                        if (j > 4) {
                            i11 = fVar.readInt();
                            if (z11 != 0) {
                                Log.d("ExifInterface", "seek to data offset: " + i11);
                            }
                            if (this.f9354c == 7) {
                                if ("MakerNote".equals(dVar.f9333b)) {
                                    this.f9359i = i11;
                                } else if (i7 != 6 && "ThumbnailImage".equals(dVar.f9333b)) {
                                    this.j = i11;
                                    this.f9360k = i12;
                                    c cVarC = c.c(6, this.f9356f);
                                    c cVarA = c.a(this.j, this.f9356f);
                                    c cVarA2 = c.a(this.f9360k, this.f9356f);
                                    mapArr[4].put("Compression", cVarC);
                                    mapArr[4].put("JPEGInterchangeFormat", cVarA);
                                    mapArr[4].put("JPEGInterchangeFormatLength", cVarA2);
                                }
                            }
                            fVar.seek(i11);
                        } else {
                            hashSet = hashSet;
                            unsignedShort2 = unsignedShort2;
                            i12 = i12;
                        }
                        num = (Integer) K.get(Integer.valueOf(unsignedShort2));
                        if (z11 != 0) {
                            Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j);
                        }
                        if (num != null) {
                            if (unsignedShort3 != 3) {
                                if (unsignedShort3 == 4) {
                                    j3 = ((long) fVar.readInt()) & 4294967295L;
                                } else if (unsignedShort3 == 8) {
                                    unsignedShort = fVar.readShort();
                                } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                    unsignedShort = fVar.readInt();
                                } else {
                                    j3 = -1;
                                }
                                if (z11 != 0) {
                                    Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j3), dVar.f9333b));
                                }
                                if (j3 > 0) {
                                    hashSet = hashSet;
                                    if (!hashSet.contains(Integer.valueOf((int) j3))) {
                                        fVar.seek(j3);
                                        s(fVar, num.intValue());
                                    } else if (z11 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j3 + ")");
                                    }
                                } else {
                                    hashSet = hashSet;
                                    if (z11 != 0) {
                                        Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j3);
                                    }
                                }
                                fVar.seek(j4);
                            } else {
                                unsignedShort = fVar.readUnsignedShort();
                            }
                            j3 = unsignedShort;
                            if (z11 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j3), dVar.f9333b));
                            }
                            if (j3 > 0) {
                                hashSet = hashSet;
                                if (!hashSet.contains(Integer.valueOf((int) j3))) {
                                    fVar.seek(j3);
                                    s(fVar, num.intValue());
                                } else if (z11 != 0) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j3 + ")");
                                }
                            } else {
                                hashSet = hashSet;
                                if (z11 != 0) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j3);
                                }
                            }
                            fVar.seek(j4);
                        } else {
                            hashSet = hashSet;
                            int i14 = fVar.f9328c + this.f9358h;
                            byte[] bArr = new byte[(int) j];
                            fVar.readFully(bArr);
                            c cVar = new c(i14, bArr, unsignedShort3, i12);
                            mapArr[i7].put(dVar.f9333b, cVar);
                            str = dVar.f9333b;
                            if ("DNGVersion".equals(str)) {
                                this.f9354c = 3;
                            }
                            if (((!"Make".equals(str) || "Model".equals(str)) && cVar.f(this.f9356f).contains("PENTAX")) || ("Compression".equals(str) && cVar.e(this.f9356f) == 65535)) {
                                this.f9354c = 8;
                            }
                            if (fVar.f9328c != j4) {
                                fVar.seek(j4);
                            }
                        }
                    } else {
                        fVar.seek(j4);
                    }
                    s10 = (short) (s10 + 1);
                    hashSet2 = hashSet;
                    s9 = s9;
                    z11 = z11;
                }
                hashSet = hashSet2;
                if (z11 != 0) {
                    Log.d("ExifInterface", "Skip the tag entry since data format is invalid: " + unsignedShort3);
                }
                j = 0;
                z10 = false;
                if (z10) {
                    fVar.seek(j4);
                } else {
                    if (j > 4) {
                        i11 = fVar.readInt();
                        if (z11 != 0) {
                            Log.d("ExifInterface", "seek to data offset: " + i11);
                        }
                        if (this.f9354c == 7) {
                            if ("MakerNote".equals(dVar.f9333b)) {
                                this.f9359i = i11;
                            } else if (i7 != 6) {
                            }
                        }
                        fVar.seek(i11);
                    } else {
                        hashSet = hashSet;
                        unsignedShort2 = unsignedShort2;
                        i12 = i12;
                    }
                    num = (Integer) K.get(Integer.valueOf(unsignedShort2));
                    if (z11 != 0) {
                        Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 == 4) {
                                j3 = ((long) fVar.readInt()) & 4294967295L;
                            } else if (unsignedShort3 == 8) {
                                if (unsignedShort3 != 9) {
                                }
                                unsignedShort = fVar.readInt();
                            } else {
                                unsignedShort = fVar.readShort();
                            }
                            if (z11 != 0) {
                                Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j3), dVar.f9333b));
                            }
                            if (j3 > 0) {
                                hashSet = hashSet;
                                if (!hashSet.contains(Integer.valueOf((int) j3))) {
                                    fVar.seek(j3);
                                    s(fVar, num.intValue());
                                } else if (z11 != 0) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j3 + ")");
                                }
                            } else {
                                hashSet = hashSet;
                                if (z11 != 0) {
                                    Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j3);
                                }
                            }
                            fVar.seek(j4);
                        } else {
                            unsignedShort = fVar.readUnsignedShort();
                        }
                        j3 = unsignedShort;
                        if (z11 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j3), dVar.f9333b));
                        }
                        if (j3 > 0) {
                            hashSet = hashSet;
                            if (!hashSet.contains(Integer.valueOf((int) j3))) {
                                fVar.seek(j3);
                                s(fVar, num.intValue());
                            } else if (z11 != 0) {
                                Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j3 + ")");
                            }
                        } else {
                            hashSet = hashSet;
                            if (z11 != 0) {
                                Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j3);
                            }
                        }
                        fVar.seek(j4);
                    } else {
                        hashSet = hashSet;
                        int i15 = fVar.f9328c + this.f9358h;
                        byte[] bArr2 = new byte[(int) j];
                        fVar.readFully(bArr2);
                        c cVar2 = new c(i15, bArr2, unsignedShort3, i12);
                        mapArr[i7].put(dVar.f9333b, cVar2);
                        str = dVar.f9333b;
                        if ("DNGVersion".equals(str)) {
                            this.f9354c = 3;
                        }
                        if (!"Make".equals(str)) {
                        }
                        this.f9354c = 8;
                        if (fVar.f9328c != j4) {
                            fVar.seek(j4);
                        }
                    }
                }
                s10 = (short) (s10 + 1);
                hashSet2 = hashSet;
                s9 = s9;
                z11 = z11;
            } else if (z11) {
                Log.d("ExifInterface", "Skip the tag entry since tag number is not defined: " + unsignedShort2);
            }
            hashSet = hashSet2;
            j = 0;
            z10 = false;
            if (z10) {
                fVar.seek(j4);
            } else {
                if (j > 4) {
                    i11 = fVar.readInt();
                    if (z11 != 0) {
                        Log.d("ExifInterface", "seek to data offset: " + i11);
                    }
                    if (this.f9354c == 7) {
                        if ("MakerNote".equals(dVar.f9333b)) {
                            this.f9359i = i11;
                        } else if (i7 != 6) {
                        }
                    }
                    fVar.seek(i11);
                } else {
                    hashSet = hashSet;
                    unsignedShort2 = unsignedShort2;
                    i12 = i12;
                }
                num = (Integer) K.get(Integer.valueOf(unsignedShort2));
                if (z11 != 0) {
                    Log.d("ExifInterface", "nextIfdType: " + num + " byteCount: " + j);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 == 4) {
                            j3 = ((long) fVar.readInt()) & 4294967295L;
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = fVar.readInt();
                        } else {
                            unsignedShort = fVar.readShort();
                        }
                        if (z11 != 0) {
                            Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j3), dVar.f9333b));
                        }
                        if (j3 > 0) {
                            hashSet = hashSet;
                            if (!hashSet.contains(Integer.valueOf((int) j3))) {
                                fVar.seek(j3);
                                s(fVar, num.intValue());
                            } else if (z11 != 0) {
                                Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j3 + ")");
                            }
                        } else {
                            hashSet = hashSet;
                            if (z11 != 0) {
                                Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j3);
                            }
                        }
                        fVar.seek(j4);
                    } else {
                        unsignedShort = fVar.readUnsignedShort();
                    }
                    j3 = unsignedShort;
                    if (z11 != 0) {
                        Log.d("ExifInterface", String.format("Offset: %d, tagName: %s", Long.valueOf(j3), dVar.f9333b));
                    }
                    if (j3 > 0) {
                        hashSet = hashSet;
                        if (!hashSet.contains(Integer.valueOf((int) j3))) {
                            fVar.seek(j3);
                            s(fVar, num.intValue());
                        } else if (z11 != 0) {
                            Log.d("ExifInterface", "Skip jump into the IFD since it has already been read: IfdType " + num + " (at " + j3 + ")");
                        }
                    } else {
                        hashSet = hashSet;
                        if (z11 != 0) {
                            Log.d("ExifInterface", "Skip jump into the IFD since its offset is invalid: " + j3);
                        }
                    }
                    fVar.seek(j4);
                } else {
                    hashSet = hashSet;
                    int i16 = fVar.f9328c + this.f9358h;
                    byte[] bArr3 = new byte[(int) j];
                    fVar.readFully(bArr3);
                    c cVar3 = new c(i16, bArr3, unsignedShort3, i12);
                    mapArr[i7].put(dVar.f9333b, cVar3);
                    str = dVar.f9333b;
                    if ("DNGVersion".equals(str)) {
                        this.f9354c = 3;
                    }
                    if (!"Make".equals(str)) {
                    }
                    this.f9354c = 8;
                    if (fVar.f9328c != j4) {
                        fVar.seek(j4);
                    }
                }
            }
            s10 = (short) (s10 + 1);
            hashSet2 = hashSet;
            s9 = s9;
            z11 = z11;
        }
        HashSet hashSet3 = hashSet2;
        boolean z12 = z11;
        int i17 = fVar.readInt();
        if (z12) {
            Log.d("ExifInterface", String.format("nextIfdOffset: %d", Integer.valueOf(i17)));
        }
        long j6 = i17;
        if (j6 <= 0) {
            if (z12) {
                Log.d("ExifInterface", "Stop reading file since a wrong offset may cause an infinite loop: " + i17);
                return;
            }
            return;
        }
        if (hashSet3.contains(Integer.valueOf(i17))) {
            if (z12) {
                Log.d("ExifInterface", "Stop reading file since re-reading an IFD may cause an infinite loop: " + i17);
                return;
            }
            return;
        }
        fVar.seek(j6);
        if (mapArr[4].isEmpty()) {
            s(fVar, 4);
        } else if (mapArr[5].isEmpty()) {
            s(fVar, 5);
        }
    }

    public final void t(String str, int i7, String str2) {
        HashMap[] mapArr = this.d;
        if (mapArr[i7].isEmpty() || mapArr[i7].get(str) == null) {
            return;
        }
        HashMap map = mapArr[i7];
        map.put(str2, map.get(str));
        mapArr[i7].remove(str);
    }

    public final void u(b bVar) throws Throwable {
        c cVar;
        int iE;
        HashMap map = this.d[4];
        c cVar2 = (c) map.get("Compression");
        if (cVar2 == null) {
            m(bVar, map);
            return;
        }
        int iE2 = cVar2.e(this.f9356f);
        if (iE2 != 1) {
            if (iE2 == 6) {
                m(bVar, map);
                return;
            } else if (iE2 != 7) {
                return;
            }
        }
        c cVar3 = (c) map.get("BitsPerSample");
        if (cVar3 != null) {
            int[] iArr = (int[]) cVar3.g(this.f9356f);
            int[] iArr2 = f9338m;
            if (Arrays.equals(iArr2, iArr) || (this.f9354c == 3 && (cVar = (c) map.get("PhotometricInterpretation")) != null && (((iE = cVar.e(this.f9356f)) == 1 && Arrays.equals(iArr, f9339n)) || (iE == 6 && Arrays.equals(iArr, iArr2))))) {
                c cVar4 = (c) map.get("StripOffsets");
                c cVar5 = (c) map.get("StripByteCounts");
                if (cVar4 == null || cVar5 == null) {
                    return;
                }
                long[] jArrG = pa.e.g(cVar4.g(this.f9356f));
                long[] jArrG2 = pa.e.g(cVar5.g(this.f9356f));
                if (jArrG == null || jArrG.length == 0) {
                    Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
                    return;
                }
                if (jArrG2 == null || jArrG2.length == 0) {
                    Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
                    return;
                }
                if (jArrG.length != jArrG2.length) {
                    Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
                    return;
                }
                long j = 0;
                for (long j3 : jArrG2) {
                    j += j3;
                }
                byte[] bArr = new byte[(int) j];
                this.f9357g = true;
                int i7 = 0;
                int i10 = 0;
                for (int i11 = 0; i11 < jArrG.length; i11++) {
                    int i12 = (int) jArrG[i11];
                    int i13 = (int) jArrG2[i11];
                    if (i11 < jArrG.length - 1 && i12 + i13 != jArrG[i11 + 1]) {
                        this.f9357g = false;
                    }
                    int i14 = i12 - i7;
                    if (i14 < 0) {
                        Log.d("ExifInterface", "Invalid strip offset value");
                        return;
                    }
                    long j4 = i14;
                    if (bVar.skip(j4) != j4) {
                        Log.d("ExifInterface", "Failed to skip " + i14 + " bytes.");
                        return;
                    }
                    int i15 = i7 + i14;
                    byte[] bArr2 = new byte[i13];
                    if (bVar.read(bArr2) != i13) {
                        Log.d("ExifInterface", "Failed to read " + i13 + " bytes.");
                        return;
                    }
                    i7 = i15 + i13;
                    System.arraycopy(bArr2, 0, bArr, i10, i13);
                    i10 += i13;
                }
                if (this.f9357g) {
                    long j6 = jArrG[0];
                    return;
                }
                return;
            }
        }
        if (f9337l) {
            Log.d("ExifInterface", "Unsupported data type value");
        }
    }

    public final void v(int i7, int i10) throws Throwable {
        HashMap[] mapArr = this.d;
        boolean zIsEmpty = mapArr[i7].isEmpty();
        boolean z10 = f9337l;
        if (zIsEmpty || mapArr[i10].isEmpty()) {
            if (z10) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = (c) mapArr[i7].get("ImageLength");
        c cVar2 = (c) mapArr[i7].get("ImageWidth");
        c cVar3 = (c) mapArr[i10].get("ImageLength");
        c cVar4 = (c) mapArr[i10].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (z10) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (cVar3 == null || cVar4 == null) {
            if (z10) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int iE = cVar.e(this.f9356f);
        int iE2 = cVar2.e(this.f9356f);
        int iE3 = cVar3.e(this.f9356f);
        int iE4 = cVar4.e(this.f9356f);
        if (iE >= iE3 || iE2 >= iE4) {
            return;
        }
        HashMap map = mapArr[i7];
        mapArr[i7] = mapArr[i10];
        mapArr[i10] = map;
    }

    public final void w(f fVar, int i7) throws Throwable {
        c cVarC;
        c cVarC2;
        HashMap[] mapArr = this.d;
        c cVar = (c) mapArr[i7].get("DefaultCropSize");
        c cVar2 = (c) mapArr[i7].get("SensorTopBorder");
        c cVar3 = (c) mapArr[i7].get("SensorLeftBorder");
        c cVar4 = (c) mapArr[i7].get("SensorBottomBorder");
        c cVar5 = (c) mapArr[i7].get("SensorRightBorder");
        if (cVar != null) {
            if (cVar.f9329a == 5) {
                e[] eVarArr = (e[]) cVar.g(this.f9356f);
                if (eVarArr == null || eVarArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                    return;
                }
                cVarC = c.b(eVarArr[0], this.f9356f);
                cVarC2 = c.b(eVarArr[1], this.f9356f);
            } else {
                int[] iArr = (int[]) cVar.g(this.f9356f);
                if (iArr == null || iArr.length != 2) {
                    Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                    return;
                }
                cVarC = c.c(iArr[0], this.f9356f);
                cVarC2 = c.c(iArr[1], this.f9356f);
            }
            mapArr[i7].put("ImageWidth", cVarC);
            mapArr[i7].put("ImageLength", cVarC2);
            return;
        }
        if (cVar2 != null && cVar3 != null && cVar4 != null && cVar5 != null) {
            int iE = cVar2.e(this.f9356f);
            int iE2 = cVar4.e(this.f9356f);
            int iE3 = cVar5.e(this.f9356f);
            int iE4 = cVar3.e(this.f9356f);
            if (iE2 <= iE || iE3 <= iE4) {
                return;
            }
            c cVarC3 = c.c(iE2 - iE, this.f9356f);
            c cVarC4 = c.c(iE3 - iE4, this.f9356f);
            mapArr[i7].put("ImageLength", cVarC3);
            mapArr[i7].put("ImageWidth", cVarC4);
            return;
        }
        c cVar6 = (c) mapArr[i7].get("ImageLength");
        c cVar7 = (c) mapArr[i7].get("ImageWidth");
        if (cVar6 == null || cVar7 == null) {
            c cVar8 = (c) mapArr[i7].get("JPEGInterchangeFormat");
            c cVar9 = (c) mapArr[i7].get("JPEGInterchangeFormatLength");
            if (cVar8 == null || cVar9 == null) {
                return;
            }
            int iE5 = cVar8.e(this.f9356f);
            int iE6 = cVar8.e(this.f9356f);
            fVar.seek(iE5);
            byte[] bArr = new byte[iE6];
            fVar.read(bArr);
            e(new b(bArr), iE5, i7);
        }
    }

    public final void x() throws Throwable {
        v(0, 5);
        v(0, 4);
        v(5, 4);
        HashMap[] mapArr = this.d;
        c cVar = (c) mapArr[1].get("PixelXDimension");
        c cVar2 = (c) mapArr[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            mapArr[0].put("ImageWidth", cVar);
            mapArr[0].put("ImageLength", cVar2);
        }
        if (mapArr[4].isEmpty() && n(mapArr[5])) {
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap();
        }
        if (!n(mapArr[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        t("ThumbnailOrientation", 0, "Orientation");
        t("ThumbnailImageLength", 0, "ImageLength");
        t("ThumbnailImageWidth", 0, "ImageWidth");
        t("ThumbnailOrientation", 5, "Orientation");
        t("ThumbnailImageLength", 5, "ImageLength");
        t("ThumbnailImageWidth", 5, "ImageWidth");
        t("Orientation", 4, "ThumbnailOrientation");
        t("ImageLength", 4, "ThumbnailImageLength");
        t("ImageWidth", 4, "ThumbnailImageWidth");
    }
}
