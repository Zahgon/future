package io.trane.future;

import java.lang.reflect.Field;

interface Unsafe {

    static sun.misc.Unsafe instance = getDeclaredStaticField(sun.misc.Unsafe.class, "theUnsafe");

    @SuppressWarnings("unchecked")
    static <T> T getDeclaredStaticField(final Class<?> cls, final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static long objectFieldOffset(final Class<?> cls, final String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean compareAndSwapObject(final Object inst, final long fieldOffset, final Object oldValue, final Object newValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
