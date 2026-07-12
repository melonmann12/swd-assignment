import { Link } from 'react-router-dom';
import MainLayout from '../components/layout/MainLayout';

export default function NotFoundPage() {
  return (
    <MainLayout>
      <section className="page-section not-found-section">
        <span className="not-found-icon" aria-hidden="true">🔍</span>
        <h1>404 – Page Not Found</h1>
        <p>Sorry, we couldn&apos;t find the page you were looking for.</p>
        <Link to="/" className="btn btn-primary">Return Home</Link>
      </section>
    </MainLayout>
  );
}
