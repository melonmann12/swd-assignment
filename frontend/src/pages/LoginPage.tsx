import { type FormEvent, useState } from 'react';
import MainLayout from '../components/layout/MainLayout';

export default function LoginPage() {
  const [submitted, setSubmitted] = useState(false);

  function handleSubmit(e: FormEvent<HTMLFormElement>) {
    e.preventDefault();
    setSubmitted(true);
  }

  return (
    <MainLayout>
      <section className="page-section auth-section">
        <div className="auth-card">
          <h1>Sign In</h1>
          <p className="auth-subtitle">Welcome back to Baking Store.</p>

          {submitted ? (
            <div className="auth-notice" role="status">
              <span aria-hidden="true">🚧</span>
              <p>
                Authentication will be implemented in a future sprint after the
                security model and API contract are agreed by the team.
              </p>
            </div>
          ) : (
            <form onSubmit={handleSubmit} noValidate>
              <div className="form-group">
                <label htmlFor="email">Email address</label>
                <input
                  id="email"
                  type="email"
                  name="email"
                  autoComplete="email"
                  placeholder="you@example.com"
                  required
                />
              </div>

              <div className="form-group">
                <label htmlFor="password">Password</label>
                <input
                  id="password"
                  type="password"
                  name="password"
                  autoComplete="current-password"
                  placeholder="••••••••"
                  required
                />
              </div>

              <button type="submit" className="btn btn-primary btn-full">
                Sign In
              </button>
            </form>
          )}
        </div>
      </section>
    </MainLayout>
  );
}
