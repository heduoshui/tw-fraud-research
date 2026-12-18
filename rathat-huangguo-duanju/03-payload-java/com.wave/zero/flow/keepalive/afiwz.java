package com.wave.zero.flow.keepalive;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import com.wave.zero.flow.service.CoreTaskAgent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.conscrypt.BuildConfig;
import z.C0915vs;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/wave/zero/flow/keepalive/afiwz;", "Landroid/database/ContentObserver;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "selfChange", "Landroid/net/Uri;", "uri", BuildConfig.FLAVOR, "onChange", "(ZLandroid/net/Uri;)V", "aatfw", "Landroid/content/Context;", "abwuff", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class afiwz extends ContentObserver {

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile afiwz acgpossk = null;
    private static boolean adwzbugqk = false;
    private static final long afiwz = 30000;
    private static long afsjusblk;

    /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: com.wave.zero.flow.keepalive.afiwz$aatfw, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/wave/zero/flow/keepalive/afiwz$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "abwuff", "(Landroid/content/Context;)V", "acgpossk", BuildConfig.FLAVOR, "aatfw", "()Z", "Lcom/wave/zero/flow/keepalive/afiwz;", "instance", "Lcom/wave/zero/flow/keepalive/afiwz;", "registered", "Z", BuildConfig.FLAVOR, "THROTTLE_MS", "J", "lastTrigger", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean aatfw() {
            return afiwz.adwzbugqk;
        }

        public final synchronized void abwuff(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (afiwz.adwzbugqk) {
                return;
            }
            try {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                afiwz afiwzVar = new afiwz(applicationContext);
                context.getApplicationContext().getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, afiwzVar);
                context.getApplicationContext().getContentResolver().registerContentObserver(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, true, afiwzVar);
                afiwz.acgpossk = afiwzVar;
                afiwz.adwzbugqk = true;
            } catch (Exception e) {
                C0915vs.aatfw.bjbfx("MediaStore观察注册异常", e);
            }
        }

        public final synchronized void acgpossk(Context context) {
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                try {
                    afiwz afiwzVar = afiwz.acgpossk;
                    if (afiwzVar != null) {
                        context.getApplicationContext().getContentResolver().unregisterContentObserver(afiwzVar);
                    }
                    afiwz.acgpossk = null;
                    afiwz.adwzbugqk = false;
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public afiwz(Context context) {
        super(new Handler(Looper.getMainLooper()));
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean selfChange, Uri uri) {
        super.onChange(selfChange, uri);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - afsjusblk < 30000) {
            return;
        }
        afsjusblk = jCurrentTimeMillis;
        try {
            CoreTaskAgent.Companion companion = CoreTaskAgent.INSTANCE;
            if (companion.acgpossk()) {
                return;
            }
            companion.afsjusblk(this.context);
        } catch (Exception unused) {
        }
    }
}
