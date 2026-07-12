import MainLayout from '../components/layout/MainLayout';

export default function ProductsPage() {
  return (
    <MainLayout>
      <section className="page-section">
        <div className="placeholder-box">
          <span className="placeholder-icon" aria-hidden="true">🧁</span>
          <h1>Product Catalog</h1>
          <p className="placeholder-text">
            The product catalog will be available after the domain model and API
            contract are finalized by the team.
          </p>
          <p className="placeholder-hint">
            Planned: Baking flour, butter, sugar, chocolate, cake tins, mixers, and more.
          </p>
        </div>
      </section>
    </MainLayout>
  );
}
