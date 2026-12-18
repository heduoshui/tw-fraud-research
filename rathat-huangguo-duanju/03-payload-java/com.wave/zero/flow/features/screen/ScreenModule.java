package com.wave.zero.flow.features.screen;

import android.content.Context;
import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Base64;
import com.nmmedit.protect.NativeUtil;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.conscrypt.BuildConfig;
import org.json.JSONException;
import org.json.JSONObject;
import z.F;
import z.Hb;
import z.Nj;
import z.Wl;
import z.Z3;
import z.rdhgeljl;

/* JADX INFO: loaded from: <analysis-host>/samples/s2/child/stage/classes1.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u0000 62\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ2\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b&\u0010\u001cJ\u0017\u0010'\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b*\u0010(J\u001f\u0010+\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b+\u0010\u001cJ\u0017\u0010,\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010-J\u0011\u0010/\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u0010\u0003J1\u00106\u001a\u0004\u0018\u00010#2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u0010\u0003R\u001a\u0010=\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R \u0010A\u001a\b\u0012\u0004\u0012\u00020\f0>8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010?\u001a\u0004\b9\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010BR\u0014\u0010F\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010ER\u0016\u0010H\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010GR\u0018\u0010K\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010c\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010GR\u0016\u0010e\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010GR\u0016\u0010g\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010GR\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010o\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010q\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010pR\u0014\u0010t\u001a\u00020r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010sR\u0016\u0010u\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010GR\u0016\u0010v\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010GR\u0016\u0010y\u001a\u00020w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010x¨\u0006z"}, d2 = {"Lcom/wave/zero/flow/features/screen/ScreenModule;", "Lz/Z3;", "<init>", "()V", "Landroid/content/Context;", "context", BuildConfig.FLAVOR, "abwuff", "(Landroid/content/Context;)V", BuildConfig.FLAVOR, "adwzbugqk", "()Z", BuildConfig.FLAVOR, Nj.KEY_COMMAND, "Lorg/json/JSONObject;", "payload", "Lz/Wl;", "response", "acgpossk", "(Ljava/lang/String;Lorg/json/JSONObject;Lz/Wl;)V", BuildConfig.FLAVOR, "resultCode", "Landroid/content/Intent;", "data", "bcllp", "(ILandroid/content/Intent;)V", "destroy", "ayvgesiiaw", "(Lorg/json/JSONObject;Lz/Wl;)V", "avhryddcoh", "Landroid/media/ImageReader;", "reader", "width", "height", Nj.KEY_QUALITY, BuildConfig.FLAVOR, "atann", "(Landroid/media/ImageReader;IIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "bd", "bfbyn", "(Lz/Wl;)V", "bfg", "bbsaicu", "aqgh", "apnge", "(Lorg/json/JSONObject;)V", "Landroid/media/projection/MediaProjection;", "ap", "()Landroid/media/projection/MediaProjection;", "ayfrdqeyh", "Landroid/media/Image;", "image", "expectedWidth", "expectedHeight", "awabjxeyau", "(Landroid/media/Image;III)[B", "ay", "aatfw", "Ljava/lang/String;", "afiwz", "()Ljava/lang/String;", "moduleId", BuildConfig.FLAVOR, "Ljava/util/Set;", "()Ljava/util/Set;", "supportedCommands", "Landroid/content/Context;", "appContext", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "I", "cachedResultCode", "afsjusblk", "Landroid/content/Intent;", "cachedProjectionIntent", "afx", "Landroid/media/projection/MediaProjection;", "mediaProjection", "Landroid/media/projection/MediaProjection$Callback;", "agdkcbl", "Landroid/media/projection/MediaProjection$Callback;", "projectionCallback", "Landroid/hardware/display/VirtualDisplay;", "ahdpsbxig", "Landroid/hardware/display/VirtualDisplay;", "virtualDisplay", "ahf", "Landroid/media/ImageReader;", "imageReader", "Landroid/os/HandlerThread;", "aitdjevuve", "Landroid/os/HandlerThread;", "handlerThread", "Landroid/os/Handler;", "ajdxikfuw", "Landroid/os/Handler;", "handler", "ajlywc", "realWidth", "ajquo", "realHeight", "ajtwyktop", "densityDpi", "Ljava/util/concurrent/atomic/AtomicBoolean;", "aklt", "Ljava/util/concurrent/atomic/AtomicBoolean;", "streaming", "Lkotlinx/coroutines/Job;", "anhzavru", "Lkotlinx/coroutines/Job;", "streamJob", "Lz/Wl;", "streamResponse", "Ljava/util/concurrent/atomic/AtomicLong;", "Ljava/util/concurrent/atomic/AtomicLong;", "lastFrameTimestamp", Nj.KEY_JPEG_QUALITY, "targetFps", BuildConfig.FLAVOR, "F", "scaleFactor", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScreenModule implements Z3 {
    private static final String ay = "截屏投屏";
    private static final String ayfrdqeyh = "SCREEN_CAPTURE";
    private static final String ayvgesiiaw = "SCREEN_STREAM_START";
    private static final String bbsaicu = "SCREEN_STREAM_STOP";

    /* JADX INFO: renamed from: acgpossk, reason: from kotlin metadata */
    private Context appContext;

    /* JADX INFO: renamed from: afiwz, reason: from kotlin metadata */
    private int cachedResultCode;

    /* JADX INFO: renamed from: afsjusblk, reason: from kotlin metadata */
    private Intent cachedProjectionIntent;

    /* JADX INFO: renamed from: afx, reason: from kotlin metadata */
    private MediaProjection mediaProjection;

    /* JADX INFO: renamed from: agdkcbl, reason: from kotlin metadata */
    private MediaProjection.Callback projectionCallback;

    /* JADX INFO: renamed from: ahdpsbxig, reason: from kotlin metadata */
    private VirtualDisplay virtualDisplay;

    /* JADX INFO: renamed from: ahf, reason: from kotlin metadata */
    private ImageReader imageReader;

    /* JADX INFO: renamed from: aitdjevuve, reason: from kotlin metadata */
    private HandlerThread handlerThread;

    /* JADX INFO: renamed from: ajdxikfuw, reason: from kotlin metadata */
    private Handler handler;

    /* JADX INFO: renamed from: ajlywc, reason: from kotlin metadata */
    private int realWidth;

    /* JADX INFO: renamed from: ajquo, reason: from kotlin metadata */
    private int realHeight;

    /* JADX INFO: renamed from: ajtwyktop, reason: from kotlin metadata */
    private int densityDpi;

    /* JADX INFO: renamed from: anhzavru, reason: from kotlin metadata */
    private Job streamJob;

    /* JADX INFO: renamed from: ap, reason: from kotlin metadata */
    private Wl streamResponse;

    /* JADX INFO: renamed from: aatfw, reason: from kotlin metadata */
    private final String moduleId = "screen";

    /* JADX INFO: renamed from: abwuff, reason: from kotlin metadata */
    private final Set<String> supportedCommands = SetsKt.setOf((Object[]) new String[]{Nj.SCREEN, ayfrdqeyh, ayvgesiiaw, bbsaicu});

    /* JADX INFO: renamed from: adwzbugqk, reason: from kotlin metadata */
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getDefault()));

    /* JADX INFO: renamed from: aklt, reason: from kotlin metadata */
    private final AtomicBoolean streaming = new AtomicBoolean(false);

    /* JADX INFO: renamed from: apnge, reason: from kotlin metadata */
    private final AtomicLong lastFrameTimestamp = new AtomicLong(0);

    /* JADX INFO: renamed from: aqgh, reason: from kotlin metadata */
    private volatile int jpegQuality = 50;

    /* JADX INFO: renamed from: atann, reason: from kotlin metadata */
    private volatile int targetFps = 15;

    /* JADX INFO: renamed from: avhryddcoh, reason: from kotlin metadata */
    private volatile float scaleFactor = 0.5f;

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.screen.ScreenModule$awaitSingleFrame$2$timeoutJob$1", f = "ScreenModule.kt", i = {}, l = {194}, m = "invokeSuspend", n = {}, s = {})
    public static final class abwuff extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int ffxhxfettt;
        final /* synthetic */ AtomicBoolean fgxivodr;
        final /* synthetic */ ImageReader fpekqu;
        final /* synthetic */ CancellableContinuation<byte[]> fpistwzdj;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public abwuff(AtomicBoolean atomicBoolean, ImageReader imageReader, CancellableContinuation<? super byte[]> cancellableContinuation, Continuation<? super abwuff> continuation) {
            super(2, continuation);
            this.fgxivodr = atomicBoolean;
            this.fpekqu = imageReader;
            this.fpistwzdj = cancellableContinuation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new abwuff(this.fgxivodr, this.fpekqu, this.fpistwzdj, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.ffxhxfettt;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.ffxhxfettt = 1;
                if (DelayKt.delay(3000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (this.fgxivodr.compareAndSet(false, true)) {
                this.fpekqu.setOnImageAvailableListener(null, null);
                this.fpistwzdj.resumeWith(Result.m6constructorimpl(null));
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((abwuff) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-77e5bad6e3581fc0db1f4314f7796430aed23b208090fe7f572af3a6af6aad65 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.wave.zero.flow.features.screen.ScreenModule$captureScreenshot$1", f = "ScreenModule.kt", i = {0, 0, 0, 0}, l = {155}, m = "invokeSuspend", n = {"reader", "vd", "capturedWidth", "capturedHeight"}, s = {"L$0", "L$1", "I$0", "I$1"})
    public static final class acgpossk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object ffxhxfettt;
        int fgxivodr;
        int fpekqu;
        int fpistwzdj;
        private /* synthetic */ Object frw;
        final /* synthetic */ float fubqnfu;
        final /* synthetic */ int futhmnkn;
        final /* synthetic */ Wl fxjvw;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public acgpossk(float f, int i, Wl wl, Continuation<? super acgpossk> continuation) {
            super(2, continuation);
            this.fubqnfu = f;
            this.futhmnkn = i;
            this.fxjvw = wl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            acgpossk acgposskVar = ScreenModule.this.new acgpossk(this.fubqnfu, this.futhmnkn, this.fxjvw, continuation);
            acgposskVar.frw = obj;
            return acgposskVar;
        }

        /* JADX WARN: Code duplicated, block: B:43:0x0163  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v39, types: [z.Wl] */
        /* JADX WARN: Type inference failed for: r16v1, types: [com.wave.zero.flow.features.screen.ScreenModule] */
        /* JADX WARN: Type inference failed for: r16v3 */
        /* JADX WARN: Type inference failed for: r16v4 */
        /* JADX WARN: Type inference failed for: r16v5 */
        /* JADX WARN: Type inference failed for: r16v6 */
        /* JADX WARN: Type inference failed for: r16v7 */
        /* JADX WARN: Type inference failed for: r16v9 */
        /* JADX WARN: Type inference failed for: r1v2, types: [z.Wl] */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r2v9 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            ?? r2;
            String message;
            int i;
            ?? r16;
            Object objAtann;
            ImageReader imageReader;
            int i2;
            VirtualDisplay virtualDisplay;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.fpistwzdj;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MediaProjection mediaProjectionAp = ScreenModule.this.ap();
                    if (mediaProjectionAp == null) {
                        Wl wl = this.fxjvw;
                        Hb.aatfw.afsjusblk(ScreenModule.ay, "截屏失败: 没有投屏权限");
                        JSONObject jSONObjectPut = new JSONObject().put("error", "MediaProjection unavailable — call setMediaProjectionIntent first");
                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                        wl.adwzbugqk("screen_error", jSONObjectPut);
                        return Unit.INSTANCE;
                    }
                    int i4 = (int) (ScreenModule.this.realWidth * this.fubqnfu);
                    if (i4 % 2 == 1) {
                        i4++;
                    }
                    int i5 = i4;
                    int i6 = (int) (ScreenModule.this.realHeight * this.fubqnfu);
                    if (i6 % 2 == 1) {
                        i6++;
                    }
                    i = i6;
                    ImageReader imageReaderNewInstance = ImageReader.newInstance(i5, i, 1, 2);
                    Intrinsics.checkNotNullExpressionValue(imageReaderNewInstance, "newInstance(...)");
                    VirtualDisplay virtualDisplayCreateVirtualDisplay = mediaProjectionAp.createVirtualDisplay("ScreenModule-Capture", i5, i, ScreenModule.this.densityDpi, 16, imageReaderNewInstance.getSurface(), null, ScreenModule.this.handler);
                    r16 = ScreenModule.this;
                    int i7 = this.futhmnkn;
                    this.frw = imageReaderNewInstance;
                    this.ffxhxfettt = virtualDisplayCreateVirtualDisplay;
                    this.fgxivodr = i5;
                    this.fpekqu = i;
                    this.fpistwzdj = 1;
                    objAtann = r16.atann(imageReaderNewInstance, i5, i, i7, this);
                    if (objAtann == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    imageReader = imageReaderNewInstance;
                    i2 = i5;
                    virtualDisplay = virtualDisplayCreateVirtualDisplay;
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i8 = this.fpekqu;
                    i2 = this.fgxivodr;
                    virtualDisplay = (VirtualDisplay) this.ffxhxfettt;
                    ImageReader imageReader2 = (ImageReader) this.frw;
                    ResultKt.throwOnFailure(obj);
                    imageReader = imageReader2;
                    i = i8;
                    objAtann = obj;
                }
                byte[] bArr = (byte[]) objAtann;
                virtualDisplay.release();
                imageReader.close();
                try {
                    if (bArr != null) {
                        try {
                            String strEncodeToString = Base64.encodeToString(bArr, 2);
                            Wl wl2 = this.fxjvw;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("image", strEncodeToString);
                            jSONObject.put("width", i2);
                            jSONObject.put("height", i);
                            r16 = "screen_error";
                            jSONObject.put("format", "jpeg");
                            jSONObject.put(Nj.KEY_SIZE, bArr.length);
                            Unit unit = Unit.INSTANCE;
                            wl2.adwzbugqk("screen_capture", jSONObject);
                            F f = F.aatfw;
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("image", strEncodeToString);
                            jSONObject2.put("width", i2);
                            jSONObject2.put("height", i);
                            F.aitdjevuve(f, "screen_capture", jSONObject2, false, 4, null);
                        } catch (Exception e) {
                            e = e;
                            r16 = "screen_error";
                            r2 = r16;
                            rdhgeljl.ay("截屏出错: ", e.getMessage(), Hb.aatfw, ScreenModule.ay, e);
                            ?? r1 = this.fxjvw;
                            JSONObject jSONObject3 = new JSONObject();
                            message = e.getMessage();
                            if (message == null) {
                                message = "capture failed";
                            }
                            JSONObject jSONObjectPut2 = jSONObject3.put("error", message);
                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                            r1.adwzbugqk(r2, jSONObjectPut2);
                        }
                    } else {
                        Object obj2 = "screen_error";
                        Hb.aatfw.afsjusblk(ScreenModule.ay, "截屏失败: 没有获取到画面");
                        ?? r0 = this.fxjvw;
                        JSONObject jSONObjectPut3 = new JSONObject().put("error", "Failed to acquire frame");
                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
                        r2 = obj2;
                        try {
                            r0.adwzbugqk(r2, jSONObjectPut3);
                            r16 = obj2;
                        } catch (Exception e2) {
                            e = e2;
                            rdhgeljl.ay("截屏出错: ", e.getMessage(), Hb.aatfw, ScreenModule.ay, e);
                            ?? r3 = this.fxjvw;
                            JSONObject jSONObject4 = new JSONObject();
                            message = e.getMessage();
                            if (message == null) {
                                message = "capture failed";
                            }
                            JSONObject jSONObjectPut4 = jSONObject4.put("error", message);
                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
                            r3.adwzbugqk(r2, jSONObjectPut4);
                        }
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (Exception e4) {
                e = e4;
                r2 = "screen_error";
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((acgpossk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        NativeUtil.classesInit0(13);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native synchronized MediaProjection ap();

    private final native void apnge(JSONObject payload);

    private final native void aqgh(JSONObject payload, Wl response);

    /* JADX INFO: Access modifiers changed from: private */
    public final native Object atann(ImageReader imageReader, int i, int i2, int i3, Continuation<? super byte[]> continuation);

    private final native void avhryddcoh(JSONObject payload, Wl response);

    /* JADX INFO: Access modifiers changed from: private */
    public final native byte[] awabjxeyau(Image image, int expectedWidth, int expectedHeight, int quality);

    private final native void ay();

    private final native void ayfrdqeyh();

    private final native void ayvgesiiaw(JSONObject payload, Wl response);

    private final native void bbsaicu(Wl response);

    private final native void bd(JSONObject payload, Wl response);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void bej(ScreenModule screenModule, int i, int i2, ImageReader imageReader);

    private final native void bfbyn(Wl response);

    private final native void bfg();

    @Override // z.Z3
    public native Set<String> aatfw();

    @Override // z.Z3
    public native void abwuff(Context context);

    @Override // z.Z3
    public native void acgpossk(String command, JSONObject payload, Wl response);

    @Override // z.Z3
    public native boolean adwzbugqk();

    @Override // z.Z3
    /* JADX INFO: renamed from: afiwz */
    public native String getModuleId();

    public final native void bcllp(int resultCode, Intent data);

    @Override // z.Z3
    public native void destroy();
}
