package com.bank.account_service.util;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

public class ObjectUtil {

	public static boolean isNullOrEmpty(Object obj) {

        if (obj == null) {
            return true;
        }

        if (obj instanceof String str) {
            return str.trim().isEmpty();  // null, "" or "   "
        }

        if (obj instanceof Collection<?> collection) {
            return collection.isEmpty();
        }

        if (obj instanceof Map<?, ?> map) {
            return map.isEmpty();
        }

        if (obj.getClass().isArray()) {
            return Array.getLength(obj) == 0;
        }

        // For any other object, not considered empty
        return false;
    }


    /**
     * Returns true if object has value (opposite of isNullOrEmpty)
     */
    public static boolean hasValue(Object obj) {
        return !isNullOrEmpty(obj);
    }
}
