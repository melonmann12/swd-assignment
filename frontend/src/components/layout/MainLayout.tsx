import type { ReactNode } from 'react';
import Header from './Header';
import Footer from './Footer';

interface Props {
  children: ReactNode;
}

export default function MainLayout({ children }: Props) {
  return (
    <div className="layout">
      <Header />
      <main className="main-content" id="main-content">
        {children}
      </main>
      <Footer />
    </div>
  );
}
