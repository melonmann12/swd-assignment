package com.swd392.swd_assignment.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Verifies that the application can reach the Supabase PostgreSQL database
 * by executing {@code SELECT 1}.
 *
 * <p>On failure the response includes sanitized diagnostic fields
 * ({@code rootCause}, {@code sqlState}, {@code errorType}) to help developers
 * identify configuration problems without exposing passwords or internal secrets.
 */
@RestController
@RequestMapping("/api/health")
public class DatabaseHealthController {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseHealthController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /** GET /api/health/database */
    @GetMapping("/database")
    public ResponseEntity<Map<String, Object>> checkDatabase() {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", Instant.now().toString());

        try {
            Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
            body.put("status",       "UP");
            body.put("database",     "Supabase PostgreSQL");
            body.put("selectResult", result != null ? result : "null");
            return ResponseEntity.ok(body);

        } catch (Exception ex) {
            body.put("status", "DOWN");

            SQLException sqlEx = findSqlException(ex);
            if (sqlEx != null) {
                String msg      = sqlEx.getMessage() != null ? sqlEx.getMessage() : "";
                String sqlState = sqlEx.getSQLState();

                body.put("rootCause",  sqlEx.getClass().getSimpleName() + ": " + sanitize(msg));
                body.put("sqlState",   sqlState != null ? sqlState : "n/a");
                body.put("errorType",  classifyError(msg.toLowerCase(), sqlState));
                body.put("suggestion", suggest(msg.toLowerCase(), sqlState));
            } else {
                Throwable root = rootCause(ex);
                body.put("rootCause",  root.getClass().getSimpleName() + ": " + sanitize(root.getMessage()));
                body.put("sqlState",   "n/a");
                body.put("errorType",  classifyNonSql((root.getMessage() != null ? root.getMessage() : "").toLowerCase()));
            }

            return ResponseEntity.status(503).body(body);
        }
    }

    // ── Private helpers ───────────────────────────────────────────────────────

    private static SQLException findSqlException(Throwable t) {
        while (t != null) {
            if (t instanceof SQLException s) return s;
            t = t.getCause();
        }
        return null;
    }

    private static Throwable rootCause(Throwable t) {
        while (t.getCause() != null) t = t.getCause();
        return t;
    }

    /** Strips any password=value fragments to prevent credential leakage. */
    private static String sanitize(String msg) {
        if (msg == null) return "null";
        return msg.replaceAll("(?i)(password)[=:][^\\s,;\"'&]+", "$1=***");
    }

    private static String classifyError(String msg, String sqlState) {
        if (msg.contains("password authentication failed"))          return "PASSWORD_AUTHENTICATION_FAILED";
        if (msg.contains("tenant/user") && msg.contains("not found")) return "TENANT_OR_USER_NOT_FOUND";
        if (msg.contains("tenant or user not found"))                return "TENANT_OR_USER_NOT_FOUND";
        if (msg.contains("enotfound"))                               return "TENANT_OR_USER_NOT_FOUND";
        if (msg.contains("connection refused"))                      return "CONNECTION_REFUSED";
        if (msg.contains("connection timed out") || msg.contains("timeout")) return "CONNECTION_TIMEOUT";
        if (msg.contains("ssl") || msg.contains("tls"))              return "SSL_ERROR";
        if (msg.contains("temporarily blocked"))                     return "IP_BANNED";
        if (msg.contains("too many connections"))                    return "TOO_MANY_CONNECTIONS";
        if ("28P01".equals(sqlState))                                return "PASSWORD_AUTHENTICATION_FAILED";
        if ("28000".equals(sqlState))                                return "INVALID_AUTHORIZATION";
        if (sqlState != null && sqlState.startsWith("08"))           return "CONNECTION_EXCEPTION";
        return "UNKNOWN";
    }

    private static String classifyNonSql(String msg) {
        if (msg.contains("ssl") || msg.contains("tls")) return "SSL_HANDSHAKE_ERROR";
        if (msg.contains("connection refused"))          return "CONNECTION_REFUSED";
        if (msg.contains("timeout"))                    return "CONNECTION_TIMEOUT";
        return "NON_SQL_ERROR";
    }

    private static String suggest(String msg, String sqlState) {
        if (msg.contains("password authentication failed") || "28P01".equals(sqlState))
            return "Check DB_PASSWORD in your local .env file.";
        if (msg.contains("tenant") && msg.contains("not found") || msg.contains("enotfound"))
            return "Check DB_USERNAME in .env. Verify it matches the username shown in Supabase Dashboard → Project Settings → Database → Connection pooling.";
        if (msg.contains("connection refused"))
            return "Supabase host is unreachable. Check DB_URL host and port (5432 for Session Mode, 6543 for Transaction Mode).";
        if (msg.contains("timeout"))
            return "Connection timed out. Check your network or Supabase project status.";
        if (msg.contains("ssl") || msg.contains("tls"))
            return "SSL error. Ensure DB_URL contains ?sslmode=require.";
        if ("28000".equals(sqlState))
            return "Invalid authorization. Check DB_USERNAME and DB_PASSWORD match Supabase Dashboard values.";
        return "Check your .env credentials against Supabase Dashboard → Project Settings → Database.";
    }
}
