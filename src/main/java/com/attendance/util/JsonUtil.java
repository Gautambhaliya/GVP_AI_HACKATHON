package com.attendance.util;

import java.util.*;

public class JsonUtil {
    
    public static String createSuccessResponse(String message, Object data) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\"status\":\"success\",\"message\":\"").append(escapeJson(message)).append("\",\"data\":");
        sb.append(toJson(data)).append("}");
        return sb.toString();
    }
    
    public static String createErrorResponse(String message) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\"status\":\"error\",\"message\":\"").append(escapeJson(message)).append("\"}");
        return sb.toString();
    }
    
    public static String createWarningResponse(String message, Object data) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\"status\":\"warning\",\"message\":\"").append(escapeJson(message)).append("\",\"data\":");
        sb.append(toJson(data)).append("}");
        return sb.toString();
    }
    
    public static String toJson(Object obj) {
        if (obj == null) {
            return "null";
        }
        if (obj instanceof String) {
            return "\"" + escapeJson((String) obj) + "\"";
        }
        if (obj instanceof Number || obj instanceof Boolean) {
            return obj.toString();
        }
        if (obj instanceof Map) {
            return mapToJson((Map<?, ?>) obj);
        }
        if (obj instanceof List) {
            return listToJson((List<?>) obj);
        }
        return "\"" + escapeJson(obj.toString()) + "\"";
    }
    
    private static String mapToJson(Map<?, ?> map) {
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!first) sb.append(",");
            sb.append("\"").append(escapeJson(entry.getKey().toString())).append("\":");
            sb.append(toJson(entry.getValue()));
            first = false;
        }
        sb.append("}");
        return sb.toString();
    }
    
    private static String listToJson(List<?> list) {
        StringBuilder sb = new StringBuilder("[");
        boolean first = true;
        for (Object item : list) {
            if (!first) sb.append(",");
            sb.append(toJson(item));
            first = false;
        }
        sb.append("]");
        return sb.toString();
    }
    
    private static String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\")
                  .replace("\"", "\\\"")
                  .replace("\n", "\\n")
                  .replace("\r", "\\r")
                  .replace("\t", "\\t");
    }
}
