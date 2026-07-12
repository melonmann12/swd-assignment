import { apiFetch } from './httpClient';
import type { AppHealth, DatabaseHealth } from '../types/health';

/** GET /api/health — checks whether the Spring Boot application is running. */
export function getAppHealth(): Promise<AppHealth> {
  return apiFetch<AppHealth>('/health');
}

/** GET /api/health/database — verifies the Supabase PostgreSQL connection. */
export function getDatabaseHealth(): Promise<DatabaseHealth> {
  return apiFetch<DatabaseHealth>('/health/database');
}
