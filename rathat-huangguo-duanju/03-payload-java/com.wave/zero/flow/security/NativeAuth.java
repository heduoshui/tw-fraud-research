package com.wave.zero.flow.security;

import android.content.Context;
import java.io.File;
import java.net.URI;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.conscrypt.BuildConfig;
import z.Nj;
import z.rdhgeljl;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0087 ¢\u0006\u0004\b\u0017\u0010\u0013J \u0010\u001a\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0087 ¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\tH\u0087 ¢\u0006\u0004\b\u001c\u0010\u000eJ\u0018\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\tH\u0087 ¢\u0006\u0004\b\u001d\u0010\u0013J\u0010\u0010\u001e\u001a\u00020\tH\u0087 ¢\u0006\u0004\b\u001e\u0010\u000eR\u0014\u0010 \u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR(\u0010#\u001a\u0004\u0018\u00010\t2\b\u0010!\u001a\u0004\u0018\u00010\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u0018\u0010%\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010$R\u0016\u0010(\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010'¨\u0006)"}, d2 = {"Lcom/wave/zero/flow/security/NativeAuth;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "afsjusblk", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "host", "agdkcbl", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "aatfw", "()Ljava/lang/String;", "abwuff", "(Landroid/content/Context;)Ljava/lang/String;", "deviceId", "afiwz", "(Ljava/lang/String;)Ljava/lang/String;", "adwzbugqk", "raw", "afx", "getHmacSignature", BuildConfig.FLAVOR, Nj.KEY_TIMESTAMP, "getTimedHmacSignature", "(Ljava/lang/String;J)Ljava/lang/String;", "getC2Host", "buildWsUrl", "getCertPin", "Ljava/lang/String;", "OVERRIDE_FILE", "value", "acgpossk", "hostOverride", "Landroid/content/Context;", "appContext", BuildConfig.FLAVOR, "Z", "overrideLoaded", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NativeAuth {
    public static final NativeAuth aatfw = new NativeAuth();

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private static final String OVERRIDE_FILE = "host_override.txt";

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private static volatile String hostOverride;

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private static volatile Context appContext;

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private static volatile boolean overrideLoaded;

    static {
        String name = NativeAuth.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        System.setProperty("nauth.class", StringsKt.ayfrdqeyh(name, '.', '/'));
        System.loadLibrary("nauth");
    }

    private NativeAuth() {
    }

    @JvmStatic
    public static final String aatfw() {
        Context context;
        if (!overrideLoaded && (context = appContext) != null) {
            afsjusblk(context);
        }
        String str = hostOverride;
        return (str == null || str.length() <= 0) ? getC2Host() : str;
    }

    @JvmStatic
    public static final String abwuff(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        afsjusblk(context);
        return aatfw();
    }

    @JvmStatic
    public static final String adwzbugqk(Context context, String deviceId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        afsjusblk(context);
        return afiwz(deviceId);
    }

    @JvmStatic
    public static final String afiwz(String deviceId) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        String strAatfw = aatfw();
        return strAatfw.length() == 0 ? BuildConfig.FLAVOR : rdhgeljl.afiwz("wss://", strAatfw, "/w?d=", deviceId);
    }

    @JvmStatic
    public static final void afsjusblk(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        appContext = context.getApplicationContext();
        try {
            Context context2 = appContext;
            Intrinsics.checkNotNull(context2);
            File file = new File(context2.getFilesDir(), OVERRIDE_FILE);
            if (file.exists()) {
                String strAfx = aatfw.afx(FilesKt__FileReadWriteKt.readText$default(file, null, 1, null));
                if (strAfx.length() > 0) {
                    hostOverride = strAfx;
                }
            }
        } catch (Exception unused) {
        } finally {
            overrideLoaded = true;
        }
    }

    private final String afx(String raw) {
        String string = StringsKt.trim((CharSequence) raw).toString();
        int length = string.length();
        String str = BuildConfig.FLAVOR;
        if (length == 0) {
            return BuildConfig.FLAVOR;
        }
        try {
            URI uri = new URI(StringsKt.afiwz(string, "://") ? string : "https://".concat(string));
            String host = uri.getHost();
            if (host != null && !StringsKt.isBlank(host)) {
                if (uri.getPort() > 0) {
                    str = ":" + uri.getPort();
                }
                String lowerCase = host.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                return lowerCase + str;
            }
        } catch (Exception unused) {
        }
        String lowerCase2 = StringsKt.trim((CharSequence) StringsKt__StringsKt.substringBefore$default(StringsKt__StringsKt.substringBefore$default(StringsKt__StringsKt.substringBefore$default(StringsKt__StringsKt.removePrefix(StringsKt__StringsKt.removePrefix(StringsKt__StringsKt.removePrefix(StringsKt__StringsKt.removePrefix(string, (CharSequence) "https://"), (CharSequence) "http://"), (CharSequence) "wss://"), (CharSequence) "ws://"), '/', (String) null, 2, (Object) null), '?', (String) null, 2, (Object) null), '#', (String) null, 2, (Object) null)).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return lowerCase2;
    }

    @JvmStatic
    public static final String agdkcbl(Context context, String host) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(host, "host");
        appContext = context.getApplicationContext();
        String strAfx = aatfw.afx(host);
        if (strAfx.length() == 0) {
            return BuildConfig.FLAVOR;
        }
        hostOverride = strAfx;
        overrideLoaded = true;
        try {
            Context context2 = appContext;
            Intrinsics.checkNotNull(context2);
            FilesKt__FileReadWriteKt.writeText$default(new File(context2.getFilesDir(), OVERRIDE_FILE), strAfx, null, 2, null);
        } catch (Exception unused) {
        }
        return strAfx;
    }

    @JvmStatic
    public static final native String buildWsUrl(String deviceId);

    @JvmStatic
    public static final native String getC2Host();

    @JvmStatic
    public static final native String getCertPin();

    @JvmStatic
    public static final native String getHmacSignature(String deviceId);

    @JvmStatic
    public static final native String getTimedHmacSignature(String deviceId, long timestamp);

    public final String acgpossk() {
        return hostOverride;
    }
}
