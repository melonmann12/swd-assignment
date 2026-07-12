import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { getAppHealth, getDatabaseHealth } from '../api/healthApi';
import type { AppHealth, DatabaseHealth } from '../types/health';
import LoadingState from '../components/LoadingState';
import ErrorState from '../components/ErrorState';
import MainLayout from '../components/layout/MainLayout';

type FetchState<T> =
  | { kind: 'idle' }
  | { kind: 'loading' }
  | { kind: 'ok'; data: T }
  | { kind: 'error'; message: string };

export default function HomePage() {
  const [appState, setAppState] = useState<FetchState<AppHealth>>({ kind: 'loading' });
  const [dbState, setDbState] = useState<FetchState<DatabaseHealth>>({ kind: 'loading' });

  useEffect(() => {
    getAppHealth()
      .then((data) => setAppState({ kind: 'ok', data }))
      .catch((err: Error) => setAppState({ kind: 'error', message: err.message }));

    getDatabaseHealth()
      .then((data) => setDbState({ kind: 'ok', data }))
      .catch((err: Error) => setDbState({ kind: 'error', message: err.message }));
  }, []);

  return (
    <MainLayout>
      <section className="hero">
        <h1>Baking Ingredients Online Shopping System</h1>
        <p className="hero-subtitle">
          Fresh ingredients and premium equipment for passionate bakers.
          Order online, bake with joy.
        </p>
        <div className="hero-actions">
          <Link to="/products" className="btn btn-primary">Browse Products</Link>
          <Link to="/login" className="btn btn-outline">Sign In</Link>
        </div>
      </section>

      <section className="status-section" aria-label="System status">
        <h2>System Status</h2>
        <div className="status-grid">
          {/* Backend application status */}
          <div className="status-card">
            <h3>Backend API</h3>
            {appState.kind === 'loading' && <LoadingState message="Checking backend…" />}
            {appState.kind === 'error' && (
              <ErrorState
                message="Backend unreachable"
                detail={appState.message}
              />
            )}
            {appState.kind === 'ok' && (
              <StatusBadge status={appState.data.status} label="Spring Boot" />
            )}
          </div>

          {/* Database connection status */}
          <div className="status-card">
            <h3>Database</h3>
            {dbState.kind === 'loading' && <LoadingState message="Checking database…" />}
            {dbState.kind === 'error' && (
              <ErrorState
                message="Database status unavailable"
                detail={dbState.message}
              />
            )}
            {dbState.kind === 'ok' && (
              <StatusBadge status={dbState.data.status} label="Supabase PostgreSQL" />
            )}
          </div>
        </div>
      </section>
    </MainLayout>
  );
}

function StatusBadge({ status, label }: { status: string; label: string }) {
  const isUp = status === 'UP';
  return (
    <div className={`status-badge ${isUp ? 'status-up' : 'status-down'}`} aria-label={`${label} is ${status}`}>
      <span className="status-dot" aria-hidden="true" />
      <span className="status-label">{label}</span>
      <span className="status-value">{status}</span>
    </div>
  );
}
