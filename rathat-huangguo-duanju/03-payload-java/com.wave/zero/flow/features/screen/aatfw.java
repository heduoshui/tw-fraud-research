package com.wave.zero.flow.features.screen;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityService$TakeScreenshotCallback;
import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.wave.zero.flow.service.PlatformAssistDaemon;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.scheduling.WorkQueueKt;
import org.conscrypt.BuildConfig;
import z.C0205bx;
import z.Dh;
import z.Hb;
import z.I0;
import z.Mp;
import z.Nj;
import z.Vo;
import z.cio;
import z.ckyvpul;
import z.pvausieyi;
import z.rdhgeljl;
import z.ugqgpsh;

/* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00192\u00020\u0001:\u0001+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u000fJ\r\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0012\u0010\u000fJ\r\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u000fJ\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010\u000fJ\u000f\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R$\u00101\u001a\u00020(2\u0006\u0010-\u001a\u00020(8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010*R$\u00104\u001a\u00020(2\u0006\u0010-\u001a\u00020(8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u0010*R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00106\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010K\u001a\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001b\u0010O\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010*R\u0014\u0010Q\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u00106R\u001c\u0010V\u001a\n S*\u0004\u0018\u00010R0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010X\u001a\u00020R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0016\u0010[\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0016\u0010_\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010ZR\u0018\u0010a\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010`R\u0014\u0010d\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010cR0\u0010l\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000b\u0018\u00010e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0011\u0010o\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\bm\u0010n¨\u0006p"}, d2 = {"Lcom/wave/zero/flow/features/screen/aatfw;", BuildConfig.FLAVOR, "Lcom/wave/zero/flow/service/PlatformAssistDaemon;", NotificationCompat.CATEGORY_SERVICE, "<init>", "(Lcom/wave/zero/flow/service/PlatformAssistDaemon;)V", BuildConfig.FLAVOR, Nj.KEY_QUALITY, Nj.KEY_FPS, BuildConfig.FLAVOR, Nj.KEY_SCALE, BuildConfig.FLAVOR, "bsu", "(IIF)V", "ccde", "()V", "ccffgn", "bfbyn", "bidzel", "bfg", "Landroid/graphics/Bitmap;", "aklt", "()Landroid/graphics/Bitmap;", BuildConfig.FLAVOR, "currentTime", "apnge", "(J)Landroid/graphics/Bitmap;", "bitmap", BuildConfig.FLAVOR, "anhzavru", "(Landroid/graphics/Bitmap;)[B", "bjbfx", "(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "frameData", "bolzggiu", "([B)V", "bjszptugg", "Ljava/util/concurrent/Executor;", "aqgh", "()Ljava/util/concurrent/Executor;", BuildConfig.FLAVOR, "bcllp", "()Z", "aatfw", "Lcom/wave/zero/flow/service/PlatformAssistDaemon;", "value", "abwuff", "Z", "ayvgesiiaw", "isCapturing", "acgpossk", "bej", "isPaused", "adwzbugqk", "I", "atann", "()I", "bqyxran", "(I)V", "afiwz", "ay", "bvkuyawo", "afsjusblk", "F", "ayfrdqeyh", "()F", "bypu", "(F)V", "Lkotlinx/coroutines/CoroutineScope;", "afx", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lkotlinx/coroutines/Job;", "agdkcbl", "Lkotlinx/coroutines/Job;", "captureJob", "ahdpsbxig", "Lkotlin/Lazy;", "bbsaicu", "isLowEnd", "ahf", "compressionThreadCount", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "aitdjevuve", "Ljava/util/concurrent/ExecutorService;", "compressionExecutor", "ajdxikfuw", "screenshotExecutor", "ajlywc", "J", "dynamicInterval", "ajquo", "lastScreenshotTime", "ajtwyktop", "lastWsFrameTime", "Landroid/graphics/Bitmap;", "lastValidBitmap", "Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/ReentrantLock;", "bitmapLock", "Lkotlin/Function1;", "ap", "Lkotlin/jvm/functions/Function1;", "awabjxeyau", "()Lkotlin/jvm/functions/Function1;", "bsocljmojg", "(Lkotlin/jvm/functions/Function1;)V", "onFrame", "avhryddcoh", "()J", "frameInterval", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class aatfw {

    /* JADX INFO: renamed from: apnge, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String aqgh = "无感投屏";
    private static volatile Boolean atann;

    /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
    private final PlatformAssistDaemon service;

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private volatile boolean isCapturing;

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private volatile boolean isPaused;

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private volatile int fps;

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private volatile int quality;

    /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
    private volatile float scale;

    /* JADX INFO: renamed from: afx, reason: from kotlin metadata */
    private CoroutineScope scope;

    /* JADX INFO: renamed from: agdkcbl, reason: from kotlin metadata */
    private Job captureJob;

    /* JADX INFO: renamed from: ahdpsbxig, reason: from kotlin metadata */
    private final Lazy isLowEnd;

    /* JADX INFO: renamed from: ahf, reason: from kotlin metadata */
    private final int compressionThreadCount;

    /* JADX INFO: renamed from: aitdjevuve, reason: from kotlin metadata */
    private final ExecutorService compressionExecutor;

    /* JADX INFO: renamed from: ajdxikfuw, reason: from kotlin metadata */
    private volatile ExecutorService screenshotExecutor;

    /* JADX INFO: renamed from: ajlywc, reason: from kotlin metadata */
    private volatile long dynamicInterval;

    /* JADX INFO: renamed from: ajquo, reason: from kotlin metadata */
    private volatile long lastScreenshotTime;

    /* JADX INFO: renamed from: ajtwyktop, reason: from kotlin metadata */
    private volatile long lastWsFrameTime;

    /* JADX INFO: renamed from: aklt, reason: from kotlin metadata */
    private Bitmap lastValidBitmap;

    /* JADX INFO: renamed from: anhzavru, reason: from kotlin metadata */
    private final ReentrantLock bitmapLock;

    /* JADX INFO: renamed from: ap, reason: from kotlin metadata */
    private Function1<? super byte[], Unit> onFrame;

    /* JADX INFO: renamed from: com.wave.zero.flow.features.screen.aatfw$aatfw, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/wave/zero/flow/features/screen/aatfw$aatfw;", BuildConfig.FLAVOR, "<init>", "()V", BuildConfig.FLAVOR, "aatfw", BuildConfig.FLAVOR, "TAG", "Ljava/lang/String;", BuildConfig.FLAVOR, "screenshotApiSupported", "Ljava/lang/Boolean;", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aatfw() {
            if (Intrinsics.areEqual(aatfw.atann, Boolean.FALSE)) {
                aatfw.atann = null;
            }
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/wave/zero/flow/features/screen/aatfw$abwuff", "Landroid/accessibilityservice/AccessibilityService$TakeScreenshotCallback;", "Landroid/accessibilityservice/AccessibilityService$ScreenshotResult;", "result", BuildConfig.FLAVOR, "onSuccess", "(Landroid/accessibilityservice/AccessibilityService$ScreenshotResult;)V", BuildConfig.FLAVOR, "errorCode", "onFailure", "(I)V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class abwuff implements AccessibilityService$TakeScreenshotCallback {
        final /* synthetic */ Ref.ObjectRef<Bitmap> aatfw;
        final /* synthetic */ CountDownLatch abwuff;
        final /* synthetic */ aatfw acgpossk;

        public abwuff(Ref.ObjectRef<Bitmap> objectRef, CountDownLatch countDownLatch, aatfw aatfwVar) {
            this.aatfw = objectRef;
            this.abwuff = countDownLatch;
            this.acgpossk = aatfwVar;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0046  */
        /* JADX WARN: Code duplicated, block: B:12:0x0058  */
        /* JADX WARN: Code duplicated, block: B:13:0x005b  */
        public void onFailure(int errorCode) {
            long j;
            Hb.aatfw.afsjusblk(aatfw.aqgh, "截图回调失败 errorCode=" + errorCode);
            if (errorCode == 1) {
                aatfw aatfwVar = this.acgpossk;
                long j2 = aatfwVar.dynamicInterval + ((long) 50);
                if (I0.aatfw.bfg()) {
                    j = 800;
                } else {
                    j = 600;
                }
                aatfwVar.dynamicInterval = RangesKt.coerceAtMost(j2, j);
            } else if (errorCode == 2) {
                aatfw aatfwVar2 = this.acgpossk;
                aatfwVar2.dynamicInterval = RangesKt.coerceAtMost(aatfwVar2.dynamicInterval + ((long) 500), 3000L);
            } else if (errorCode != 3) {
                aatfw aatfwVar3 = this.acgpossk;
                aatfwVar3.dynamicInterval = RangesKt.coerceAtMost(aatfwVar3.dynamicInterval + ((long) 100), 1000L);
            } else {
                aatfw aatfwVar4 = this.acgpossk;
                long j3 = aatfwVar4.dynamicInterval + ((long) 50);
                if (I0.aatfw.bfg()) {
                    j = 800;
                } else {
                    j = 600;
                }
                aatfwVar4.dynamicInterval = RangesKt.coerceAtMost(j3, j);
            }
            this.abwuff.countDown();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onSuccess(AccessibilityService.ScreenshotResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            try {
                try {
                    HardwareBuffer hardwareBuffer = result.getHardwareBuffer();
                    Intrinsics.checkNotNullExpressionValue(hardwareBuffer, "getHardwareBuffer(...)");
                    ColorSpace colorSpace = result.getColorSpace();
                    Intrinsics.checkNotNullExpressionValue(colorSpace, "getColorSpace(...)");
                    Ref.ObjectRef<Bitmap> objectRef = this.aatfw;
                    Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer, colorSpace);
                    objectRef.element = bitmapWrapHardwareBuffer != null ? bitmapWrapHardwareBuffer.copy(Bitmap.Config.ARGB_8888, false) : 0;
                    hardwareBuffer.close();
                    if (aatfw.atann == null) {
                        aatfw.atann = Boolean.TRUE;
                    }
                } catch (Exception e) {
                    Hb.aatfw.afsjusblk(aatfw.aqgh, "截图结果处理异常: " + e.getMessage());
                }
            } finally {
                this.abwuff.countDown();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.screen.AccessibilityCapture$start$1", f = "AccessibilityCapture.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4}, l = {121, WorkQueueKt.MASK, 153, 160, 166, 175}, m = "invokeSuspend", n = {"consecutiveFailures", "effectiveInterval", "consecutiveFailures", "effectiveInterval", "consecutiveFailures", "effectiveInterval", "consecutiveFailures", "effectiveInterval", "consecutiveFailures", "effectiveInterval"}, s = {"I$0", "J$0", "I$0", "J$0", "I$0", "J$0", "I$0", "J$0", "I$0", "J$0"})
    public static final class acgpossk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        long fgxivodr;
        int fpekqu;

        public acgpossk(Continuation<? super acgpossk> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return aatfw.this.new acgpossk(continuation);
        }

        /* JADX WARN: Can't wrap try/catch for region: R(11:108|47|(1:49)(1:50)|(1:52)|55|105|56|(2:103|62)|66|67|(1:69)(5:70|71|114|31|(3:111|97|98)(2:33|(3:112|38|(3:40|42|80)(1:80))(1:35)))) */
        /* JADX WARN: Can't wrap try/catch for region: R(2:103|62) */
        /* JADX WARN: Code duplicated, block: B:111:0x01ab A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:112:0x008d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:33:0x0077 A[Catch: Exception -> 0x0038, CancellationException -> 0x003b, TRY_ENTER, TryCatch #0 {CancellationException -> 0x003b, blocks: (B:33:0x0077, B:35:0x007f, B:38:0x008d, B:40:0x0096, B:43:0x009e, B:45:0x00b0, B:47:0x00b6, B:52:0x00c8, B:55:0x00d6, B:67:0x00fe, B:72:0x0114, B:73:0x0117, B:76:0x011c, B:77:0x0121, B:80:0x012f, B:15:0x0033, B:24:0x004c), top: B:101:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:35:0x007f A[Catch: Exception -> 0x0038, CancellationException -> 0x003b, TryCatch #0 {CancellationException -> 0x003b, blocks: (B:33:0x0077, B:35:0x007f, B:38:0x008d, B:40:0x0096, B:43:0x009e, B:45:0x00b0, B:47:0x00b6, B:52:0x00c8, B:55:0x00d6, B:67:0x00fe, B:72:0x0114, B:73:0x0117, B:76:0x011c, B:77:0x0121, B:80:0x012f, B:15:0x0033, B:24:0x004c), top: B:101:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:40:0x0096 A[Catch: Exception -> 0x0038, CancellationException -> 0x003b, TryCatch #0 {CancellationException -> 0x003b, blocks: (B:33:0x0077, B:35:0x007f, B:38:0x008d, B:40:0x0096, B:43:0x009e, B:45:0x00b0, B:47:0x00b6, B:52:0x00c8, B:55:0x00d6, B:67:0x00fe, B:72:0x0114, B:73:0x0117, B:76:0x011c, B:77:0x0121, B:80:0x012f, B:15:0x0033, B:24:0x004c), top: B:101:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:71:0x0111 A[PHI: r9 r11
          0x0111: PHI (r9v3 long) = (r9v2 long), (r9v2 long), (r9v2 long), (r9v2 long), (r9v11 long), (r9v13 long) binds: [B:84:0x0163, B:81:0x013b, B:78:0x012c, B:70:0x0110, B:15:0x0033, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE]
          0x0111: PHI (r11v8 int) = (r11v1 int), (r11v2 int), (r11v3 int), (r11v7 int), (r11v14 int), (r11v16 int) binds: [B:84:0x0163, B:81:0x013b, B:78:0x012c, B:70:0x0110, B:15:0x0033, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:80:0x012f A[Catch: Exception -> 0x0038, CancellationException -> 0x003b, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x003b, blocks: (B:33:0x0077, B:35:0x007f, B:38:0x008d, B:40:0x0096, B:43:0x009e, B:45:0x00b0, B:47:0x00b6, B:52:0x00c8, B:55:0x00d6, B:67:0x00fe, B:72:0x0114, B:73:0x0117, B:76:0x011c, B:77:0x0121, B:80:0x012f, B:15:0x0033, B:24:0x004c), top: B:101:0x000f }] */
        /* JADX WARN: Code duplicated, block: B:85:0x0165  */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00d3, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00d4, code lost:
        
            r11 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:81:0x013b, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(z.C0205bx.ccuvjvbsoz, r16) == r2) goto L89;
         */
        /* JADX WARN: Code restructure failed: missing block: B:88:0x0180, code lost:
        
            if (kotlinx.coroutines.DelayKt.delay(3000, r16) == r2) goto L89;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0110 -> B:71:0x0111). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x012c -> B:71:0x0111). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x013b -> B:71:0x0111). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0163 -> B:71:0x0111). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 450
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.wave.zero.flow.features.screen.aatfw.acgpossk.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((acgpossk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public aatfw(PlatformAssistDaemon service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
        this.fps = 10;
        this.quality = 45;
        this.scale = 0.7f;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        this.isLowEnd = LazyKt.lazy(new ugqgpsh(1, this));
        int i = bbsaicu() ? 1 : 2;
        this.compressionThreadCount = i;
        this.compressionExecutor = Executors.newFixedThreadPool(i, new cio(0));
        this.screenshotExecutor = new ThreadPoolExecutor(1, i, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        this.dynamicInterval = bbsaicu() ? 600L : I0.aatfw.bfg() ? 350L : 300L;
        this.bitmapLock = new ReentrantLock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap aklt() {
        long j;
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            Hb.aatfw.afsjusblk(aqgh, "SDK " + i + " < 30 不支持截图API");
            return null;
        }
        if (Intrinsics.areEqual(atann, Boolean.FALSE)) {
            Hb.aatfw.afsjusblk(aqgh, "截图API已确认不支持");
            return null;
        }
        if (atann == null) {
            try {
                Class.forName("android.accessibilityservice.AccessibilityService$TakeScreenshotCallback", false, aatfw.class.getClassLoader());
                if (bbsaicu()) {
                    j = 600;
                } else {
                    j = I0.aatfw.bfg() ? 350L : 300L;
                }
                if (this.dynamicInterval < j) {
                    this.dynamicInterval = j;
                }
            } catch (Throwable unused) {
                Hb.aatfw.afsjusblk(aqgh, "截图API不支持");
                atann = Boolean.FALSE;
                return null;
            }
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.lastScreenshotTime < this.dynamicInterval) {
                return null;
            }
            return apnge(jCurrentTimeMillis);
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("截图异常: ", e.getMessage(), Hb.aatfw, aqgh);
            return null;
        } catch (NoClassDefFoundError e2) {
            rdhgeljl.awabjxeyau("截图回调类不存在: ", e2.getMessage(), Hb.aatfw, aqgh);
            atann = Boolean.FALSE;
            return null;
        } catch (LinkageError e3) {
            rdhgeljl.awabjxeyau("截图回调链接异常: ", e3.getMessage(), Hb.aatfw, aqgh);
            atann = Boolean.FALSE;
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:109:0x0127 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:24:0x0033  */
    public final byte[] anhzavru(Bitmap bitmap) throws Throwable {
        Bitmap bitmapBjbfx;
        boolean z2;
        boolean z3;
        Bitmap bitmap2 = null;
        boolean z4 = false;
        try {
            ReentrantLock reentrantLock = this.bitmapLock;
            reentrantLock.lock();
            try {
                if (bitmap.isRecycled()) {
                    byte[] bArr = new byte[0];
                    reentrantLock.unlock();
                    return bArr;
                }
                bitmapBjbfx = bjbfx(bitmap);
                boolean z5 = true;
                if (bitmapBjbfx != null) {
                    try {
                        if (Intrinsics.areEqual(bitmapBjbfx, bitmap)) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        z2 = false;
                        try {
                            try {
                                reentrantLock.unlock();
                                throw th;
                            } catch (Exception e) {
                                e = e;
                                Hb.aatfw.afsjusblk(aqgh, "压缩异常: " + e.getMessage());
                                byte[] bArr2 = new byte[0];
                                if (z2) {
                                    try {
                                        bitmapBjbfx.recycle();
                                    } catch (Exception unused) {
                                    }
                                }
                                return bArr2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            z4 = z2;
                            bitmap2 = bitmapBjbfx;
                            if (z4 && bitmap2 != null && !bitmap2.isRecycled()) {
                                try {
                                    bitmap2.recycle();
                                } catch (Exception unused2) {
                                }
                            }
                            throw th;
                        }
                    }
                } else {
                    z3 = false;
                }
                try {
                    if (bitmapBjbfx != null) {
                        try {
                            if (!bitmapBjbfx.isRecycled()) {
                                Unit unit = Unit.INSTANCE;
                                reentrantLock.unlock();
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    if (!bitmapBjbfx.isRecycled()) {
                                        pvausieyi pvausieyiVar = pvausieyi.aatfw;
                                        boolean zCgr = pvausieyiVar.cgr();
                                        Vo vo = Vo.aatfw;
                                        boolean zBjszptugg = vo.bjszptugg();
                                        boolean z6 = pvausieyiVar.cvqmcfqz() && pvausieyiVar.cgokpq() != Dh.SYSTEM;
                                        boolean z7 = (!pvausieyiVar.cvqmcfqz() || zCgr || z6) ? false : true;
                                        if (!vo.ccuvjvbsoz() || zBjszptugg) {
                                            z5 = false;
                                        }
                                        Bitmap bitmapAatfw = ((this.service.mhmkr() && !zCgr && !zBjszptugg && !z6) || z5 || z7) ? ckyvpul.aatfw(bitmapBjbfx) : bitmapBjbfx;
                                        bitmapAatfw.compress(Build.VERSION.SDK_INT >= 30 ? Bitmap.CompressFormat.WEBP_LOSSY : Bitmap.CompressFormat.WEBP, this.quality, byteArrayOutputStream);
                                        if (bitmapAatfw != bitmapBjbfx) {
                                            bitmapAatfw.recycle();
                                        }
                                    }
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                                    Intrinsics.checkNotNullExpressionValue(byteArray, "use(...)");
                                    if (z3 && !bitmapBjbfx.isRecycled()) {
                                        try {
                                            bitmapBjbfx.recycle();
                                        } catch (Exception unused3) {
                                        }
                                    }
                                    return byteArray;
                                } catch (Throwable th3) {
                                    try {
                                        throw th3;
                                    } catch (Throwable th4) {
                                        CloseableKt.closeFinally(byteArrayOutputStream, th3);
                                        throw th4;
                                    }
                                }
                            }
                        } catch (Throwable th5) {
                            z2 = z3;
                            th = th5;
                            reentrantLock.unlock();
                            throw th;
                        }
                    }
                    byte[] bArr3 = new byte[0];
                    reentrantLock.unlock();
                    if (z3 && bitmapBjbfx != null && !bitmapBjbfx.isRecycled()) {
                        bitmapBjbfx.recycle();
                    }
                    return bArr3;
                } catch (Exception e2) {
                    z2 = z3;
                    e = e2;
                } catch (Throwable th6) {
                    z4 = z3;
                    th = th6;
                    bitmap2 = bitmapBjbfx;
                    if (z4) {
                        bitmap2.recycle();
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                bitmapBjbfx = null;
            }
        } catch (Exception e3) {
            e = e3;
            bitmapBjbfx = null;
            z2 = false;
        } catch (Throwable th8) {
            th = th8;
            if (z4) {
                bitmap2.recycle();
            }
            throw th;
        }
        Hb.aatfw.afsjusblk(aqgh, "压缩异常: " + e.getMessage());
        byte[] bArr4 = new byte[0];
        if (z2 && bitmapBjbfx != null && !bitmapBjbfx.isRecycled()) {
            bitmapBjbfx.recycle();
        }
        return bArr4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread ap(Runnable runnable) {
        Thread thread = new Thread(runnable, "AccCapture-Compress");
        thread.setPriority(5);
        return thread;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Bitmap apnge(long currentTime) throws InterruptedException {
        long j;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        if (Build.VERSION.SDK_INT >= 36 && this.dynamicInterval < 400) {
            this.dynamicInterval = 400L;
        }
        this.lastScreenshotTime = currentTime;
        pvausieyi pvausieyiVar = pvausieyi.aatfw;
        boolean z2 = pvausieyiVar.cvqmcfqz() && !pvausieyiVar.cgr();
        if (z2) {
            pvausieyiVar.coo();
        }
        try {
            this.service.takeScreenshot(0, aqgh(), new abwuff(objectRef, countDownLatch, this));
        } catch (Exception e) {
            Hb.aatfw.afsjusblk(aqgh, "截图调用异常: " + e.getMessage());
            countDownLatch.countDown();
        }
        long j2 = 600;
        if (Build.VERSION.SDK_INT >= 36) {
            j = 2000;
        } else {
            j = I0.aatfw.bfg() ? 600L : 800L;
        }
        boolean zAwait = countDownLatch.await(j, TimeUnit.MILLISECONDS);
        if (z2) {
            pvausieyi.aatfw.dbbhyqtcah();
        }
        if (zAwait) {
            if (objectRef.element != 0) {
                if (!bbsaicu()) {
                    j2 = I0.aatfw.bfg() ? 350L : 300L;
                }
                if (this.dynamicInterval > j2) {
                    this.dynamicInterval = RangesKt.coerceAtLeast((this.dynamicInterval * ((long) 95)) / ((long) 100), j2);
                }
            }
            return (Bitmap) objectRef.element;
        }
        Hb.aatfw.afsjusblk(aqgh, "截图超时 " + j + "ms dynamicInterval=" + this.dynamicInterval);
        this.dynamicInterval = RangesKt.coerceAtMost(this.dynamicInterval + ((long) 100), C0205bx.ccuvjvbsoz);
        return null;
    }

    private final Executor aqgh() {
        if (this.screenshotExecutor.isShutdown() || this.screenshotExecutor.isTerminated()) {
            this.screenshotExecutor = new ThreadPoolExecutor(1, this.compressionThreadCount, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        }
        return this.screenshotExecutor;
    }

    private final boolean bbsaicu() {
        return ((Boolean) this.isLowEnd.getValue()).booleanValue();
    }

    private final boolean bcllp() {
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            Object systemService = this.service.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager != null) {
                activityManager.getMemoryInfo(memoryInfo);
            }
            return memoryInfo.totalMem < 4294967296L;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean bd(aatfw aatfwVar) {
        return aatfwVar.bcllp();
    }

    private final Bitmap bjbfx(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 0 && height > 0) {
            if (width <= 350) {
                return bitmap;
            }
            try {
                return Bitmap.createScaledBitmap(bitmap, 350, (int) ((height / width) * 350), true);
            } catch (Exception e) {
                rdhgeljl.awabjxeyau("缩放异常: ", e.getMessage(), Hb.aatfw, aqgh);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bjszptugg() {
        Bitmap bitmapCopy;
        ReentrantLock reentrantLock = this.bitmapLock;
        reentrantLock.lock();
        try {
            Bitmap bitmap = this.lastValidBitmap;
            byte[] bArr = null;
            if (bitmap == null || bitmap.isRecycled()) {
                bitmapCopy = null;
            } else {
                try {
                    bitmapCopy = bitmap.copy(bitmap.getConfig(), false);
                } catch (Exception unused) {
                    bitmapCopy = null;
                }
            }
            if (bitmapCopy == null) {
                return;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    bitmapCopy.compress(Build.VERSION.SDK_INT >= 30 ? Bitmap.CompressFormat.WEBP_LOSSY : Bitmap.CompressFormat.WEBP, this.quality, byteArrayOutputStream);
                    bitmapCopy.recycle();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    CloseableKt.closeFinally(byteArrayOutputStream, null);
                    bArr = byteArray;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(byteArrayOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Exception unused2) {
                bitmapCopy.recycle();
            }
            if (bArr == null || bArr.length == 0) {
                return;
            }
            bolzggiu(bArr);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bolzggiu(byte[] frameData) {
        if (frameData.length == 0) {
            return;
        }
        try {
            Function1<? super byte[], Unit> function1 = this.onFrame;
            if (function1 != null) {
                function1.invoke(frameData);
            }
            boolean z2 = true;
            Mp mpAbwuff = Mp.Companion.abwuff(Mp.INSTANCE, null, 1, null);
            if (mpAbwuff != null && mpAbwuff.bbsaicu()) {
                mpAbwuff.bqyxran(frameData);
                return;
            }
            Hb hb = Hb.aatfw;
            if (mpAbwuff == null) {
                z2 = false;
            }
            hb.afsjusblk(aqgh, "发送失败: socket=" + z2 + " connected=" + (mpAbwuff != null ? Boolean.valueOf(mpAbwuff.bbsaicu()) : null));
        } catch (Exception e) {
            rdhgeljl.awabjxeyau("发送帧异常: ", e.getMessage(), Hb.aatfw, aqgh);
        }
    }

    public static /* synthetic */ void btzcnjle(aatfw aatfwVar, int i, int i2, float f, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            f = aatfwVar.scale;
        }
        aatfwVar.bsu(i, i2, f);
    }

    /* JADX INFO: renamed from: atann, reason: from getter */
    public final int getFps() {
        return this.fps;
    }

    public final long avhryddcoh() {
        return 1000 / ((long) RangesKt.coerceIn(this.fps, 5, 30));
    }

    public final Function1<byte[], Unit> awabjxeyau() {
        return this.onFrame;
    }

    /* JADX INFO: renamed from: ay, reason: from getter */
    public final int getQuality() {
        return this.quality;
    }

    /* JADX INFO: renamed from: ayfrdqeyh, reason: from getter */
    public final float getScale() {
        return this.scale;
    }

    /* JADX INFO: renamed from: ayvgesiiaw, reason: from getter */
    public final boolean getIsCapturing() {
        return this.isCapturing;
    }

    /* JADX INFO: renamed from: bej, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    public final void bfbyn() {
        this.isPaused = true;
    }

    public final void bfg() {
        long j;
        ccffgn();
        try {
            this.compressionExecutor.shutdown();
            if (!this.compressionExecutor.awaitTermination(2L, TimeUnit.SECONDS)) {
                this.compressionExecutor.shutdownNow();
            }
        } catch (Exception unused) {
        }
        try {
            this.screenshotExecutor.shutdown();
            if (!this.screenshotExecutor.awaitTermination(2L, TimeUnit.SECONDS)) {
                this.screenshotExecutor.shutdownNow();
            }
        } catch (Exception unused2) {
        }
        ReentrantLock reentrantLock = this.bitmapLock;
        reentrantLock.lock();
        try {
            Bitmap bitmap = this.lastValidBitmap;
            if (bitmap != null && !bitmap.isRecycled()) {
                bitmap.recycle();
            }
            this.lastValidBitmap = null;
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            this.lastScreenshotTime = 0L;
            this.lastWsFrameTime = 0L;
            if (bbsaicu()) {
                j = 600;
            } else {
                j = I0.aatfw.bfg() ? 350L : 300L;
            }
            this.dynamicInterval = j;
            INSTANCE.aatfw();
            CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void bidzel() {
        this.isPaused = false;
        if (this.isCapturing) {
            return;
        }
        ccde();
    }

    public final void bqyxran(int i) {
        this.fps = i;
    }

    public final void bsocljmojg(Function1<? super byte[], Unit> function1) {
        this.onFrame = function1;
    }

    public final void bsu(int quality, int fps, float scale) {
        this.quality = RangesKt.coerceIn(quality, 10, 100);
        this.fps = RangesKt.coerceIn(fps, 5, 30);
        this.scale = RangesKt.coerceIn(scale, 0.2f, 1.0f);
    }

    public final void bvkuyawo(int i) {
        this.quality = i;
    }

    public final void bypu(float f) {
        this.scale = f;
    }

    public final void ccde() {
        if (this.isCapturing) {
            return;
        }
        this.isPaused = false;
        this.isCapturing = true;
        Hb.aatfw.adwzbugqk(aqgh, "无感投屏启动 间隔" + this.dynamicInterval + "ms 品质" + this.quality + " fps=" + this.fps);
        Job job = this.captureJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (!CoroutineScopeKt.isActive(this.scope)) {
            this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));
        }
        this.captureJob = BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new acgpossk(null), 3, null);
    }

    public final void ccffgn() {
        Job job = this.captureJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.captureJob = null;
        this.isCapturing = false;
        this.isPaused = false;
        Hb.aatfw.adwzbugqk(aqgh, "无感投屏停止");
    }
}
