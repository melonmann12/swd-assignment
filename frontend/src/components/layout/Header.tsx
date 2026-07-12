import { NavLink } from 'react-router-dom';

export default function Header() {
  return (
    <header className="site-header">
      <div className="header-inner">
        <NavLink to="/" className="site-brand" aria-label="Baking Store – Home">
          🧁 Baking Store
        </NavLink>
        <nav className="site-nav" aria-label="Main navigation">
          <NavLink to="/" end className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}>
            Home
          </NavLink>
          <NavLink to="/products" className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}>
            Products
          </NavLink>
          <NavLink to="/login" className={({ isActive }) => isActive ? 'nav-link login-link active' : 'nav-link login-link'}>
            Login
          </NavLink>
        </nav>
      </div>
    </header>
  );
}
