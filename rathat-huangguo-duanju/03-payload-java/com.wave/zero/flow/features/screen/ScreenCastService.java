package com.wave.zero.flow.features.screen;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.view.OrientationEventListener;
import com.nmmedit.protect.NativeUtil;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.conscrypt.BuildConfig;
import z.Nj;
import z.RunnableC0803so;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u0000 U2\u00020\u0001:\u0001VB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0003J)\u0010\u000e\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J%\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u0003J#\u0010%\u001a\u00020\t2\b\b\u0002\u0010#\u001a\u00020\u001c2\b\b\u0002\u0010$\u001a\u00020\u001cH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b'\u0010\u0003R\u0018\u0010*\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010=R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010I\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010FR\u0016\u0010K\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010FR\u0016\u0010M\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010FR\u0016\u0010O\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010FR\u0016\u0010Q\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010FR\u0016\u0010T\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006W"}, d2 = {"Lcom/wave/zero/flow/features/screen/ScreenCastService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", BuildConfig.FLAVOR, "onCreate", BuildConfig.FLAVOR, "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "onDestroy", "q", "f", BuildConfig.FLAVOR, "s", "bbsaicu", "(IIF)V", "Landroid/media/projection/MediaProjection;", "ayfrdqeyh", "()Landroid/media/projection/MediaProjection;", "resultCode", ScreenCastService.gmcy, BuildConfig.FLAVOR, "bfbyn", "(ILandroid/content/Intent;)Z", "bd", "()Z", "bcllp", "ayvgesiiaw", "manual", "fromProjectionCallback", "bidzel", "(ZZ)V", "bfg", "ffxhxfettt", "Landroid/media/projection/MediaProjection;", "projection", "Landroid/hardware/display/VirtualDisplay;", "fgxivodr", "Landroid/hardware/display/VirtualDisplay;", "virtualDisplay", "Landroid/media/ImageReader;", "fpekqu", "Landroid/media/ImageReader;", "imageReader", "Landroid/os/HandlerThread;", "fpistwzdj", "Landroid/os/HandlerThread;", "thread", "Landroid/os/Handler;", "frw", "Landroid/os/Handler;", "handler", "Ljava/util/concurrent/atomic/AtomicLong;", "ftrwp", "Ljava/util/concurrent/atomic/AtomicLong;", "lastFrameTime", "fubqnfu", "lastWsFrameTime", "Landroid/view/OrientationEventListener;", "futhmnkn", "Landroid/view/OrientationEventListener;", "orientationListener", "fxjvw", "I", "lastOrientation", "fxwdeqg", "actualScreenWidth", "gb", "actualScreenHeight", "gbvwwj", "screenDensity", "gcgoe", "captureWidth", "gel", "captureHeight", "gfwbnhvti", "Z", "suppressProjectionStopCallback", "ggoctv", "aatfw", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScreenCastService extends Service {

    /* JADX INFO: renamed from: ggoctv, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String gi = "投屏服务";
    private static final int gis = 2001;
    private static final String gjucylgshv = "a";
    private static final String gjxekhs = "code";
    private static final String gmcy = "data";
    private static final String gmjo = "start";
    private static final String gmkcrjkwb = "stop";
    private static final int gqo = 480;
    private static volatile boolean grcptdj;
    private static volatile boolean grnqb;
    private static volatile int gulkyzos;
    private static volatile float gv;
    private static volatile int gwznkho;
    private static Function1<? super byte[], Unit> hbf;
    private static Function0<Unit> hea;
    private static ScreenCastService hffogoyi;

    /* JADX INFO: renamed from: ffxhxfettt, reason: from kotlin metadata */
    private MediaProjection projection;

    /* JADX INFO: renamed from: fgxivodr, reason: from kotlin metadata */
    private VirtualDisplay virtualDisplay;

    /* JADX INFO: renamed from: fpekqu, reason: from kotlin metadata */
    private ImageReader imageReader;

    /* JADX INFO: renamed from: fpistwzdj, reason: from kotlin metadata */
    private HandlerThread thread;

    /* JADX INFO: renamed from: frw, reason: from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: futhmnkn, reason: from kotlin metadata */
    private OrientationEventListener orientationListener;

    /* JADX INFO: renamed from: fxwdeqg, reason: from kotlin metadata */
    private int actualScreenWidth;

    /* JADX INFO: renamed from: gb, reason: from kotlin metadata */
    private int actualScreenHeight;

    /* JADX INFO: renamed from: gbvwwj, reason: from kotlin metadata */
    private int screenDensity;

    /* JADX INFO: renamed from: gel, reason: from kotlin metadata */
    private int captureHeight;

    /* JADX INFO: renamed from: gfwbnhvti, reason: from kotlin metadata */
    private volatile boolean suppressProjectionStopCallback;

    /* JADX INFO: renamed from: ftrwp, reason: from kotlin metadata */
    private final AtomicLong lastFrameTime = new AtomicLong(0);

    /* JADX INFO: renamed from: fubqnfu, reason: from kotlin metadata */
    private final AtomicLong lastWsFrameTime = new AtomicLong(0);

    /* JADX INFO: renamed from: fxjvw, reason: from kotlin metadata */
    private int lastOrientation = -1;

    /* JADX INFO: renamed from: gcgoe, reason: from kotlin metadata */
    private int captureWidth = gqo;

    /* JADX INFO: renamed from: com.wave.zero.flow.features.screen.ScreenCastService$aatfw, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0016\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010'\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001b\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR0\u0010,\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000b\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u00103\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R(\u0010:\u001a\u0004\u0018\u0001092\b\u0010\u0011\u001a\u0004\u0018\u0001098\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0011\u0010A\u001a\u00020>8F¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010C\u001a\u00020B8\u0002X\u0082T¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010E\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bE\u0010\u001bR\u0014\u0010F\u001a\u00020B8\u0002X\u0082T¢\u0006\u0006\n\u0004\bF\u0010DR\u0014\u0010G\u001a\u00020B8\u0002X\u0082T¢\u0006\u0006\n\u0004\bG\u0010DR\u0014\u0010H\u001a\u00020B8\u0002X\u0082T¢\u0006\u0006\n\u0004\bH\u0010DR\u0014\u0010I\u001a\u00020B8\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u0010DR\u0014\u0010J\u001a\u00020B8\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u0010DR\u0014\u0010K\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bK\u0010\u001b¨\u0006L"}, d2 = {"Lcom/wave/zero/flow/features/screen/ScreenCastService$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "resultCode", "Landroid/content/Intent;", ScreenCastService.gmcy, "q", BuildConfig.FLAVOR, "aklt", "(Landroid/content/Context;ILandroid/content/Intent;I)V", "ap", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "value", "isActive", "Z", "agdkcbl", "()Z", "isPaused", "ahdpsbxig", "ajlywc", "(Z)V", Nj.KEY_QUALITY, "I", "afsjusblk", "()I", "ajquo", "(I)V", BuildConfig.FLAVOR, Nj.KEY_SCALE, "F", "afx", "()F", "ajtwyktop", "(F)V", Nj.KEY_FPS, "aatfw", "ahf", "Lkotlin/Function1;", BuildConfig.FLAVOR, "onFrame", "Lkotlin/jvm/functions/Function1;", "adwzbugqk", "()Lkotlin/jvm/functions/Function1;", "aitdjevuve", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "onProjectionLost", "Lkotlin/jvm/functions/Function0;", "afiwz", "()Lkotlin/jvm/functions/Function0;", "ajdxikfuw", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/wave/zero/flow/features/screen/ScreenCastService;", "instance", "Lcom/wave/zero/flow/features/screen/ScreenCastService;", "acgpossk", "()Lcom/wave/zero/flow/features/screen/ScreenCastService;", BuildConfig.FLAVOR, "abwuff", "()J", "frameIntervalMs", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", "NOTIF_ID", "EXTRA_ACTION", "EXTRA_CODE", "EXTRA_DATA", "ACTION_START", "ACTION_STOP", "BASE_WIDTH", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void anhzavru(Companion companion, Context context, int i, Intent intent, int i2, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                i2 = 60;
            }
            companion.aklt(context, i, intent, i2);
        }

        public final int aatfw() {
            return ScreenCastService.gwznkho;
        }

        public final long abwuff() {
            return 1000 / ((long) RangesKt.coerceIn(aatfw(), 5, 30));
        }

        public final ScreenCastService acgpossk() {
            return ScreenCastService.hffogoyi;
        }

        public final Function1<byte[], Unit> adwzbugqk() {
            return ScreenCastService.hbf;
        }

        public final Function0<Unit> afiwz() {
            return ScreenCastService.hea;
        }

        public final int afsjusblk() {
            return ScreenCastService.gulkyzos;
        }

        public final float afx() {
            return ScreenCastService.gv;
        }

        public final boolean agdkcbl() {
            return ScreenCastService.grcptdj;
        }

        public final boolean ahdpsbxig() {
            return ScreenCastService.grnqb;
        }

        public final void ahf(int i) {
            ScreenCastService.gwznkho = i;
        }

        public final void aitdjevuve(Function1<? super byte[], Unit> function1) {
            ScreenCastService.hbf = function1;
        }

        public final void ajdxikfuw(Function0<Unit> function0) {
            ScreenCastService.hea = function0;
        }

        public final void ajlywc(boolean z2) {
            ScreenCastService.grnqb = z2;
        }

        public final void ajquo(int i) {
            ScreenCastService.gulkyzos = i;
        }

        public final void ajtwyktop(float f) {
            ScreenCastService.gv = f;
        }

        public final void aklt(Context context, int resultCode, Intent data, int q) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            Intent intent = new Intent(context, (Class<?>) ScreenCastService.class);
            intent.putExtra(ScreenCastService.gjucylgshv, "start");
            intent.putExtra(ScreenCastService.gjxekhs, resultCode);
            intent.putExtra(ScreenCastService.gmcy, data);
            ajquo(q);
            if (Build.VERSION.SDK_INT >= 26) {
                context.startForegroundService(intent);
            } else {
                context.startService(intent);
            }
        }

        public final void ap(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            ScreenCastService.grcptdj = false;
            ajlywc(false);
            aitdjevuve(null);
            Intent intent = new Intent(context, (Class<?>) ScreenCastService.class);
            intent.putExtra(ScreenCastService.gjucylgshv, "stop");
            context.startService(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/wave/zero/flow/features/screen/ScreenCastService$abwuff", "Landroid/view/OrientationEventListener;", BuildConfig.FLAVOR, "orientation", BuildConfig.FLAVOR, "onOrientationChanged", "(I)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class abwuff extends OrientationEventListener {
        public abwuff() {
            super(ScreenCastService.this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void abwuff(ScreenCastService screenCastService) {
            screenCastService.bd();
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int orientation) {
            int i;
            if (orientation == -1 || (i = ((orientation + 45) % 360) / 90) == ScreenCastService.this.lastOrientation || !ScreenCastService.INSTANCE.agdkcbl()) {
                return;
            }
            ScreenCastService.this.lastOrientation = i;
            ScreenCastService.this.ayvgesiiaw();
            Handler handler = ScreenCastService.this.handler;
            if (handler != null) {
                handler.post(new RunnableC0803so(ScreenCastService.this, 1));
            }
        }
    }

    static {
        NativeUtil.classesInit0(55);
        INSTANCE = new Companion(null);
        gulkyzos = 60;
        gv = 0.7f;
        gwznkho = 15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void ayvgesiiaw();

    private final native void bcllp();

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean bd();

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void bej(ScreenCastService screenCastService, ImageReader imageReader);

    private final native boolean bfbyn(int resultCode, Intent data);

    private final native void bfg();

    private final native void bidzel(boolean manual, boolean fromProjectionCallback);

    public static /* synthetic */ void bjbfx(ScreenCastService screenCastService, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z2 = false;
        }
        if ((i & 2) != 0) {
            z3 = false;
        }
        screenCastService.bidzel(z2, z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void bjszptugg(ScreenCastService screenCastService);

    public final native MediaProjection ayfrdqeyh();

    public final native void bbsaicu(int q, int f, float s);

    @Override // android.app.Service
    public native IBinder onBind(Intent intent);

    @Override // android.app.Service
    public native void onCreate();

    @Override // android.app.Service
    public native void onDestroy();

    @Override // android.app.Service
    public native int onStartCommand(Intent intent, int flags, int startId);
}
