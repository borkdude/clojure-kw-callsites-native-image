package repro.graal;

import java.lang.invoke.CallSite;
import java.lang.invoke.ConstantCallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

import clojure.lang.AFn;
import clojure.lang.IFn;
import clojure.lang.Keyword;
import clojure.lang.RT;
import clojure.lang.Symbol;
import clojure.lang.Var;

import com.oracle.svm.core.annotate.Substitute;
import com.oracle.svm.core.annotate.TargetClass;

@TargetClass(className = "clojure.lang.VarCallSite")
final class Target_clojure_lang_VarCallSite {

    @Substitute
    public static CallSite bootstrap(MethodHandles.Lookup lookup, String instruction,
                                     MethodType type, String varName) {
        try {
            MethodHandle ifnmh = lookup.findVirtual(IFn.class, "invoke", type);
            Symbol sym = Symbol.intern(varName);
            IFn var = Var.find(sym);
            if (var == null)
                throw new IllegalArgumentException("Can't find var to bind callsite: " + sym);
            IFn init = (IFn) var.invoke();
            return new ConstantCallSite(ifnmh.bindTo(new Invoker(init)));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

final class Invoker extends AFn {
    static final Keyword FN_K = Keyword.intern(null, "fn");
    static final Keyword STATE_K = Keyword.intern(null, "state");

    private volatile Object cache;
    private volatile IFn target;

    Invoker(IFn init) {
        IFn cacheFn = new AFn() {
            public Object invoke() {
                return cache;
            }

            public Object invoke(Object cmap) {
                Object nextCache = cache;
                if (RT.booleanCast(RT.contains(cmap, STATE_K)))
                    nextCache = RT.assoc(nextCache, STATE_K, RT.get(cmap, STATE_K));
                Object tfn = RT.get(cmap, FN_K);
                if (tfn != null) {
                    target = (IFn) tfn;
                    nextCache = RT.assoc(nextCache, FN_K, tfn);
                }
                cache = nextCache;
                return null;
            }
        };
        this.cache = init.invoke(cacheFn);
        this.target = (IFn) RT.get(cache, FN_K);
    }

    public Object invoke() {
        return target.invoke();
    }

    public Object invoke(Object a1) {
        return target.invoke(a1);
    }

    public Object invoke(Object a1, Object a2) {
        return target.invoke(a1, a2);
    }

    public Object invoke(Object a1, Object a2, Object a3) {
        return target.invoke(a1, a2, a3);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4) {
        return target.invoke(a1, a2, a3, a4);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5) {
        return target.invoke(a1, a2, a3, a4, a5);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6) {
        return target.invoke(a1, a2, a3, a4, a5, a6);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6, Object a7) {
        return target.invoke(a1, a2, a3, a4, a5, a6, a7);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6, Object a7, Object a8) {
        return target.invoke(a1, a2, a3, a4, a5, a6, a7, a8);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6, Object a7, Object a8, Object a9) {
        return target.invoke(a1, a2, a3, a4, a5, a6, a7, a8, a9);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6, Object a7, Object a8, Object a9, Object a10) {
        return target.invoke(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6, Object a7, Object a8, Object a9, Object a10, Object a11) {
        return target.invoke(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6, Object a7, Object a8, Object a9, Object a10, Object a11, Object a12) {
        return target.invoke(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6, Object a7, Object a8, Object a9, Object a10, Object a11, Object a12, Object a13) {
        return target.invoke(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6, Object a7, Object a8, Object a9, Object a10, Object a11, Object a12, Object a13, Object a14) {
        return target.invoke(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6, Object a7, Object a8, Object a9, Object a10, Object a11, Object a12, Object a13, Object a14, Object a15) {
        return target.invoke(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6, Object a7, Object a8, Object a9, Object a10, Object a11, Object a12, Object a13, Object a14, Object a15, Object a16) {
        return target.invoke(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6, Object a7, Object a8, Object a9, Object a10, Object a11, Object a12, Object a13, Object a14, Object a15, Object a16, Object a17) {
        return target.invoke(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6, Object a7, Object a8, Object a9, Object a10, Object a11, Object a12, Object a13, Object a14, Object a15, Object a16, Object a17, Object a18) {
        return target.invoke(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17, a18);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6, Object a7, Object a8, Object a9, Object a10, Object a11, Object a12, Object a13, Object a14, Object a15, Object a16, Object a17, Object a18, Object a19) {
        return target.invoke(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17, a18, a19);
    }

    public Object invoke(Object a1, Object a2, Object a3, Object a4, Object a5, Object a6, Object a7, Object a8, Object a9, Object a10, Object a11, Object a12, Object a13, Object a14, Object a15, Object a16, Object a17, Object a18, Object a19, Object a20) {
        return target.invoke(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15, a16, a17, a18, a19, a20);
    }
}
