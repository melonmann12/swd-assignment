/**
 * Lightweight HTTP client built on the browser fetch API.
 * Reads the backend base URL from VITE_API_BASE_URL (set in .env).
 *
 * Usage:
 *   import { apiFetch } from './httpClient';
 *   const data = await apiFetch<MyType>('/health');
 */

const BASE_URL = import.meta.env.VITE_API_BASE_URL as string;

export class ApiError extends Error {
  constructor(
    public readonly status: number,
    message: string,
  ) {
    super(message);
    this.name = 'ApiError';
  }
}

export async function apiFetch<T>(
  path: string,
  options?: RequestInit,
): Promise<T> {
  const url = `${BASE_URL}${path}`;

  let response: Response;
  try {
    response = await fetch(url, {
      headers: { 'Content-Type': 'application/json' },
      ...options,
    });
  } catch (networkError) {
    // fetch itself threw — server is unreachable
    throw new ApiError(0, 'Cannot reach the backend server. Is it running?');
  }

  // Parse JSON defensively
  let body: unknown;
  try {
    body = await response.json();
  } catch {
    throw new ApiError(response.status, `Non-JSON response from ${path}`);
  }

  if (!response.ok) {
    const message =
      typeof body === 'object' && body !== null && 'message' in body
        ? String((body as Record<string, unknown>).message)
        : `Request failed with status ${response.status}`;
    throw new ApiError(response.status, message);
  }

  return body as T;
}
