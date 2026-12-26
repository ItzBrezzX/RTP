package com.kingbrezz.rtp.internal.depends.regionPlugins;

import java.lang.reflect.Method;

/** Reflection bridge for optional protection-plugin APIs. */
final class RegionPluginReflection {
   private RegionPluginReflection() {}

   static Object staticCall(String className, String methodName) throws Exception {
      return Class.forName(className).getMethod(methodName).invoke(null);
   }

   static Object call(Object target, String methodName, Object... arguments) throws Exception {
      if (target == null) return null;
      for (Method method : target.getClass().getMethods()) {
         if (!method.getName().equals(methodName) || method.getParameterCount() != arguments.length) continue;
         Class<?>[] types = method.getParameterTypes();
         boolean compatible = true;
         for (int i = 0; i < types.length; i++) {
            if (arguments[i] != null && !types[i].isAssignableFrom(arguments[i].getClass())) {
               compatible = false;
               break;
            }
         }
         if (compatible) return method.invoke(target, arguments);
      }
      throw new NoSuchMethodException(target.getClass().getName() + "." + methodName);
   }

   static boolean isPresent(Object value) {
      if (value instanceof java.util.Optional<?>) return ((java.util.Optional<?>) value).isPresent();
      return value != null;
   }
}
